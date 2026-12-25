import java.util.ArrayList;

public class GraphNode
{
    private final ArrayList<Integer> value;
    private ArrayList<GraphNode> children;
    private boolean expanded; // Tracks whether this node's possible moves have been generated.

    public GraphNode(ArrayList<Integer> initialState)
    {
        value = new ArrayList<>(initialState);
        children = new ArrayList<>();
        expanded = false;
    }

    // Return a copy to prevent modification of cached game states.
    public ArrayList<Integer> getValue()
    {
        return new ArrayList<>(value);
    }

    public ArrayList<GraphNode> getChildren()
    {
        return children;
    }

    // Prevent duplicate connections between game states.
    public void addChild(GraphNode child)
    {
        if(child != null && !children.contains(child))
        {
            children.add(child);
        }
    }

    public void removeChild(GraphNode child)
    {
        children.remove(child);
    }

    public boolean hasChild(GraphNode child)
    {
        return children.contains(child);
    }

    public boolean isExpanded()
    {
        return expanded;
    }

    public void setExpanded(boolean e)
    {
        expanded = e;
    }

    @Override
    public String toString()
    {
        return value.toString();
    }
}