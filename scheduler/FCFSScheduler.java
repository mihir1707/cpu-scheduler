package scheduler;

import memory.BestFitMemoryAllocation;
import process.Process;
import java.util.*;

public class FCFSScheduler{

    private List<Process> processes;
    private BestFitMemoryAllocation memory;

    public FCFSScheduler(List<Process> processes, BestFitMemoryAllocation memory){
        this.processes = processes;
        this.memory=memory;
    }

    public void schedule() {
        processes.sort(Comparator.comparingInt(Process::getArrivalTime));

        int currentTime = 0;

        for(Process p : processes){
            if(!memory.allocateMemory(p)){
                System.out.println("Process " + p.getPid() + " cannot be allocated memory.");
                continue;
            }

            if(currentTime < p.getArrivalTime()){
                currentTime = p.getArrivalTime();
            }

            int waitingTime = currentTime - p.getArrivalTime();
            int turnaroundTime = waitingTime + p.getBurstTime();

            p.setWaitingTime(waitingTime);
            p.setTurnaroundTime(turnaroundTime);
            p.setCompletionTime(currentTime + p.getBurstTime());
            p.setState("FINISHED");
            currentTime += p.getBurstTime();
            memory.deallocateMemory(p);
        }
    }

    public void displayResults() {
        System.out.println("=== FCFS Results ===");
        int totalWT = 0, totalTAT = 0;

        for(Process p : processes){
            System.out.println("PID " + p.getPid() + " | Arrival: " + p.getArrivalTime() + " | Burst: " + p.getBurstTime() + " | Waiting: " + p.getWaitingTime() + " | Turnaround: " + p.getTurnaroundTime() + " | Completion: " + p.getCompletionTime());
            totalWT += p.getWaitingTime();
            totalTAT += p.getTurnaroundTime();
        }

        System.out.println("Average Waiting Time: " + (double) totalWT / processes.size());
        System.out.println("Average Turnaround Time: " + (double) totalTAT / processes.size());
    }
}
