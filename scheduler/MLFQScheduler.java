package scheduler;

import java.util.*;
import process.Process;
import memory.BestFitMemoryAllocation;
import gui.CPUSchedulerGUI;

public class MLFQScheduler {

    private Queue<Process> q1 = new LinkedList<>();
    private Queue<Process> q2 = new LinkedList<>();
    private Queue<Process> q3 = new LinkedList<>();
    private BestFitMemoryAllocation memory;
    private CPUSchedulerGUI gui;
    private int currentTime = 0;

    public MLFQScheduler(List<Process> processes, BestFitMemoryAllocation memory, CPUSchedulerGUI gui) {
        this.memory = memory;
        this.gui = gui;
        for (Process p : processes) {
            addProcess(p);
        }
    }

    public void addProcess(Process p) {
        if(memory.allocateMemory(p)){
            q1.add(p);
            p.setState("READY");
        } else {
            System.out.println("Process " + p.getPid() + " cannot be allocated memory.");
            p.setState("WAITING_FOR_MEMORY");
        }
        if (gui != null) gui.updateMemoryPanel();
        if (gui != null) gui.updateProcessState(p, p.getState());
    }

    public void scheduleWithGUI() {
        while (!q1.isEmpty() || !q2.isEmpty() || !q3.isEmpty()) {
            if (!q1.isEmpty()) {
                roundRobinGUI(q1, q2, 2);
            } else if (!q2.isEmpty()) {
                roundRobinGUI(q2, q3, 6);
            } else {
                fcfsGUI(q3);
            }
        }
    }

    public void scheduleWithGUI(CPUSchedulerGUI gui) {
        this.gui = gui;
        scheduleWithGUI();
    }

    // Round Robin with real-time progress
    private void roundRobinGUI(Queue<Process> q, Queue<Process> nextQ, int timeQuantum) {
        Process p = q.poll();
        if (p != null) {
            int time = Math.min(timeQuantum, p.getRemainingTime());

            if (gui != null) gui.updateProcessState(p, "RUNNING");
            if (gui != null) gui.updateMemoryPanel();

            // Run process gradually and update progress bar in real time
            for (int i = 0; i < time; i++) {
                p.setRemainingTime(p.getRemainingTime() - 1);
                currentTime++;
                if (gui != null) gui.updateProgress(p, p.getBurstTime() - p.getRemainingTime());

                try { Thread.sleep(1000); } // 1 second per unit
                catch (InterruptedException e) { e.printStackTrace(); }
            }

            if (p.getRemainingTime() > 0) {
                nextQ.add(p);
                if (gui != null) gui.updateProcessState(p, "READY");
            } else {
                p.setCompletionTime(currentTime);
                p.setTurnaroundTime(currentTime - p.getArrivalTime());
                p.setWaitingTime(p.getTurnaroundTime() - p.getBurstTime());
                p.setState("TERMINATED");
                memory.deallocateMemory(p);

                if (gui != null) gui.updateProcessState(p, "TERMINATED");
                if (gui != null) gui.updateMemoryPanel();
            }
        }
    }

    // FCFS with real-time progress
    private void fcfsGUI(Queue<Process> q) {
        Process p = q.poll();
        if (p != null) {
            if (gui != null) gui.updateProcessState(p, "RUNNING");
            if (gui != null) gui.updateMemoryPanel();

            int remaining = p.getRemainingTime();
            for (int i = 0; i < remaining; i++) {
                p.setRemainingTime(p.getRemainingTime() - 1);
                currentTime++;
                if (gui != null) gui.updateProgress(p, p.getBurstTime() - p.getRemainingTime());

                try { Thread.sleep(1000); } // 1 second per unit
                catch (InterruptedException e) { e.printStackTrace(); }
            }

            p.setCompletionTime(currentTime);
            p.setTurnaroundTime(currentTime - p.getArrivalTime());
            p.setWaitingTime(p.getTurnaroundTime() - p.getBurstTime());
            p.setState("TERMINATED");
            memory.deallocateMemory(p);

            if (gui != null) gui.updateProcessState(p, "TERMINATED");
            if (gui != null) gui.updateMemoryPanel();
        }
    }

    public void displayResults(List<Process> processes) {
        System.out.println("=== MLFQ Results ===");
        int totalWT = 0, totalTAT = 0;

        for (Process p : processes) {
            System.out.println("PID " + p.getPid() + " | Arrival=" + p.getArrivalTime() + " | Burst=" + p.getBurstTime() + " | Completion=" + p.getCompletionTime() + " | Waiting=" + p.getWaitingTime() + " | Turnaround=" + p.getTurnaroundTime() + " | State=" + p.getState());
            totalWT += p.getWaitingTime();
            totalTAT += p.getTurnaroundTime();
        }

        System.out.println("Average Waiting Time: " + (double) totalWT / processes.size());
        System.out.println("Average Turnaround Time: " + (double) totalTAT / processes.size());
    }
}
