package linstezh.database.mapper;

import linstezh.businessLogicObjects.Experiment.Experiment;
import linstezh.database.dbo.ExperimentDBO;

/*
    Note: Sections need to be transformed and added to DB/extracted from DB separately
 */
public class ExperimentMapper {
    public static ExperimentDBO toDBO(Experiment experiment){
        ExperimentDBO dbo = new ExperimentDBO();
        dbo.setID(experiment.getID());
        dbo.setName(experiment.getName());
        dbo.setTimerValue(experiment.getTimerValue());
        return dbo;
    }

    public static Experiment fromDBO(ExperimentDBO experimentDBO) {
        return new Experiment(
            experimentDBO.getID(),
            experimentDBO.getName(),
            experimentDBO.getTimerValue()
        );
    }
}
