package campusnav;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.ActionEvent;


public class MainGUI extends JFrame {

    // intra-campus graph: departments/buildings inside one campus
    CampusGraph graph = new CampusGraph();
    // inter-campus graph: distances/roads between different campuses
    CampusGraph campusGraph = new CampusGraph();

    BuildingBST bst = new BuildingBST();
    SearchHistory history = new SearchHistory();

    JTextField buildingField, fromField, toField, distanceField, searchField, findFromField, findToField;
    JTextField campusNameField, campusFromField, campusToField, campusDistanceField, campusRouteNameField;
    JTextField findCampusFromField, findCampusToField;
    JTextArea outputArea;

    int lastRouteDistance = -1; // used only by intra-campus "Show Travel Time"

    CardLayout cardLayout = new CardLayout();
    JPanel cardsPanel = new JPanel();

    // ---- theme ----
    Color bgColor = new Color(238, 242, 247);
    Color panelColor = Color.WHITE;
    Color accentColor = new Color(41, 98, 189);   // blue for intra-campus
    Color accentColor2 = new Color(180, 70, 40);  // orange/rust for inter-campus
    Color textColor = new Color(30, 30, 30);
    Font labelFont = new Font("Segoe UI", Font.PLAIN, 13);
    Font titleFont = new Font("Segoe UI", Font.BOLD, 14);
    Font buttonFont = new Font("Segoe UI", Font.BOLD, 13);

