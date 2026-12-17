package campusnav;

// keeps track of the last searches the user made, most recent on top
public class SearchHistory {

    MyStack<String> history = new MyStack<>();

    public void addSearch(String from, String to) {
        history.push(from + " -> " + to);
    }

    // returns last 5 searches, most recent first
    public String getRecent() {
        StringBuilder sb = new StringBuilder();
        int count = 0;
        for (int i = history.size() - 1; i >= 0 && count < 5; i--) {
            sb.append(history.get(i)).append("\n");
            count++;
        }
        if (sb.length() == 0) sb.append("No searches yet.");
        return sb.toString();
    }
}
