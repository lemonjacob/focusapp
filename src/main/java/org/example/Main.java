package org.example;
import javax.swing.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public class Main {
    static void main() {
        //Startup
        List<String> domainsToBlock = Arrays.asList(
                "youtube.com",
                "://youtube.com",
                "://youtube.com",
                "youtu.be",
                "instagram.com/",
                "x.com"
        );
        AtomicReference<Boolean> block = new AtomicReference<>(false);
        long p = 0;
        AtomicLong st = new AtomicLong();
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
                long time = p + (System.currentTimeMillis()- st.get());
                clock.setText(formatTime(time));
            });
            start.addActionListener((e) -> {
                try {
                    Path path;
                    if (win){
                        path = Path.of("C:\\Windows\\System32\\drivers\\etc\\hosts");
                    }else{
                        path = Path.of("/etc/hosts");
                    }
                    List<String> lines = Files.readAllLines(path);
                    List<String> app = new ArrayList<>();
                    if(!block.get()){
                        //blocks domains
                        st.set(System.currentTimeMillis());
                        timer.start();
                        for(String domain : domainsToBlock){
                            if(!lines.contains("127.0.0.1 " + domain)){
                                app.add("127.0.0.1 "  + domain);
                            }
                        }
                        //Uses append command to file to ensure any parts that the user maually added is not touched.
                        Files.write(path,app, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                        enter.setText("Working on: ");
                        goal.setEnabled(false);
                        block.set(true);
                    }else{
                        //unblocks domains
                        timer.stop();
                        for(String line : lines){
                            Boolean t = false;
                            for(String domain : domainsToBlock){
                                if(line.contains(domain)){
                                    t=true;
                                    break;
                                }

                            }
                            if(!t){
                                app.add(line);
                            }

                        }
                        //Deletes only lines added by this app.
                        Files.write(path,app,StandardOpenOption.TRUNCATE_EXISTING);
                        goal.setEnabled(true);
                        block.set(false);
                        enter.setText("Enter a goal");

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