    public MainGUI() {
        setTitle("Smart Campus Navigation System");
        setSize(720, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(bgColor);
        setLayout(new BorderLayout(10, 10));

        JLabel headerLabel = new JLabel("Smart Campus Navigation System", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerLabel.setForeground(accentColor);
        headerLabel.setBorder(new EmptyBorder(15, 10, 5, 10));
        add(headerLabel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        outputArea.setBackground(new Color(25, 30, 40));
        outputArea.setForeground(new Color(120, 230, 160));
        outputArea.setMargin(new Insets(10, 10, 10, 10));
        outputArea.setText("Welcome! Choose Intra-Campus or Inter-Campus to get started.");

        JScrollPane outputScrollPane = new JScrollPane(outputArea);
        outputScrollPane.setBorder(new EmptyBorder(10, 15, 15, 15));
        outputScrollPane.setPreferredSize(new Dimension(600, 200));
        add(outputScrollPane, BorderLayout.SOUTH);

        cardsPanel.setLayout(cardLayout);
        cardsPanel.setBackground(bgColor);

        cardsPanel.add(buildStartScreen(), "start");
        cardsPanel.add(buildIntraScreen(), "intra");
        cardsPanel.add(buildInterScreen(), "inter");

        add(cardsPanel, BorderLayout.CENTER);

        cardLayout.show(cardsPanel, "start");
    }

    // ================= START SCREEN =================

    private JPanel buildStartScreen() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(bgColor);

        JPanel innerBox = new JPanel();
        innerBox.setLayout(new BoxLayout(innerBox, BoxLayout.Y_AXIS));
        innerBox.setBackground(bgColor);

        JLabel prompt = new JLabel("What would you like to do?");
        prompt.setFont(new Font("Segoe UI", Font.BOLD, 18));
        prompt.setForeground(textColor);
        prompt.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton intraBtn = styledButton("Intra-Campus Navigation", accentColor);
        intraBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        intraBtn.setMaximumSize(new Dimension(300, 50));
        intraBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));

        JButton interBtn = styledButton("Inter-Campus Navigation", accentColor2);
        interBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        interBtn.setMaximumSize(new Dimension(300, 50));
        interBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));

        intraBtn.addActionListener(e -> {
            outputArea.setText("Intra-Campus mode: manage buildings/departments within one campus.");
            cardLayout.show(cardsPanel, "intra");
        });

        interBtn.addActionListener(e -> {
            outputArea.setText("Inter-Campus mode: manage roads/distances between different campuses.");
            cardLayout.show(cardsPanel, "inter");
        });

        innerBox.add(prompt);
        innerBox.add(Box.createRigidArea(new Dimension(0, 30)));
        innerBox.add(intraBtn);
        innerBox.add(Box.createRigidArea(new Dimension(0, 15)));
        innerBox.add(interBtn);

        panel.add(innerBox);
        return panel;
    }

    // ================= INTRA-CAMPUS SCREEN =================

    private JPanel buildIntraScreen() {
        JPanel outer = new JPanel();
        outer.setLayout(new BorderLayout());
        outer.setBackground(bgColor);

        JButton backBtn = styledButton("<- Back", new Color(100, 100, 100));
        backBtn.addActionListener(e -> {
            outputArea.setText("Welcome! Choose Intra-Campus or Inter-Campus to get started.");
            cardLayout.show(cardsPanel, "start");
        });
        JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        backPanel.setBackground(bgColor);
        backPanel.add(backBtn);
        outer.add(backPanel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(bgColor);
        mainPanel.setBorder(new EmptyBorder(0, 15, 0, 15));

        JLabel intraTitle = new JLabel("INTRA-CAMPUS  (departments inside one campus)");
        intraTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        intraTitle.setForeground(accentColor);
        intraTitle.setBorder(new EmptyBorder(5, 0, 2, 0));
        mainPanel.add(intraTitle);

        JPanel p1 = createSectionPanel("Add Building / Department");
        buildingField = new JTextField(12);
        JButton addBuildingBtn = styledButton("Add Building", accentColor);
        p1.add(styledLabel("Building name:"));
        p1.add(buildingField);
        p1.add(addBuildingBtn);
        mainPanel.add(p1);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 8)));

        JPanel p2 = createSectionPanel("Add Path Between Departments (meters)");
        fromField = new JTextField(6);
        toField = new JTextField(6);
        distanceField = new JTextField(4);
        JButton addPathBtn = styledButton("Add Path", accentColor);
        p2.add(styledLabel("From:"));
        p2.add(fromField);
        p2.add(styledLabel("To:"));
        p2.add(toField);
        p2.add(styledLabel("Distance (m):"));
        p2.add(distanceField);
        p2.add(addPathBtn);
        mainPanel.add(p2);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 8)));

        JPanel p3 = createSectionPanel("Find Route / Displacement / Time");
        findFromField = new JTextField(6);
        findToField = new JTextField(6);
        JButton findRouteBtn = styledButton("Find Route", accentColor);
        JButton findDisplacementBtn = styledButton("Find Displacement", accentColor);
        JButton showTimeBtn = styledButton("Show Travel Time", accentColor);
        p3.add(styledLabel("From:"));
        p3.add(findFromField);
        p3.add(styledLabel("To:"));
        p3.add(findToField);
        p3.add(findRouteBtn);
        p3.add(findDisplacementBtn);
        p3.add(showTimeBtn);
        mainPanel.add(p3);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 8)));

        JPanel p4 = createSectionPanel("Search Building Records");
        searchField = new JTextField(10);
        JButton searchBtn = styledButton("Search Building", accentColor);
        p4.add(styledLabel("Building name:"));
        p4.add(searchField);
        p4.add(searchBtn);
        mainPanel.add(p4);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 8)));

        JPanel p5 = createSectionPanel("Search History");
        JButton historyBtn = styledButton("Show Recent Searches", accentColor);
        p5.add(historyBtn);
        mainPanel.add(p5);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        outer.add(scrollPane, BorderLayout.CENTER);

        addBuildingBtn.addActionListener((ActionEvent e) -> {
            String name = buildingField.getText().trim().toLowerCase();
            if (name.isEmpty()) return;
            graph.addBuilding(name);
            bst.insert(name);
            DBHelper.saveBuilding(name);
            outputArea.setText("Building added: " + name);
            buildingField.setText("");
        });

        addPathBtn.addActionListener((ActionEvent e) -> {
            String from = fromField.getText().trim().toLowerCase();
            String to = toField.getText().trim().toLowerCase();
            String distText = distanceField.getText().trim();
            if (from.isEmpty() || to.isEmpty() || distText.isEmpty()) return;

            int dist = Integer.parseInt(distText);
            graph.addPath(from, to, dist);
            bst.insert(from);
            bst.insert(to);
            DBHelper.saveBuilding(from);
            DBHelper.saveBuilding(to);
            DBHelper.savePath(from, to, dist);

            outputArea.setText("Path added: " + from + " <-> " + to + " (" + dist + " meters)");
            fromField.setText("");
            toField.setText("");
            distanceField.setText("");
        });

        findRouteBtn.addActionListener((ActionEvent e) -> {
            String from = findFromField.getText().trim().toLowerCase();
            String to = findToField.getText().trim().toLowerCase();
            if (from.isEmpty() || to.isEmpty()) return;

            MyLinkedList<String> path = PathFinder.findPath(graph, from, to);
            history.addSearch(from, to);
            DBHelper.saveSearch(from, to);

            if (path == null) {
                lastRouteDistance = -1;
                outputArea.setText("No path found between " + from + " and " + to);
                return;
            }

            int routeDistance = PathFinder.getTotalDistance(graph, path);
            lastRouteDistance = routeDistance;

            outputArea.setText("Shortest Route: " + String.join(" -> ", path)
                    + "\nRoute Distance: " + routeDistance + " meters");
        });

        findDisplacementBtn.addActionListener((ActionEvent e) -> {
            String from = findFromField.getText().trim().toLowerCase();
            String to = findToField.getText().trim().toLowerCase();
            if (from.isEmpty() || to.isEmpty()) return;

            if (!graph.hasBuilding(from) || !graph.hasBuilding(to)) {
                outputArea.setText("One or both buildings do not exist.");
                return;
            }

            Integer displacement = PathFinder.getDirectDistance(graph, from, to);
            if (displacement == null) {
                outputArea.setText("Displacement: No direct path exists between " + from + " and " + to);
            } else {
                outputArea.setText("Displacement (direct distance): " + displacement + " meters");
            }
        });

        showTimeBtn.addActionListener((ActionEvent e) -> {
            if (lastRouteDistance == -1) {
                outputArea.setText("Please click 'Find Route' first, then check travel time.");
                return;
            }
            double normalTime = PathFinder.getNormalWalkTime(lastRouteDistance);
            double fastTime = PathFinder.getFastWalkTime(lastRouteDistance);
            outputArea.setText("Estimated Travel Time (route: " + lastRouteDistance + " meters):\n"
                    + "- Normal walk speed: " + Math.round(normalTime) + " sec\n"
                    + "- Fast walk speed: " + Math.round(fastTime) + " sec");
        });

        searchBtn.addActionListener((ActionEvent e) -> {
            String name = searchField.getText().trim().toLowerCase();
            if (name.isEmpty()) return;
            boolean found = bst.search(name);
            outputArea.setText(found ? name + " exists in campus records." : name + " not found.");
        });

        historyBtn.addActionListener((ActionEvent e) -> {
            outputArea.setText("Recent searches:\n" + history.getRecent());
        });

        return outer;
    }

    // ================= INTER-CAMPUS SCREEN =================

    private JPanel buildInterScreen() {
        JPanel outer = new JPanel();
        outer.setLayout(new BorderLayout());
        outer.setBackground(bgColor);

        JButton backBtn = styledButton("<- Back", new Color(100, 100, 100));
        backBtn.addActionListener(e -> {
            outputArea.setText("Welcome! Choose Intra-Campus or Inter-Campus to get started.");
            cardLayout.show(cardsPanel, "start");
        });
        JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        backPanel.setBackground(bgColor);
        backPanel.add(backBtn);
        outer.add(backPanel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(bgColor);
        mainPanel.setBorder(new EmptyBorder(0, 15, 0, 15));

        JLabel interTitle = new JLabel("INTER-CAMPUS  (between two different campuses — distance in kilometers)");
        interTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        interTitle.setForeground(accentColor2);
        interTitle.setBorder(new EmptyBorder(5, 0, 2, 0));
        mainPanel.add(interTitle);

        // --- add campus (register a campus by its own name, e.g. "islamabad", "lahore") ---
        JPanel p8 = createSectionPanel("Add Campus (use city/campus name, e.g. islamabad, lahore)");
        campusNameField = new JTextField(12);
        JButton addCampusBtn = styledButton("Add Campus", accentColor2);
        p8.add(styledLabel("Campus name:"));
        p8.add(campusNameField);
        p8.add(addCampusBtn);
        mainPanel.add(p8);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 8)));

        // --- add road between campuses (road name is separate from campus name) ---
        JPanel p6 = createSectionPanel("Add Road Between Campuses (kilometers)");
        campusFromField = new JTextField(6);
        campusToField = new JTextField(6);
        campusDistanceField = new JTextField(4);
        campusRouteNameField = new JTextField(8);
        JButton addCampusPathBtn = styledButton("Add Campus Road", accentColor2);
        p6.add(styledLabel("From Campus:"));
        p6.add(campusFromField);
        p6.add(styledLabel("To Campus:"));
        p6.add(campusToField);
        p6.add(styledLabel("Distance (km):"));
        p6.add(campusDistanceField);
        p6.add(styledLabel("Road Name (e.g. GT Road):"));
        p6.add(campusRouteNameField);
        p6.add(addCampusPathBtn);
        mainPanel.add(p6);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 8)));

        // --- find route / displacement (use campus names here, NOT road names) ---
        JPanel p7 = createSectionPanel("Find Route / Displacement (enter campus names, not road names)");
        findCampusFromField = new JTextField(6);
        findCampusToField = new JTextField(6);
        JButton findCampusRouteBtn = styledButton("Find Route", accentColor2);
        JButton findCampusDisplacementBtn = styledButton("Find Displacement", accentColor2);
        p7.add(styledLabel("From Campus:"));
        p7.add(findCampusFromField);
        p7.add(styledLabel("To Campus:"));
        p7.add(findCampusToField);
        p7.add(findCampusRouteBtn);
        p7.add(findCampusDisplacementBtn);
        mainPanel.add(p7);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        outer.add(scrollPane, BorderLayout.CENTER);

        addCampusBtn.addActionListener((ActionEvent e) -> {
            String name = campusNameField.getText().trim().toLowerCase();
            if (name.isEmpty()) return;
            campusGraph.addBuilding(name);
            DBHelper.saveCampus(name);
            outputArea.setText("Campus added: " + name);
            campusNameField.setText("");
        });

        addCampusPathBtn.addActionListener((ActionEvent e) -> {
            String from = campusFromField.getText().trim().toLowerCase();
            String to = campusToField.getText().trim().toLowerCase();
            String distText = campusDistanceField.getText().trim();
            String routeName = campusRouteNameField.getText().trim();
            if (from.isEmpty() || to.isEmpty() || distText.isEmpty()) return;
            if (routeName.isEmpty()) routeName = "Unnamed Road";

            int dist = Integer.parseInt(distText);
            campusGraph.addPath(from, to, dist, routeName);
            DBHelper.saveCampus(from);
            DBHelper.saveCampus(to);
            DBHelper.saveCampusPath(from, to, dist, routeName);

            outputArea.setText("Campus road added: " + from + " <-> " + to
                    + " via " + routeName + " (" + dist + " km)");
            campusFromField.setText("");
            campusToField.setText("");
            campusDistanceField.setText("");
            campusRouteNameField.setText("");
        });

        findCampusRouteBtn.addActionListener((ActionEvent e) -> {
            String from = findCampusFromField.getText().trim().toLowerCase();
            String to = findCampusToField.getText().trim().toLowerCase();
            if (from.isEmpty() || to.isEmpty()) return;

            MyLinkedList<String> path = PathFinder.findPath(campusGraph, from, to);

            if (path == null) {
                outputArea.setText("No path found between campus " + from + " and campus " + to);
                return;
            }

            int routeDistance = PathFinder.getTotalDistance(campusGraph, path);

            outputArea.setText("Shortest Inter-Campus Route: " + String.join(" -> ", path)
                    + "\nRoute Distance: " + routeDistance + " km");
        });

        findCampusDisplacementBtn.addActionListener((ActionEvent e) -> {
            String from = findCampusFromField.getText().trim().toLowerCase();
            String to = findCampusToField.getText().trim().toLowerCase();
            if (from.isEmpty() || to.isEmpty()) return;

            if (!campusGraph.hasBuilding(from) || !campusGraph.hasBuilding(to)) {
                outputArea.setText("One or both campuses do not exist. Check the campus name (not the road name).");
                return;
            }

            MyArrayList<Edge> routes = PathFinder.getAllDirectRoutes(campusGraph, from, to);

            if (routes.isEmpty()) {
                outputArea.setText("Displacement: No direct road exists between campus " + from + " and campus " + to);
                return;
            }

            Edge shortest = routes.get(0);
            for (Edge r : routes) {
                if (r.distance < shortest.distance) {
                    shortest = r;
                }
            }

            StringBuilder result = new StringBuilder();
            result.append("Available roads between ").append(from).append(" and ").append(to).append(":\n");
            for (Edge r : routes) {
                String label = (r.routeName == null) ? "Unnamed Road" : r.routeName;
                result.append("- ").append(label).append(": ").append(r.distance).append(" km\n");
            }

            result.append("\nShortest Displacement: ")
                    .append(shortest.distance).append(" km via ")
                    .append(shortest.routeName == null ? "Unnamed Road" : shortest.routeName);

            outputArea.setText(result.toString());
        });

        return outer;
    }

    // ================= HELPERS =================

    private JPanel createSectionPanel(String title) {
        JPanel panel = new JPanel();
        panel.setBackground(panelColor);
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(210, 215, 225)), title,
                TitledBorder.LEFT, TitledBorder.TOP, titleFont, accentColor));
        return panel;
    }

    private JLabel styledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(labelFont);
        label.setForeground(textColor);
        return label;
    }

    private JButton styledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(buttonFont);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(6, 12, 6, 12));
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainGUI gui = new MainGUI();

            for (String name : DBHelper.loadBuildings()) {
                gui.graph.addBuilding(name);
                gui.bst.insert(name);
            }
            for (Object[] row : DBHelper.loadPaths()) {
                gui.graph.addPath((String) row[0], (String) row[1], (int) row[2]);
            }

            for (String name : DBHelper.loadCampuses()) {
                gui.campusGraph.addBuilding(name);
            }
            for (Object[] row : DBHelper.loadCampusPaths()) {
                gui.campusGraph.addPath((String) row[0], (String) row[1], (int) row[2], (String) row[3]);
            }

            gui.setVisible(true);
        });
    }
}