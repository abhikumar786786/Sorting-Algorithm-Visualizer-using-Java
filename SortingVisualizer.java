import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class SortingVisualizer extends JPanel {

    private int[] array;
    private int size = 50;
    private int delay = 50;

    public SortingVisualizer() {
        generateArray();
    }

    private void generateArray() {
        array = new int[size];
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            array[i] = rand.nextInt(300) + 10;
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < array.length; i++) {
            g.setColor(Color.CYAN);
            g.fillRect(i * 15, getHeight() - array[i], 10, array[i]);
        }
    }

    public void bubbleSort() {
        new Thread(() -> {
            for (int i = 0; i < array.length - 1; i++) {
                for (int j = 0; j < array.length - i - 1; j++) {
                    if (array[j] > array[j + 1]) {
                        int temp = array[j];
                        array[j] = array[j + 1];
                        array[j + 1] = temp;
                    }
                    repaint();
                    try {
                        Thread.sleep(delay);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }).start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Sorting Visualizer - Java");
        SortingVisualizer panel = new SortingVisualizer();

        JButton generateBtn = new JButton("Generate Array");
        JButton sortBtn = new JButton("Bubble Sort");

        generateBtn.addActionListener(e -> panel.generateArray());
        sortBtn.addActionListener(e -> panel.bubbleSort());

        JPanel controls = new JPanel();
        controls.add(generateBtn);
        controls.add(sortBtn);

        frame.setLayout(new BorderLayout());
        frame.add(panel, BorderLayout.CENTER);
        frame.add(controls, BorderLayout.SOUTH);

        frame.setSize(800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
