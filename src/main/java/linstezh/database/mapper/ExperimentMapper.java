package linstezh.database.mapper;

import linstezh.database.dbo.ExperimentDBO;
import linstezh.businessLogicObjects.Experiment.Experiment;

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
        Experiment exp = new Experiment();

        exp.setID(experimentDBO.getID());
        exp.setName(experimentDBO.getName());
        exp.setTimerValue(experimentDBO.getTimerValue());

        return exp;
    }
}
