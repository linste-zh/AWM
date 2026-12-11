package linstezh.database.dbo;

import linstezh.businessLogicObjects.Item.ExperimentItem;
import linstezh.businessLogicObjects.Item.Item;
import linstezh.businessLogicObjects.Item.ItemTypes;
import linstezh.businessLogicObjects.Section.Section;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.PropertyDefaults;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;

@PropertyDefaults(tries = 20)
public class ExperimentItemDBOTest {
    private final ItemDBO exBaseItemDBO = new ItemDBO(1, mock(SectionDBO.class), ItemTypes.EXPERIMENT, 1, "txt", "val");
    private ExperimentItemDBO exExpItemDBO;

    @BeforeEach
    void createExExpItemDBO(){
        exExpItemDBO = new ExperimentItemDBO();
    }

    @Property
    void createInitialisedItemDBO(@ForAll Integer id, @ForAll String chunk, @ForAll String eval){
        ExperimentItemDBO expItemDBO = new ExperimentItemDBO(id, exBaseItemDBO, chunk, eval);
        assertEquals(id, expItemDBO.getID());
        assertEquals(exBaseItemDBO, expItemDBO.getBaseItemID());
        assertEquals(chunk, expItemDBO.getMemoryChunk());
        assertEquals(eval, expItemDBO.getCorrectEvaluation());
    }

    @Property
    void getAndSetId(@ForAll Integer id) {
        createExExpItemDBO();
        exExpItemDBO.setID(id);
        assertEquals(id, exExpItemDBO.getID());
    }

    @Property
    void getAndSetBaseItemId(@ForAll Integer id) {
        ItemDBO newBaseItemDBO = new ItemDBO(id, mock(SectionDBO.class), ItemTypes.EXPERIMENT, 1, "txt", "val");
        createExExpItemDBO();
        exExpItemDBO.setBaseItemID(newBaseItemDBO);
        assertEquals(newBaseItemDBO, exExpItemDBO.getBaseItemID());
    }

    @Property
    void getAndSetMemoryChunk(@ForAll String val) {
        createExExpItemDBO();
        exExpItemDBO.setMemoryChunk(val);
        assertEquals(val, exExpItemDBO.getMemoryChunk());
    }

    @Property
    void getAndSetCorrectEvaluation(@ForAll String val) {
        createExExpItemDBO();
        exExpItemDBO.setCorrectEvaluation(val);
        assertEquals(val, exExpItemDBO.getCorrectEvaluation());
    }
}
