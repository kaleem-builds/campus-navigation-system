package campusnav;

// finds shortest path between two buildings/campuses using Dijkstra's Algorithm (distance based, not hop based)
// NOTE: this now runs entirely on OUR OWN data structures (MyHashMap, MyHashSet,
// MyPriorityQueue + MyComparator, MyLinkedList) instead of java.util - so the
// custom DSA module is actually wired into the real pathfinding logic, not just
// sitting there unused.
public class PathFinder {

    // average human walking speeds in meters per second (used only for intra-campus)
    public static final double NORMAL_SPEED = 1.4; // normal walk ~5 km/h
    public static final double FAST_SPEED = 1.8;    // fast walk ~6.5 km/h

    public static MyLinkedList<String> findPath(CampusGraph graph, String start, String end) {

        if (!graph.hasBuilding(start) || !graph.hasBuilding(end)) {
            return null; // one of the nodes doesn't exist
        }

        MyHashMap<String, Integer> dist = new MyHashMap<>();      // shortest known distance to each node
        MyHashMap<String, String> parent = new MyHashMap<>();     // to rebuild the path later
        MyHashSet<String> visited = new MyHashSet<>();

        // priority queue picks the node with smallest known distance first
        // comparator looks up the *current* dist map value for each node - this is
        // exactly what MyComparator was built for
        MyComparator<String> byDistance = (a, b) ->
                Integer.compare(dist.getOrDefault(a, Integer.MAX_VALUE), dist.getOrDefault(b, Integer.MAX_VALUE));

        MyPriorityQueue<String> pq = new MyPriorityQueue<>(byDistance);

        dist.put(start, 0);
        pq.add(start);

        while (!pq.isEmpty()) {
            String current = pq.poll();

            if (visited.contains(current)) continue;
            visited.add(current);

            if (current.equals(end)) break;

            MyLinkedList<Edge> neighbours = graph.getNeighbours(current);
            if (neighbours == null) continue;

            for (Edge e : neighbours) {
                if (visited.contains(e.to)) continue;

                int newDist = dist.get(current) + e.distance;

                // agar naya path purane se chota hai, to update kar do
                // (multiple edges/routes ke case mein ye automatically sabse chota utha leta hai)
                if (newDist < dist.getOrDefault(e.to, Integer.MAX_VALUE)) {
                    dist.put(e.to, newDist);
                    parent.put(e.to, current);
                    pq.add(e.to);
                }
            }
        }

        if (!dist.containsKey(end)) return null; // no path exists at all

        // rebuild path by walking back through parent map
        MyLinkedList<String> path = new MyLinkedList<>();
        String node = end;
        while (node != null) {
            path.addFirst(node);
            node = parent.get(node);
        }
        return path;
    }

    // adds up the distance of every step in the path (path must come from findPath)
    public static int getTotalDistance(CampusGraph graph, MyLinkedList<String> path) {
        int total = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            String from = path.get(i);
            String to = path.get(i + 1);
            MyLinkedList<Edge> neighbours = graph.getNeighbours(from);
            int minStep = Integer.MAX_VALUE;
            for (Edge e : neighbours) {
                if (e.to.equals(to) && e.distance < minStep) {
                    minStep = e.distance;
                }
            }
            total += minStep;
        }
        return total;
    }

    // returns the shortest direct edge distance between start and end (null if no direct edge)
    public static Integer getDirectDistance(CampusGraph graph, String start, String end) {
        MyLinkedList<Edge> neighbours = graph.getNeighbours(start);
        if (neighbours == null) return null;
        Integer shortest = null;
        for (Edge e : neighbours) {
            if (e.to.equals(end)) {
                if (shortest == null || e.distance < shortest) {
                    shortest = e.distance;
                }
            }
        }
        return shortest;
    }

    // returns ALL direct routes between start and end (used for inter-campus, where multiple named roads may exist)
    public static MyArrayList<Edge> getAllDirectRoutes(CampusGraph graph, String start, String end) {
        MyArrayList<Edge> result = new MyArrayList<>();
        MyLinkedList<Edge> neighbours = graph.getNeighbours(start);
        if (neighbours == null) return result;
        for (Edge e : neighbours) {
            if (e.to.equals(end)) {
                result.add(e);
            }
        }
        return result;
    }

    // calculates time (in seconds) needed to walk a given distance at normal speed
    public static double getNormalWalkTime(int distanceMeters) {
        return distanceMeters / NORMAL_SPEED;
    }

    // calculates time (in seconds) needed to walk a given distance at fast speed
    public static double getFastWalkTime(int distanceMeters) {
        return distanceMeters / FAST_SPEED;
    }
}
