package gui;

import memory.BestFitMemoryAllocation;
import memory.BestFitMemoryAllocation.MemoryBlock;
import process.Process;
import scheduler.MLFQScheduler;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CPUSchedulerGUI extends JFrame {

    private JPanel processPanel;
    private JPanel memoryPanel;
    private BestFitMemoryAllocation memoryManager;
    private Map<Integer, JProgressBar> progressBars = new HashMap<>();
    private Map<Integer, JLabel> labels = new HashMap<>();
    private MLFQScheduler scheduler;

    public CPUSchedulerGUI(List<Process> processes, BestFitMemoryAllocation memoryManager, MLFQScheduler scheduler){
        this.memoryManager = memoryManager;
        this.scheduler = scheduler;

        setTitle("CPU Scheduler with Memory (MLFQ)");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        processPanel = new JPanel();
        processPanel.setLayout(new GridLayout(processes.size(), 1, 10, 5));

        for(Process p : processes){
            JPanel panel = new JPanel(new BorderLayout());
            JLabel label = new JLabel("PID " + p.getPid() + " (State: " + p.getState() + ")");
            JProgressBar progressBar = new JProgressBar(0, p.getBurstTime());
            progressBar.setValue(0);
            progressBar.setStringPainted(true);

            labels.put(p.getPid(), label);
            progressBars.put(p.getPid(), progressBar);

            panel.add(label, BorderLayout.WEST);
            panel.add(progressBar, BorderLayout.CENTER);
            processPanel.add(panel);
        }

        add(new JScrollPane(processPanel), BorderLayout.CENTER);

        memoryPanel = new JPanel(new GridLayout(2, memoryManager.getMemoryBlocks().size()/2, 10, 10));
        memoryPanel.setBorder(BorderFactory.createTitledBorder("Memory Blocks"));
        updateMemoryPanel();
        add(memoryPanel, BorderLayout.SOUTH);

        setVisible(true);

        if(this.scheduler != null){
            runScheduler();
        }
    }

    // Update process state label
    public void updateProcessState(Process p, String state) {
        SwingUtilities.invokeLater(() -> {
            JLabel label = labels.get(p.getPid());
            if (label != null) {
                label.setText("PID " + p.getPid() + " (State: " + state + ")");
            }
        });
    }

    // Update progress bar gradually in real-time
    public void updateProgress(Process p, int executed) {
        SwingUtilities.invokeLater(() -> {
            JProgressBar bar = progressBars.get(p.getPid());
            if (bar != null) {
                bar.setValue(executed);
            }
        });
    }

    public void updateMemoryPanel() {
        SwingUtilities.invokeLater(() -> {
            memoryPanel.removeAll();
            for (MemoryBlock block : memoryManager.getMemoryBlocks()) {
                JPanel blockPanel = new JPanel();
                blockPanel.setPreferredSize(new Dimension(60, 40));
                JLabel label;
                if (block.isAllocated() && block.getProcess() != null) {
                    blockPanel.setBackground(Color.GREEN);
                    label = new JLabel("P" + block.getProcess().getPid());
                } else {
                    blockPanel.setBackground(Color.RED);
                    label = new JLabel("FREE");
                }
                blockPanel.add(label);
                memoryPanel.add(blockPanel);
            }
            memoryPanel.revalidate();
            memoryPanel.repaint();
        });
    }

    public void setScheduler(MLFQScheduler scheduler) {
        this.scheduler = scheduler;
        runScheduler();
    }

    private void runScheduler() {
        new Thread(() -> {
            if(this.scheduler != null){
                // Call the new scheduler method that passes GUI
                this.scheduler.scheduleWithGUI(this);
            }
        }).start();
    }

    // Gradual progress helper
    public void runProcessProgress(Process p, int duration) {
        int remaining = p.getRemainingTime();
        int step = 1;

        for(int i = 0; i < duration; i += step) {
            if(i + step > duration) step = duration - i;

            int executed = p.getBurstTime() - (remaining - (i + step));
            updateProgress(p, executed);

            try { Thread.sleep(500); } 
            catch(InterruptedException e) { e.printStackTrace(); }
        }
    }
}
