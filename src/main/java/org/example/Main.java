package org.example;
import javax.swing.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public class Main {
    static void main() throws IOException {
        //Startup
        List<String> domainsToBlock;
        if(Files.exists(Path.of("block.txt"))){
            domainsToBlock = Files.readAllLines(Path.of("block.txt"));
        }else{
            domainsToBlock = Arrays.asList(
                    "youtube.com",
                    "youtube.com",
                    "www.youtube.com",
                    "youtu.be",
                    "instagram.com",
                    "x.com"
            );
        }
        AtomicReference<Boolean> block = new AtomicReference<>(false);
        long p = 0;
        AtomicLong startTime = new AtomicLong();
        //OS detect
        Boolean win = System.getProperty("os.name").toLowerCase().contains("win");
        SwingUtilities.invokeLater( () -> {
            //Create UI
            JFrame frame = new JFrame();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400,300);
            JPanel panel = new JPanel();
            JLabel enter = new JLabel("Enter your goal here");
            JTextField goal = new JTextField(20);
            panel.add(enter);
            panel.add(goal);
            JButton start = new JButton("Start Work");
            JLabel clock = new JLabel("00:00:00.0");

            Timer timer = new Timer(100, e -> {
                long time = p + (System.currentTimeMillis()- startTime.get());
                clock.setText(formatTime(time));
            });
            start.addActionListener((e) -> {
                        try {
                            Path path;
                            if (win) {
                                path = Path.of("C:\\Windows\\System32\\drivers\\etc\\hosts");
                            } else {
                                path = Path.of("/etc/hosts");
                            }
                            List<String> lines = Files.readAllLines(path);
                            List<String> needsAppAdd = new ArrayList<>();
                            if (!block.get()) {
                                //blocks domains
                                startTime.set(System.currentTimeMillis());
                                timer.start();
                                for (String domain : domainsToBlock) {
                                    if (!lines.contains("127.0.0.1 " + domain)) {
                                        needsAppAdd.add("127.0.0.1 " + domain + "   #javaApp");
                                    }
                                }
                                //Uses append command to file to ensure any parts that the user maually added is not touched.
                                Files.write(path, needsAppAdd, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                                if (win) {
                                    ProcessBuilder pb = new ProcessBuilder("ipconfig.exe", "/flushdns");
                                    pb.redirectErrorStream(true);
                                    pb.start();
                                }
                                enter.setText("Working on: ");
                                goal.setEnabled(false);
                                block.set(true);
                                start.setText("Stop Work!");
                            } else {
                                //unblocks domains
                                timer.stop();
                                for (String line : lines) {
                                    if (!line.contains("#javaApp")) {
                                        needsAppAdd.add(line);
                                    }

                                }
                                //Deletes only lines added by this needsAppAdd.
                                Files.write(path, needsAppAdd, StandardOpenOption.TRUNCATE_EXISTING);
                                String hist = "worked on " + goal.getText() + " for " + clock.getText();
                                Path histPath = Path.of("./history.txt");
                                if (!Files.exists(histPath)) {
                                    Files.createFile(histPath);
                                }
                                Files.writeString(histPath, hist, StandardOpenOption.APPEND);
                                goal.setEnabled(true);
                                block.set(false);
                                enter.setText("Enter a goal");
                                start.setText("Start Work");
                                if (win) {
                                    ProcessBuilder pb = new ProcessBuilder("ipconfig.exe", "/flushdns");
                                    pb.redirectErrorStream(true);
                                    pb.start();
                                }

                            }

                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    });
            panel.add(clock);
            panel.add(start);
            frame.add(panel);
            frame.setVisible(true);
        });

    }
    private static String formatTime(long millis) {
        long hours = millis / 3600000;
        long minutes = (millis % 3600000) / 60000;
        long seconds = (millis % 60000) / 1000;
        long tenths = (millis % 1000) / 100;
        return String.format("%02d:%02d:%02d.%d", hours, minutes, seconds, tenths);
    }
}
