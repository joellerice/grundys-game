import java.util.*;

public class Driver
{
    private static GameTree tree;
    private static int num;

    public static void main(String[] arg)
    {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the amount of starting counters for Grundy's Game: ");
        int num = input.nextInt();

        ArrayList<Integer> startingState = new ArrayList<Integer>();
        startingState.add(num);

        tree = new GameTree(startingState);

        generateTree(tree.getRoot());

        tree.showTree();

        System.out.println("Number of unique nodes: " + tree.size());
        System.out.println("Number of nodes in expanded tree: " + tree.expandedTreeSize());
    }

    // Recursively generate all reachable game states.
    public static void generateTree(GraphNode currentNode)
    {
        // Avoid expanding a game state that has already been explored.
        if(currentNode == null || currentNode.isExpanded())
        {
            return;
        }

        currentNode.setExpanded(true);

        ArrayList<Integer> currentState = currentNode.getValue();

        for(int index = 0; index < currentState.size(); index++)
        {
            int pileSize = currentState.get(index);

            // Split piles into unequal positive parts without repeating reversed splits.
            for(int i = 1; i < pileSize - i; i++)
            {
                ArrayList<Integer> nextState =
                        new ArrayList<Integer>(currentState);

                nextState.remove(index);
                nextState.add(pileSize - i);
                nextState.add(i);

                // Standardize pile order so equivalent states share the same cache key.
                Collections.sort(nextState);

                GraphNode child = tree.addNode(nextState);

                tree.addChild(currentNode, child);

                generateTree(child);
            }
        }
    }
}