package memory;

import process.Process;
import java.util.*;

public class BestFitMemoryAllocation {
    private final List<MemoryBlock> memoryBlocks;
    private static final int BLOCK_COUNT = 10;
    private static final int MinSize = 50;
    private static final int MaxSize = 1000;

    public BestFitMemoryAllocation() {
        memoryBlocks = new ArrayList<>();
        Random rand = new Random();
        for (int i = 0; i < BLOCK_COUNT; i++) {
            int size = rand.nextInt(MaxSize - MinSize + 1) + MinSize;
            memoryBlocks.add(new MemoryBlock(i, size));
        }
    }

    public boolean allocateMemory(Process p) {
        MemoryBlock bestBlock = null;
        for (MemoryBlock block : memoryBlocks) {
            if (!block.isAllocated() && block.getSize() >= p.getMemory()) {
                if (bestBlock == null || block.getSize() < bestBlock.getSize()) {
                    bestBlock = block;
                }
            }
        }
        if (bestBlock != null) {
            bestBlock.allocate(p);
            p.setAllocatedBlock(bestBlock.getId());
            return true;
        }
        return false;
    }

    public void deallocateMemory(Process p) {
        for (MemoryBlock block : memoryBlocks) {
            if (block.isAllocated() && block.getProcess() != null 
                && block.getProcess().getPid() == p.getPid()) {
                block.deallocate();
                p.setAllocatedBlock(-1);
                break;
            }
        }
    }

    public List<MemoryBlock> getMemoryBlocks() {
        return memoryBlocks;
    }

    public static class MemoryBlock {
        private final int id;
        private final int size;
        private boolean allocated;
        private Process process;

        public MemoryBlock(int id, int size) {
            this.id = id;
            this.size = size;
            this.allocated = false;
        }

        public int getId() {
            return id;
        }

        public int getSize() {
            return size;
        }

        public boolean isAllocated() {
            return allocated;
        }

        public Process getProcess() {
            return process;
        }

        public void allocate(Process p) {
            this.allocated = true;
            this.process = p;
        }

        public void deallocate() {
            this.allocated = false;
            this.process = null;
        }
    }
}
