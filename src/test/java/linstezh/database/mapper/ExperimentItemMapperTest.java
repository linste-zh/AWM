package linstezh.database.mapper;

import linstezh.businessLogicObjects.Item.ExperimentItem;
import linstezh.businessLogicObjects.Item.Item;
import linstezh.businessLogicObjects.Item.ItemTypes;
import linstezh.businessLogicObjects.Section.Section;
import linstezh.database.dbo.ExperimentItemDBO;
import linstezh.database.dbo.ItemDBO;
import linstezh.database.dbo.SectionDBO;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.PropertyDefaults;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;

@PropertyDefaults(tries = 500)
public class ExperimentItemMapperTest {
    @Property
    void toDBO(@ForAll Integer id, @ForAll String chunk, @ForAll String eval){
        ExperimentItem expItem = new ExperimentItem(id, mock(Item.class), chunk, eval);
        ItemDBO exBaseItemDBO = mock(ItemDBO.class);
        ExperimentItemDBO expItemDBO = ExperimentItemMapper.toDBO(expItem, exBaseItemDBO);

        assertEquals(id, expItemDBO.getID());
        assertEquals(exBaseItemDBO, expItemDBO.getBaseItemID());
        assertEquals(chunk, expItemDBO.getMemoryChunk());
        assertEquals(eval, expItemDBO.getCorrectEvaluation());
    }

    @Property
    void fromDBO(@ForAll Integer id, @ForAll Integer baseId, @ForAll String chunk, @ForAll String eval){
        Item baseItem = new Item(baseId, mock(Section.class), ItemTypes.EXPERIMENT, 1, "text", "value");
        ExperimentItemDBO expItemDBO = new ExperimentItemDBO(id, mock(ItemDBO.class), chunk, eval);

        ExperimentItem expItem = ExperimentItemMapper.fromDBO(expItemDBO, baseItem);

        assertEquals(id, expItem.getID());
        assertEquals(baseItem.getSection(), expItem.getSection());
        assertEquals(baseItem.getType(), expItem.getType());
        assertEquals(baseItem.getPosition(), expItem.getPosition());
        assertEquals(baseItem.getDisplayText(), expItem.getDisplayText());
        assertEquals(baseItem.getAffectiveValue(), expItem.getAffectiveValue());
        assertNull(expItem.getDisplayDate());
        assertEquals(chunk, expItem.getMemoryChunk());
        assertEquals(eval, expItem.getCorrectEvaluation());
    }
}
