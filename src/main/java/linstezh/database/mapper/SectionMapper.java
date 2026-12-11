package linstezh.database.mapper;

import linstezh.businessLogicObjects.Experiment.Experiment;
import linstezh.businessLogicObjects.Section.Section;
import linstezh.database.dbo.ExperimentDBO;
import linstezh.database.dbo.SectionDBO;

/*
    Note: Items need to be transformed and added to DB/extracted from DB separately
 */
public class SectionMapper {
    public static SectionDBO toDBO(Section section, ExperimentDBO experiment){
        SectionDBO dbo = new SectionDBO();

        dbo.setID(section.getID());
        dbo.setExperimentID(experiment);
        dbo.setPosition(section.getPosition());
        dbo.setType(section.getType());
        dbo.setName(section.getName());

        return dbo;
    }

    public static Section fromDBO(SectionDBO sectionDBO, Experiment experiment) {
        return new Section(
            sectionDBO.getID(),
            experiment,
            sectionDBO.getType(),
            sectionDBO.getPosition(),
            sectionDBO.getName()
        );
    }
}
