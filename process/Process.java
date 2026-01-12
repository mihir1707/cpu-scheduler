package process;

import java.util.*;

public class Process{

    private static Set<Integer> P_ID = new HashSet<>();

    private int pid;
    private int burstTime;
    private int arrivalTime;
    private int remainingTime;
    private int waitingTime;
    private int turnaroundTime;
    private int completionTime;
    private String state;
    private int memoryRequired;
    private int allocatedBlock = -1;

    public Process(int burstTime, int arrivalTime, int memoryRequired){
        this.memoryRequired=memoryRequired;
        this.pid=ProcessId();
        this.burstTime = burstTime;
        this.arrivalTime = arrivalTime;
        this.remainingTime = burstTime;
        this.state = "NEW";
    }

    private int ProcessId(){
        int id=(int)(Math.random()*100000)+1;
        while(P_ID.contains(id)){
            id=(int)(Math.random()*100000)+1;
        }
        P_ID.add(id);
        return id;
    }

    public int getPid(){
        return pid;
    }
    
    public int getBurstTime(){ 
        return burstTime; 
    }
    
    public int getArrivalTime(){ 
        return arrivalTime; 
    }
    
    public int getRemainingTime(){ 
        return remainingTime; 
    }
    
    public int getWaitingTime(){ 
        return waitingTime; 
    }
    
    public int getTurnaroundTime(){ 
        return turnaroundTime; 
    }
    
    public int getCompletionTime(){ 
        return completionTime;
    }
    
    public String getState(){ 
        return state; 
    }

    public int getMemory(){ 
        return memoryRequired;
    }

    public int getAllocatedBlock(){ 
        return allocatedBlock;
    }



    public void setRemainingTime(int remainingTime){ 
        this.remainingTime = remainingTime; 
    }

    public void setWaitingTime(int waitingTime){ 
        this.waitingTime = waitingTime;
    }

    public void setTurnaroundTime(int turnaroundTime){ 
        this.turnaroundTime = turnaroundTime;
    }

    public void setCompletionTime(int completionTime){ 
        this.completionTime = completionTime; 
    }

    public void setState(String state){ 
        this.state = state; 
    }

    public void setAllocatedBlock(int blockId){ 
        this.allocatedBlock = blockId;
    }

    @Override
    public String toString(){
        return "PID " + pid + " | Arrival=" + arrivalTime + " | Burst=" + burstTime + " | Remaining=" + remainingTime + " | Waiting=" + waitingTime + " | Turnaround=" + turnaroundTime + " | Completion=" + completionTime + " | State=" + state;
    }
}
