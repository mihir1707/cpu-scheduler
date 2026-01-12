import gui.CPUSchedulerGUI;
import java.util.*;
import memory.BestFitMemoryAllocation;
import process.Process;
import scheduler.MLFQScheduler;

public class Main {
    public static void main(String[] args) {
        BestFitMemoryAllocation memoryManager = new BestFitMemoryAllocation();

        List<Process> processes = new ArrayList<>();
        processes.add(new Process(8, 0, 300));
        processes.add(new Process(10, 1, 500));
        processes.add(new Process(15, 2, 100));
        processes.add(new Process(2, 2, 2000));
        processes.add(new Process(5, 2, 600));

        CPUSchedulerGUI gui = new CPUSchedulerGUI(processes, memoryManager, null);

        MLFQScheduler scheduler = new MLFQScheduler(processes, memoryManager, gui);

        gui.setScheduler(scheduler);

    }
}