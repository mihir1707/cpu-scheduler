package scheduler;

import java.util.*;
import process.Process;
import memory.BestFitMemoryAllocation;

public class RoundRobinScheduler{

    private List<Process> processes;
    private int quantum;
    private BestFitMemoryAllocation memory;

    public RoundRobinScheduler(List<Process> processes, int quantum, BestFitMemoryAllocation memory){
        this.processes = processes;
        this.quantum = quantum;
        this.memory = memory;
    }

    public void schedule(){
        processes.sort(Comparator.comparingInt(Process::getArrivalTime));

        Queue<Process> queue = new LinkedList<>();
        int time = 0, i = 0;

        for(Process p : processes){
            p.setRemainingTime(p.getBurstTime());
            p.setState("NEW");
        }

        while(!queue.isEmpty() || i < processes.size()){

            while(i < processes.size() && processes.get(i).getArrivalTime() <= time){
                if(memory.allocateMemory(processes.get(i))){
                    queue.add(processes.get(i));
                    processes.get(i).setState("READY");
                }
                else{
                    // System.out.println("Process " + processes.get(i).getPid() + " cannot be allocated memory.");
                }
                i++;
            }

            if(queue.isEmpty()){
                time++;
                continue;
            }

            Process p = queue.poll();
            p.setState("RUNNING");

            int Time = Math.min(p.getRemainingTime(), quantum);
            time += Time;
            p.setRemainingTime(p.getRemainingTime() - Time);

            if(p.getRemainingTime() > 0){
                p.setState("READY");
                while (i < processes.size() && processes.get(i).getArrivalTime() <= time) {
                    if(memory.allocateMemory(processes.get(i))){
                        queue.add(processes.get(i));
                        processes.get(i).setState("READY");
                    }
                    else{
                        // System.out.println("Process " + processes.get(i).getPid() + " cannot be allocated memory.");
                    }
                    i++;
                }
                queue.add(p);
            }
            else{
                p.setCompletionTime(time);
                p.setTurnaroundTime(time - p.getArrivalTime());
                p.setWaitingTime(p.getTurnaroundTime() - p.getBurstTime());
                p.setState("FINISHED");
                memory.deallocateMemory(p);
            }
        }
    }

    public void displayResults() {
        System.out.println("=== Round Robin Results (Quantum = " + quantum + ") ===");
        int totalWT = 0, totalTAT = 0;

        for(Process p : processes){
            System.out.println("PID " + p.getPid() + " | Arrival=" + p.getArrivalTime() + " | Burst=" + p.getBurstTime() + " | Completion=" + p.getCompletionTime() + " | Waiting=" + p.getWaitingTime() + " | Turnaround=" + p.getTurnaroundTime() + " | State=" + p.getState());
            totalWT += p.getWaitingTime();
            totalTAT += p.getTurnaroundTime();
        }

        System.out.println("Average Waiting Time: " + (double) totalWT / processes.size());
        System.out.println("Average Turnaround Time: " + (double) totalTAT / processes.size());
    }
}
