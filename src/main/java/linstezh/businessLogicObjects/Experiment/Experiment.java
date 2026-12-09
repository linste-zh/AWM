package linstezh.businessLogicObjects.Experiment;

import linstezh.businessLogicObjects.Section.SectionInterface;
import linstezh.businessLogicObjects.Section.SectionTypes;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Experiment {
    private int id;
    private String name;
    private List<SectionInterface> sections = new ArrayList<>();
    private int timerValue;
    private String expDirPath;

    public Experiment(int id, String name, int timerValue){
        this.id = id;
        this.name = name;
        this.timerValue = timerValue;
    }

    public int getID() {
        return id;
    }

    public void setID(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<SectionInterface> getSections() {
        return sections;
    }

    public void setSections(List<SectionInterface> sections) {
        this.sections = new ArrayList<>();
        this.sections.addAll(sections);
    }

    public void addSection(SectionInterface section){
        this.sections.add(section);
    }

    public int getTimerValue() {
        return timerValue;
    }

    public void setTimerValue(int timerValue) {
        this.timerValue = timerValue;
    }

    public List<SectionInterface> sortSections(){
        Collections.sort(sections);

        return(sections);
    }

    public List<SectionInterface> getExperimentSections(){
        return sections.stream()
                .filter(section -> section.getType() == SectionTypes.EXPERIMENT)
                .collect(Collectors.toList());
    }

    public void setExpDirPath(String dirPath){
        this.expDirPath = dirPath;
    }

    public String getExpDirPath(){
        if (expDirPath == null){
            expDirPath = createExpDir();
        }

        return expDirPath;
    }

    //TODO: is this actually helpful? maybe let users set when creating expr and just use path from there, esp. if images saved in DB going forward
    private String createExpDir(){
        String basePath = System.getProperty("user.home") + File.separator + "Documents" + File.separator + "CARE_Experiments"; //todo: not generalisable, find proper approach!

        String dir = basePath + File.separator + name;
        Path dirPath = Path.of(dir);

        try{
            Files.createDirectories(dirPath);
        }catch(FileAlreadyExistsException e){
            return dir;
        }catch (IOException e) {
            throw new RuntimeException(e);
        }

        return dir;
    }

    @Override
    public String toString(){
        StringBuilder string = new StringBuilder();
        string.append(this.name).append("(").append(this.id).append(")\n")
                .append("*".repeat(10)).append("\n");
        for(SectionInterface section : this.sections){
            string.append(section).append("\n")
                    .append("-".repeat(10)).append("\n");
        }

        return string.toString();
    }
}
