package campusnav;

// an edge stores the neighbour building/campus name, distance, and an optional route name
// route name is used for inter-campus paths (e.g. "GT Road", "Motorway") - null for intra-campus paths
public class Edge {
    String to;
    int distance;
    String routeName;

    public Edge(String to, int distance) {
        this(to, distance, null);
    }

    public Edge(String to, int distance, String routeName) {
        this.to = to;
        this.distance = distance;
        this.routeName = routeName;
    }
}