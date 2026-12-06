package Assignment_EDP;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;


public class Animation extends JPanel implements ActionListener, WindowListener, ChangeListener {
    static final int FPS_MIN = 0;
    static final int FPS_MAX = 30;
    static final int FPS_INIT = 10;
    int frameNumber = 1;
    int NUM_FRAMES = 14;
    ImageIcon[] image = new ImageIcon[NUM_FRAMES];
    int delay;
    Timer timer;
    boolean frozen = false;

    JLabel photo;

    public Animation() {
        setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));

        delay = 1000 / FPS_INIT;

        JLabel sliderLabel = new JLabel("Frames per Second (FPS)", JLabel.CENTER);
        sliderLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JSlider framePerSecond = new JSlider(JSlider.HORIZONTAL, FPS_MIN, FPS_MAX, FPS_INIT);

        framePerSecond.addChangeListener(this);

        framePerSecond.setMajorTickSpacing(10);
        framePerSecond.setMinorTickSpacing(2);
        framePerSecond.setPaintTicks(true);
        framePerSecond.setPaintLabels(true);
        framePerSecond.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        Font font = new Font("Serif", Font.ITALIC, 15);
        framePerSecond.setFont(font);

        photo = new JLabel();
        photo.setHorizontalAlignment(JLabel.CENTER);
        photo.setAlignmentX(Component.CENTER_ALIGNMENT);
        photo.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLoweredBevelBorder(), BorderFactory.createEmptyBorder(0, 0, 10, 0)));
        updatePicture(1);

        add(sliderLabel);
        add(framePerSecond);
        add(photo);
        setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        timer = new Timer(delay, this);
        timer.setInitialDelay(delay * 7);
        timer.setCoalesce(true);
    }

    void addWindowListener(Window w) {
        w.addWindowListener(this);
    }

    public void stateChanged(ChangeEvent e) {
        JSlider source = (JSlider) e.getSource();
        if (!source.getValueIsAdjusting()) {
            int fps = (int) source.getValue();
            if (fps == 0) {
                if (!frozen) stopAnimation();
            } else {
                delay = 1000 / fps;
                timer.setDelay(delay);
                timer.setInitialDelay(delay * 10);
                if (frozen) startAnimation();
            }
        }
    }

    public void startAnimation() {
        timer.start();
        frozen = false;
    }

    public void stopAnimation() {
        timer.stop();
        frozen = true;
    }

    public void actionPerformed(ActionEvent e) {
        if (frameNumber == (NUM_FRAMES - 1)) {
            frameNumber = 1;
        } else {
            frameNumber++;
        }
        updatePicture(frameNumber);

        if (frameNumber == (NUM_FRAMES - 2) || frameNumber == (NUM_FRAMES / 3 - 2)) {
            timer.restart();
        }
    }

    protected void updatePicture(int frameNum) {
        if (image[frameNumber] == null) {
            image[frameNumber] = createImageIcon("Luffy/luffy"
                                                 + frameNumber 
                                                 + ".png");
        }

        if (image[frameNum] != null) {
            photo.setIcon(image[frameNum]);
        } else {
            photo.setText("image #" + frameNum + " not found!");
        }
    }

    protected static ImageIcon createImageIcon(String path) {
        java.net.URL imgURL = Animation.class.getResource(path);
        if (imgURL != null) {
            return new ImageIcon(imgURL);
        } else {
            System.err.println("Couldn't find file: " + path);
            return null;
        }
    }

    @Override
    public void windowOpened(WindowEvent e) {}
    @Override
    public void windowClosing(WindowEvent e) {}
    @Override
    public void windowClosed(WindowEvent e) {}
    @Override
    public void windowIconified(WindowEvent e) {
        stopAnimation();
    }
    @Override
    public void windowDeiconified(WindowEvent e) {
        startAnimation();
    }
    @Override
    public void windowActivated(WindowEvent e) {}
    @Override
    public void windowDeactivated(WindowEvent e) {}

    public static void createAndShowGUI() {
        JFrame frame = new JFrame("Animation Ryu");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Animation animator = new Animation();

        frame.add(animator, BorderLayout.CENTER);

        frame.pack();
        frame.setVisible(true);
        animator.startAnimation();
        frame.setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        UIManager.put("swing.boldMetal", Boolean.FALSE);

        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }
}