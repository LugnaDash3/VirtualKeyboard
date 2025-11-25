import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

public class VirtualKeyboard extends JFrame implements ActionListener {

    private JTextArea display;
    private JPanel keyboardPanel;

    private boolean shiftPressed = false;
    private boolean capsLockOn = false;

    private Map<String, String> shiftMap = new HashMap<>();

    public VirtualKeyboard() {
        setTitle("Virtual Laptop Keyboard");
        setSize(1200, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        
        initShiftMap();

        
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenu editMenu = new JMenu("Edit");
        JMenu helpMenu = new JMenu("Help");
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);

        
        display = new JTextArea(5, 50);
        display.setFont(new Font("Consolas", Font.PLAIN, 20));
        display.setLineWrap(true);
        display.setWrapStyleWord(true);
        display.setFocusable(true);
        add(new JScrollPane(display), BorderLayout.NORTH);

        
        keyboardPanel = new JPanel();
        keyboardPanel.setLayout(new GridLayout(6, 1, 5, 5));
        add(keyboardPanel, BorderLayout.CENTER);

        
        addRow(new String[]{"Esc","F1","F2","F3","F4","F5","F6","F7","F8","F9","F10","F11","F12","PrtSc","Del"});
        addRow(new String[]{"`","1","2","3","4","5","6","7","8","9","0","-","=","Backspace"});
        addRow(new String[]{"Tab","Q","W","E","R","T","Y","U","I","O","P","[","]","\\"});
        addRow(new String[]{"Caps","A","S","D","F","G","H","J","K","L",";","'","Enter"});
        addRow(new String[]{"Shift","Z","X","C","V","B","N","M",",",".","/","Shift"});
        addRow(new String[]{"Ctrl","Win","Alt","Space","Alt","Win","Menu","Ctrl","Left","Down","Up","Right"});

        setVisible(true);
    }

    private void initShiftMap() {
        shiftMap.put("1","!");
        shiftMap.put("2","@");
        shiftMap.put("3","#");
        shiftMap.put("4","$");
        shiftMap.put("5","%");
        shiftMap.put("6","^");
        shiftMap.put("7","&");
        shiftMap.put("8","*");
        shiftMap.put("9","(");
        shiftMap.put("0",")");
        shiftMap.put("-", "_");
        shiftMap.put("=", "+");
        shiftMap.put("`", "~");
        shiftMap.put("[", "{");
        shiftMap.put("]", "}");
        shiftMap.put("\\", "|");
        shiftMap.put(";", ":");
        shiftMap.put("'", "\"");
        shiftMap.put(",", "<");
        shiftMap.put(".", ">");
        shiftMap.put("/", "?");
    }

    private void addRow(String[] keys) {
        JPanel row = new JPanel();
        row.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
        for (String key : keys) {
            JButton btn = new JButton(key);
            btn.setFont(new Font("Arial", Font.BOLD, 14));
            if (key.equals("Backspace") || key.equals("Enter") || key.equals("Shift") || key.equals("Caps") || key.equals("Space")) {
                btn.setPreferredSize(new Dimension(key.equals("Space") ? 300 : 100, 50));
            } else {
                btn.setPreferredSize(new Dimension(60, 50));
            }
            btn.addActionListener(this);
            row.add(btn);
        }
        keyboardPanel.add(row);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String key = ((JButton)e.getSource()).getText();

        switch(key) {
            case "Backspace":
                String text = display.getText();
                if (!text.isEmpty()) display.setText(text.substring(0, text.length() - 1));
                break;
            case "Enter":
                display.append("\n");
                break;
            case "Tab":
                display.append("    ");
                break;
            case "Space":
                display.append(" ");
                break;
            case "Shift":
                shiftPressed = !shiftPressed;
                break;
            case "Caps":
                capsLockOn = !capsLockOn;
                break;
            case "Ctrl": case "Alt": case "Win": case "Menu": case "Esc": case "PrtSc": case "Del":
            case "F1": case "F2": case "F3": case "F4": case "F5": case "F6": case "F7": case "F8":
            case "F9": case "F10": case "F11": case "F12": case "Left": case "Right": case "Up": case "Down":
                display.append("[" + key + "]");
                break;
            default:
                
                String output = key;
                if (shiftPressed) {
                    if (shiftMap.containsKey(key)) output = shiftMap.get(key);
                    else output = key.toUpperCase();
                } else if (capsLockOn && key.length() == 1 && Character.isLetter(key.charAt(0))) {
                    output = key.toUpperCase();
                }
                display.append(output);
                if (shiftPressed) shiftPressed = false; 
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VirtualKeyboard());
    }
}
