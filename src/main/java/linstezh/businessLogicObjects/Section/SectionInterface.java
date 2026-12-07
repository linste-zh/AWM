package linstezh.businessLogicObjects.Section;

import linstezh.businessLogicObjects.Item.ItemInterface;

import java.util.List;

public interface SectionInterface extends Comparable<SectionInterface>{
    int getID();
    int getExperimentID();
    SectionTypes getType();
    int getPosition();
    String getName();
    List<ItemInterface> getItems();
    int maxEvalScore();
    int maxMemoryScore();
    int compareTo(SectionInterface other);
}
