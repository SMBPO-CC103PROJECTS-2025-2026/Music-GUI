// ===========================
// PlayerWindow.java
// ===========================

package PlayerGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.ArrayList;
import java.util.Random;

public class PlayerWindow extends JFrame {

    // Audio Object
    private AudioManager audioManager;

    // Labels
    private JLabel songLabel;
    private JLabel artistLabel;

    // Slider
    private JSlider progressBar;

    // Buttons
    private JButton playPauseBtn;
    private JButton shuffleBtn;
    private JButton loopBtn;

    // Timer
    private Timer progressTimer;

    // Playlist
    private DefaultListModel<String> playlistModel;
    private JList<String> playlistList;

    private ArrayList<File> playlistFiles;

    private int currentSongIndex = -1;

    public PlayerWindow() {

        super("Music Player");

        audioManager = new AudioManager();

        playlistFiles = new ArrayList<>();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(360, 650);

        setResizable(false);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        add(playerCard());

        setVisible(true);
    }

    private JPanel playerCard() {

        JPanel panel = new JPanel();

        panel.setLayout(new BoxLayout(panel,
                BoxLayout.Y_AXIS));

        panel.setBackground(Color.BLACK);

        // Album Art
        JPanel albumArt = new JPanel();

        albumArt.setPreferredSize(
                new Dimension(260, 220));

        albumArt.setMaximumSize(
                new Dimension(260, 220));

        albumArt.setBackground(Color.GRAY);

        albumArt.setAlignmentX(CENTER_ALIGNMENT);

        JLabel icon = new JLabel("♬");

        icon.setFont(new Font("Serif",
                Font.PLAIN, 60));

        icon.setForeground(Color.WHITE);

        albumArt.add(icon);

        // Song Label
        songLabel = new JLabel("No Song Loaded");

        songLabel.setForeground(Color.WHITE);

        songLabel.setFont(new Font("Serif",
                Font.BOLD, 16));

        songLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Artist
        artistLabel = new JLabel("Unknown Artist");

        artistLabel.setForeground(Color.GREEN);

        artistLabel.setAlignmentX(CENTER_ALIGNMENT);

        // Progress Bar
        progressBar = new JSlider(0, 100, 0);

        progressBar.setMaximumSize(
                new Dimension(260, 30));

        progressBar.addChangeListener(e -> {

            if (progressBar.getValueIsAdjusting()
                    && audioManager.getClip() != null) {

                long pos = (long) (progressBar.getValue()
                        / 100.0
                        * audioManager.getClip()
                                .getMicrosecondLength());

                audioManager.getClip()
                        .setMicrosecondPosition(pos);
            }
        });

        // Controls
        JPanel controls = new JPanel(
                new BorderLayout());

        controls.setBackground(Color.BLACK);

        // Shuffle
        shuffleBtn = makeControlBtn("🔀");

        shuffleBtn.addActionListener(
                e -> shuffleSong());

        JPanel left = new JPanel();

        left.setBackground(Color.BLACK);

        left.add(shuffleBtn);
 
        // Center Controls
        JPanel center = new JPanel(
                new FlowLayout(
                        FlowLayout.CENTER,
                        15,
                        5));

        center.setBackground(Color.BLACK);

        JButton prevBtn = makeControlBtn("⏮");

        playPauseBtn = makeControlBtn("▶");

        JButton nextBtn = makeControlBtn("⏭");

        prevBtn.addActionListener(
                e -> playPrevious());

        playPauseBtn.addActionListener(e -> {

            audioManager.togglePlayPause();

            if (audioManager.isPlaying()) {

                playPauseBtn.setText("⏸");

            } else {

                playPauseBtn.setText("▶");
            }
        });

        nextBtn.addActionListener(
                e -> playNext());

        center.add(prevBtn);

        center.add(playPauseBtn);

        center.add(nextBtn);

        // Loop
        loopBtn = makeControlBtn("🔁");

        loopBtn.addActionListener(e -> {

            boolean loop = !audioManager.isLoop();

            audioManager.setLoop(loop);

            if (loop) {

                loopBtn.setBackground(
                        Color.YELLOW);

            } else {

                loopBtn.setBackground(
                        Color.GREEN);
            }
        });

        JPanel right = new JPanel();

        right.setBackground(Color.BLACK);

        right.add(loopBtn);

        controls.add(left, BorderLayout.WEST);

        controls.add(center, BorderLayout.CENTER);

        controls.add(right, BorderLayout.EAST);

        // Playlist
        JLabel playlistLabel = new JLabel("Playlist");

        playlistLabel.setForeground(Color.WHITE);

        playlistLabel.setAlignmentX(
                CENTER_ALIGNMENT);

        playlistModel = new DefaultListModel<>();

        playlistList = new JList<>(playlistModel);

        JScrollPane scrollPane = new JScrollPane(playlistList);

        scrollPane.setMaximumSize(
                new Dimension(300, 150));

        // Double Click Play
        playlistList.addMouseListener(
                new MouseAdapter() {

                    public void mouseClicked(
                            MouseEvent e) {

                        if (e.getClickCount() == 2) {

                            int index = playlistList
                                    .getSelectedIndex();

                            loadSong(index);
                        }
                    }
                });

        // Load Button
        // Load Button
        JButton loadBtn = new JButton("Add WAV Music");

        // Center Alignment
        loadBtn.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        // Style
        loadBtn.setBackground(Color.GREEN);

        loadBtn.setForeground(Color.BLACK);

        loadBtn.setFocusPainted(false);

        loadBtn.setFont(
                new Font("Arial",
                        Font.BOLD,
                        14));

        loadBtn.setBorder(
                BorderFactory.createLineBorder(
                        Color.YELLOW,
                        2));

        // Glow Effect When Clicked
        loadBtn.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mousePressed(
                            MouseEvent e) {

                        loadBtn.setBackground(
                                Color.YELLOW);

                        loadBtn.setBorder(
                                BorderFactory.createLineBorder(
                                        Color.WHITE,
                                        3));
                    }

                    @Override
                    public void mouseReleased(
                            MouseEvent e) {

                        loadBtn.setBackground(
                                Color.GREEN);

                        loadBtn.setBorder(
                                BorderFactory.createLineBorder(
                                        Color.YELLOW,
                                        2));
                    }
                });

        panel.add(Box.createVerticalStrut(10));

        loadBtn.setMaximumSize(
                new Dimension(170, 35));

        // Title
        JLabel titleLabel = new JLabel("MUSIFY");

        titleLabel.setFont(
                new Font("Arial",
                        Font.BOLD,
                        30));

        titleLabel.setForeground(
                Color.GREEN);

        titleLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        // Action
        loadBtn.addActionListener(
                e -> addMusic());
        // Add Components
        panel.setBackground(Color.BLACK);

        panel.add(albumArt);

        panel.add(Box.createVerticalStrut(15));

        panel.add(titleLabel);

        panel.add(Box.createVerticalStrut(20));

        panel.add(Box.createVerticalStrut(15));

        panel.add(albumArt);

        panel.add(Box.createVerticalStrut(15));

        panel.add(songLabel);

        panel.add(Box.createVerticalStrut(5));

        panel.add(artistLabel);

        panel.add(Box.createVerticalStrut(15));

        panel.add(progressBar);

        panel.add(Box.createVerticalStrut(10));

        panel.add(controls);

        panel.add(Box.createVerticalStrut(15));

        panel.add(playlistLabel);

        panel.add(scrollPane);

        panel.add(Box.createVerticalStrut(10));

        panel.add(loadBtn);

        return panel;
    }

    // Button Design
    private JButton makeControlBtn(String text) {

        JButton btn = new JButton(text);

        btn.setBackground(Color.GREEN);

        btn.setFocusPainted(false);

        return btn;
    }

    // Add Music
    private void addMusic() {

        JFileChooser chooser = new JFileChooser();

        chooser.setMultiSelectionEnabled(true);

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            File[] files = chooser.getSelectedFiles();

            for (File file : files) {

                if (file.getName()
                        .toLowerCase()
                        .endsWith(".wav")) {

                    playlistFiles.add(file);

                    playlistModel.addElement(
                            file.getName());
                }
            }
        }
    }

    // Load Song
    private void loadSong(int index) {

        try {

            File file = playlistFiles.get(index);

            audioManager.loadSong(file);

            audioManager.play();

            currentSongIndex = index;

            songLabel.setText(
                    file.getName());

            artistLabel.setText("Loaded");

            playPauseBtn.setText("⏸");

            startProgressTimer();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex.getMessage());
        }
    }

    // Next
    private void playNext() {

        if (playlistFiles.isEmpty())
            return;

        int next = currentSongIndex + 1;

        if (next >= playlistFiles.size()) {

            next = 0;
        }

        loadSong(next);
    }

    // Previous
    private void playPrevious() {

        if (playlistFiles.isEmpty())
            return;

        int prev = currentSongIndex - 1;

        if (prev < 0) {

            prev = playlistFiles.size() - 1;
        }

        loadSong(prev);
    }

    // Shuffle
    private void shuffleSong() {

        if (playlistFiles.isEmpty())
            return;

        Random random = new Random();

        int randomIndex = random.nextInt(
                playlistFiles.size());

        loadSong(randomIndex);
    }

    // Progress Timer
    private void startProgressTimer() {

        if (progressTimer != null) {

            progressTimer.stop();
        }

        progressTimer = new Timer(500, e -> {

            if (audioManager.getClip() != null) {

                int value = (int) (audioManager
                        .getClip()
                        .getMicrosecondPosition()

                        * 100.0

                        / audioManager
                                .getClip()
                                .getMicrosecondLength());

                progressBar.setValue(value);

                if (!audioManager
                        .getClip()
                        .isRunning()

                        && audioManager
                                .isPlaying()) {

                    if (audioManager
                            .isLoop()) {

                        audioManager
                                .getClip()
                                .setFramePosition(0);

                        audioManager.play();

                    } else {

                        playNext();
                    }
                }
            }
        });

        progressTimer.start();
    }
}