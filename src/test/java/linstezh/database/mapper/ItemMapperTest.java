package linstezh.database.mapper;

import linstezh.businessLogicObjects.Item.ExperimentItem;
import linstezh.businessLogicObjects.Item.Item;
import linstezh.businessLogicObjects.Item.ItemTypes;
import linstezh.businessLogicObjects.Section.Section;
import linstezh.database.dbo.ExperimentItemDBO;
import linstezh.database.dbo.ItemDBO;
import linstezh.database.dbo.SectionDBO;
import linstezh.exceptions.MapperForeignKeyMismatch;
import net.jqwik.api.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@PropertyDefaults(tries = 500)
public class ItemMapperTest {
    Section mockSection = mock(Section.class);
    SectionDBO mockSectionDBO = mock(SectionDBO.class);

    @Property
    void toDBO(@ForAll Integer id, @ForAll("randomItemType") ItemTypes type, @ForAll Integer pos, @ForAll String txt, @ForAll String val){
        when(mockSection.getID()).thenReturn(1);
        when(mockSectionDBO.getID()).thenReturn(1);

        Item item = new Item(id, mockSection, type, pos, txt, val);
        ItemDBO itemDBO = ItemMapper.toDBO(item, mockSectionDBO);

        assertEquals(id, itemDBO.getID());
        assertEquals(mockSectionDBO, itemDBO.getSection());
        assertEquals(type, itemDBO.getType());
        assertEquals(pos, itemDBO.getPosition());
        assertEquals(txt, itemDBO.getDisplayText());
        assertEquals(val, itemDBO.getAffectiveValue());
    }

    @Property
    void fromDBO(@ForAll Integer id, @ForAll("randomItemType") ItemTypes type, @ForAll Integer pos, @ForAll String txt, @ForAll String val){
        when(mockSection.getID()).thenReturn(1);
        when(mockSectionDBO.getID()).thenReturn(1);

        ItemDBO itemDBO = new ItemDBO(id, mock(SectionDBO.class), type, pos, txt, val);
        Item item = ItemMapper.fromDBO(itemDBO, mockSection);

        assertEquals(id, item.getID());
        assertEquals(mockSection, item.getSection());
        assertEquals(type, item.getType());
        assertEquals(pos, item.getPosition());
        assertEquals(txt, item.getDisplayText());
        assertEquals(val, item.getAffectiveValue());
    }

    @Provide
    Arbitrary<?> randomItemType() {
        return Arbitraries.of(ItemTypes.values());
    }

    @Test
    void toDBO_IdMismatch() {
        when(mockSection.getID()).thenReturn(1);
        when(mockSectionDBO.getID()).thenReturn(2);

        Item item = new Item(1, mockSection, ItemTypes.EXPERIMENT, 1, "txt", "val");
        assertThrows(MapperForeignKeyMismatch.class, () -> ItemMapper.toDBO(item, mockSectionDBO));
    }

    @Test
    void fromDBO_IdMismatch() {
        when(mockSection.getID()).thenReturn(1);
        when(mockSectionDBO.getID()).thenReturn(2);

        ItemDBO itemDBO = new ItemDBO(1, mock(SectionDBO.class), ItemTypes.EXPERIMENT, 1, "txt", "val");
        assertThrows(MapperForeignKeyMismatch.class, () -> ItemMapper.fromDBO(itemDBO, mockSection));
    }
}
