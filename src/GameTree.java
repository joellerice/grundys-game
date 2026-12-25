import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.math.BigInteger;

public class GameTree
{
    private GraphNode theRoot;
    private ArrayList<GraphNode> nodes;
    private HashMap<ArrayList<Integer>, GraphNode> nodesByValue; // Cache unique game states, allowing multiple parents to share a node.

    public GameTree()
    {
        theRoot = null;
        nodes = new ArrayList<>();
        nodesByValue = new HashMap<>();
    }

    public GameTree(ArrayList<Integer> rootValue)
    {
        nodes = new ArrayList<>();
        nodesByValue = new HashMap<>();

        ArrayList<Integer> storedValue =
                new ArrayList<Integer>(rootValue);

        theRoot = new GraphNode(storedValue);

        nodes.add(theRoot);
        nodesByValue.put(storedValue, theRoot);
    }

    public GraphNode getRoot()
    {
        return theRoot;
    }

    public void setRoot(GraphNode root)
    {
        theRoot = root;

        if(root != null && !nodes.contains(root))
        {
            nodes.add(root);
            nodesByValue.put(root.getValue(), root);
        }
    }

    // Reuse an existing node whenever an equivalent game state is encountered.
    public GraphNode addNode(ArrayList<Integer> value)
    {
        GraphNode existingNode = findNode(value);

        if(existingNode != null)
        {
            return existingNode;
        }

        ArrayList<Integer> storedValue =
                new ArrayList<Integer>(value);

        GraphNode newNode = new GraphNode(storedValue);

        nodes.add(newNode);
        nodesByValue.put(storedValue, newNode);

        if(theRoot == null)
        {
            theRoot = newNode;
        }

        return newNode;
    }

    public void addChild(GraphNode parent, GraphNode child)
    {
        if(parent == null || child == null)
        {
            return;
        }

        if(!nodes.contains(parent))
        {
            nodes.add(parent);
            nodesByValue.put(parent.getValue(), parent);
        }

        if(!nodes.contains(child))
        {
            nodes.add(child);
            nodesByValue.put(child.getValue(), child);
        }

        parent.addChild(child);
    }

    public void addChild(GraphNode parent,
                         ArrayList<Integer> childValue)
    {
        GraphNode child = addNode(childValue);
        addChild(parent, child);
    }

    public GraphNode findNode(ArrayList<Integer> value)
    {
        return nodesByValue.get(value);
    }

    public boolean contains(ArrayList<Integer> value)
    {
        return nodesByValue.containsKey(value);
    }

    public void remove(GraphNode node)
    {
        if(node == null)
        {
            return;
        }

        for(GraphNode currentNode : nodes)
        {
            currentNode.removeChild(node);
        }

        nodes.remove(node);
        nodesByValue.remove(node.getValue());

        if(theRoot == node)
        {
            theRoot = null;
        }
    }

    public void remove(ArrayList<Integer> value)
    {
        remove(findNode(value));
    }

    public void removeChild(GraphNode parent, GraphNode child)
    {
        if(parent != null)
        {
            parent.removeChild(child);
        }
    }

    public int size()
    {
        return nodes.size();
    }

    public void showTree()
    {
        showTreeHelper(theRoot, 0, new HashSet<>());
    }

    // Display the game tree without repeatedly printing shared subtrees.
    private void showTreeHelper(GraphNode node, int level,
                                HashSet<GraphNode> visited)
    {
        if(node == null)
        {
            return;
        }

        for(int i = 0; i < level; i++)
        {
            System.out.print("    ");
        }

        if(visited.contains(node))
        {
            System.out.println(node.getValue() + " (already shown)");
            return;
        }

        visited.add(node);

        if(node.getChildren().isEmpty())
        {
            System.out.println("*END* " + node.getValue());
            return;
        }

        System.out.println(node.getValue());

        for(GraphNode child : node.getChildren())
        {
            showTreeHelper(child, level + 1, visited);
        }
    }

    // Calculate the theoretical size of the fully expanded game tree without constructing it. BigInteger prevents numerical overflow.
    public BigInteger expandedTreeSize()
    {
        return expandedTreeSizeHelper(theRoot, new HashMap<>());
    }

    private BigInteger expandedTreeSizeHelper(GraphNode node, HashMap<GraphNode, BigInteger> cache)
    {
        if(node == null)
        {
            return BigInteger.ZERO;
        }

        // Memoize subtree sizes to avoid redundant recursive calculations.
        if(cache.containsKey(node))
        {
            return cache.get(node);
        }

        BigInteger count = BigInteger.ONE;

        for(GraphNode child : node.getChildren())
        {
            count = count.add(expandedTreeSizeHelper(child, cache));
        }

        cache.put(node, count);
        return count;
    }

    @Override
    public String toString()
    {
        return nodes.toString();
    }
}