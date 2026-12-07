package linstezh.output.resultCSV;

import linstezh.businessLogicObjects.ActiveExperiment.ParticipantEvalResponse;
import linstezh.businessLogicObjects.ActiveExperiment.ParticipantMemResponse;
import linstezh.businessLogicObjects.Item.ExperimentItem;
import linstezh.businessLogicObjects.Item.ItemInterface;

public class CsvItemRowGenerator {


    public static String[] generateRow(String experimentName, String participantName, String sectionName, ItemInterface item){
        return new String[]{
                experimentName,
                participantName,
                sectionName,
                Integer.toString(item.getPosition()),
                item.getDisplayDate() != null ? item.getDisplayDate().toString() : null,
                item.getType().toString(),
                item.getDisplayText(),
                item.getAffectiveValue(),
                null,
                null,
                null,
                null,
                null,
                null
        };
    }

    public static String[] generateRow(String experimentName, String participantName, String sectionName, ExperimentItem item, ParticipantEvalResponse evalRes, ParticipantMemResponse memRes){
        return new String[]{
                experimentName,
                participantName,
                sectionName,
                Integer.toString(item.getPosition()),
                item.getDisplayDate() != null ? item.getDisplayDate().toString() : null,
                item.getType().toString(),
                item.getDisplayText(),
                item.getAffectiveValue(),
                item.getCorrectEvaluation(),
                evalRes.getProvidedEvaluation(),
                Integer.toString(evalRes.getEvalScore()),
                item.getMemoryChunk(),
                memRes.getProvidedChunk(),
                Integer.toString(memRes.getMemorisationScore())
        };
    }

    public static String[] generateHeaders(){
        return new String[]{
                "experimentName",
                "participantName",
                "sectionName",
                "position",
                "displayTimestamp",
                "type",
                "displayText",
                "affectiveValue",
                "eval_req",
                "eval_given",
                "eval_score",
                "mem_req",
                "mem_given",
                "mem_score"
        };
    }
}
