import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class SpaceInvaders extends JPanel implements KeyListener, ActionListener {

    private Timer timer;
    private int delay = 15;

    // Player
    private int playerX = 310;
