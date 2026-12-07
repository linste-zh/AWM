package linstezh.businessLogicObjects.ActiveExperiment;

import linstezh.businessLogicObjects.Item.ExperimentItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ParticipantMemResponseTest {

    private final ExperimentItem exampleItem = createExpItemMockWithChunk("memorised");
    private final Participant examplePar = new Participant("Name");
    private final String exampleProvChunk = "response";
    private ParticipantMemResponse exampleMem;

    private ExperimentItem createExpItemMockWithChunk(String corChunk){
        ExperimentItem item = mock(ExperimentItem.class);
        when(item.getCorrectEvaluation()).thenReturn(corChunk);
        return(item);
    }

    @BeforeEach
    void createExampleMem(){
        exampleMem = new ParticipantMemResponse(exampleItem, examplePar, exampleProvChunk);
    }

    @Test
    void getAndSetItem() {
        assertEquals(exampleItem, exampleMem.getItem());

        ExperimentItem exampleItem2 = createExpItemMockWithChunk("memorised");
        exampleMem.setItem(exampleItem2);
        assertEquals(exampleItem2, exampleMem.getItem());
    }

    @Test
    void getAndSetParticipant() {
        assertEquals(examplePar, exampleMem.getParticipant());

        Participant examplePar2 = new Participant("name2");
        exampleMem.setParticipant(examplePar2);
        assertEquals(examplePar2, exampleMem.getParticipant());
    }

    @Test
    void getAndSetProvidedChunk() {
        assertEquals(exampleProvChunk, exampleMem.getProvidedChunk());

        exampleMem.setProvidedChunk("different chunk");
        assertEquals("different chunk", exampleMem.getProvidedChunk());
    }

    @Test
    void getAndSetMemorisationScore() {
        assertNull(exampleMem.getMemorisationScore());

        exampleMem.setMemorisationScore(2);
        assertEquals(2, exampleMem.getMemorisationScore());
    }
}
