package linstezh.businessLogicObjects.Section;

import linstezh.businessLogicObjects.Experiment.Experiment;
import linstezh.businessLogicObjects.Item.ItemInterface;
import linstezh.businessLogicObjects.Item.ItemTypes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Section implements SectionInterface, Comparable<SectionInterface> {
    private int id;
    private Experiment experiment;
    private SectionTypes type;
    private int position;
    private String name;
    private List<ItemInterface> items = new ArrayList<>();

    public Section(int id, Experiment experiment, SectionTypes type, int position, String name){
        this.id = id;
        this.experiment = experiment;
        this.type = type;
        this.position = position;
        this.name = name;
    }

    public int getID() {
        return id;
    }

    public void setID(int id) {
        this.id = id;
    }

    public Experiment getExperiment() {
        return experiment;
    }

    public void setExperiment(Experiment experiment) {
        this.experiment = experiment;
    }

    public int getExperimentID(){
        return experiment.getID();
    }

    public SectionTypes getType() {
        return type;
    }

    public void setType(SectionTypes type) {
        this.type = type;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<ItemInterface> getItems() {
        return items;
    }

    public List<ItemInterface> sortItems(){
        Collections.sort(items);
        return(items);
    }

    public void setItems(List<ItemInterface> items) {
        this.items = new ArrayList<>();
        this.items.addAll(items);
    }

    public void addItem(ItemInterface item){
        this.items.add(item);
    }

    public int maxEvalScore() {
        return (int) items.stream().filter(item -> item.getType() == ItemTypes.EXPERIMENT).count();
    }

    public int maxMemoryScore() {
        return (int) items.stream().filter(item -> item.getType() == ItemTypes.EXPERIMENT).count() * 2;
    }

    @Override
    public String toString() {
        StringBuilder string = new StringBuilder();

        string.append(this.position + ". " + this.name + "(" + this.id + ")\n");
        for(ItemInterface item : this.items) {
            string.append("\t" + item + "\n");
        }


        return string.toString();
    }

    @Override
    public int compareTo(SectionInterface other) {
        return Integer.compare(this.getPosition(), other.getPosition());
    }
}
