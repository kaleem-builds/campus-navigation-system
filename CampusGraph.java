package campusnav;

// this class represents the whole campus map as a graph
// each building/campus name maps to a MyLinkedList of edges (its neighbours)
// uses our own MyHashMap + MyLinkedList instead of java.util, so the graph itself
// is built entirely on the custom data structures
public class CampusGraph {

    MyHashMap<String, MyLinkedList<Edge>> adjList = new MyHashMap<>();

    public void addBuilding(String name) {
        if (!adjList.containsKey(name)) {
            adjList.put(name, new MyLinkedList<Edge>());
        }
    }

    // add a path with no route name (used for intra-campus departments)
    public void addPath(String from, String to, int distance) {
        addPath(from, to, distance, null);
    }

    // add a path with a route name (used for inter-campus, e.g. "GT Road", "Motorway")
    // both directions since it's undirected, and multiple edges between same two nodes are allowed
    public void addPath(String from, String to, int distance, String routeName) {
        addBuilding(from);
        addBuilding(to);
        adjList.get(from).add(new Edge(to, distance, routeName));
        adjList.get(to).add(new Edge(from, distance, routeName));
    }

    public MyLinkedList<Edge> getNeighbours(String building) {
        return adjList.get(building);
    }

    public boolean hasBuilding(String name) {
        return adjList.containsKey(name);
    }

    // returns all building/campus names known to the graph
    public MyArrayList<String> getAllBuildings() {
        return adjList.keys();
    }
}
