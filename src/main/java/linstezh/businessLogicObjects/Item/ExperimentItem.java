package linstezh.businessLogicObjects.Item;

public class ExperimentItem extends Item {
    private int id;
    private int baseItemID;
    private String memoryChunk;
    private String correctEvaluation;

    public ExperimentItem(int id, Item baseItem, String memoryChunk, String correctEvaluation) {
        super(baseItem.getID(), baseItem.getSection(), baseItem.getType(), baseItem.getPosition(), baseItem.getDisplayText(), baseItem.getAffectiveValue());
        this.id = id;
        this.baseItemID = baseItem.getID();
        this.memoryChunk = memoryChunk;
        this.correctEvaluation = correctEvaluation;
    }

    @Override
    public Integer getID() {
        return id;
    }

    @Override
    public void setID(int id) {
        this.id = id;
    }

    public int getBaseItemID() {
        return baseItemID;
    }

    public void setBaseItemID(int baseItemID) {
        this.baseItemID = baseItemID;
    }

    public String getMemoryChunk() {
        return memoryChunk;
    }

    public void setMemoryChunk(String memoryChunk) {
        this.memoryChunk = memoryChunk;
    }

    public String getCorrectEvaluation() {
        return correctEvaluation;
    }

    public void setCorrectEvaluation(String correctEvaluation) {
        this.correctEvaluation = correctEvaluation;
    }

    @Override
    public String toString() {
        return String.format("%d (%s): %s (%s) -> %s // %s", this.getPosition(), this.getType(), this.getDisplayText(), this.getAffectiveValue(), this.correctEvaluation, this.memoryChunk);
    }
}
