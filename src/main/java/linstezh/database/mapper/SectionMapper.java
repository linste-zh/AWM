package linstezh.database.mapper;

import linstezh.businessLogicObjects.Experiment.Experiment;
import linstezh.businessLogicObjects.Section.Section;
import linstezh.database.dbo.ExperimentDBO;
import linstezh.database.dbo.SectionDBO;
import linstezh.exceptions.MapperForeignKeyMismatch;

import java.util.Objects;

/*
    Note: Items need to be transformed and added to DB/extracted from DB separately
 */
public class SectionMapper {
    public static SectionDBO toDBO(Section section, ExperimentDBO experiment){
        if(!Objects.equals(section.getExperimentID(), experiment.getID())){
            throw new MapperForeignKeyMismatch("ID of sections's experiment (" + section.getExperimentID() + ") != ID of experimentDBO (" + experiment.getID() + ")");
        }
        SectionDBO dbo = new SectionDBO();

        dbo.setID(section.getID());
        dbo.setExperiment(experiment);
        dbo.setPosition(section.getPosition());
        dbo.setType(section.getType());
        dbo.setName(section.getName());

        return dbo;
    }

    public static Section fromDBO(SectionDBO sectionDBO, Experiment experiment) {
        if(!Objects.equals(sectionDBO.getExperimentID(), experiment.getID())){
            throw new MapperForeignKeyMismatch("ID of sectionDBO's experiment (" + sectionDBO.getExperimentID() + ") != ID of experiment (" + experiment.getID() + ")");
        }
        return new Section(
            sectionDBO.getID(),
            experiment,
            sectionDBO.getType(),
            sectionDBO.getPosition(),
            sectionDBO.getName()
        );
    }
}
