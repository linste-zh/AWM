package linstezh.database.mapper;

import linstezh.businessLogicObjects.Item.Item;
import linstezh.businessLogicObjects.Item.ItemTypes;
import linstezh.businessLogicObjects.Section.Section;
import linstezh.database.dbo.ItemDBO;
import linstezh.database.dbo.SectionDBO;
import net.jqwik.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;

@PropertyDefaults(tries = 500)
public class ItemMapperTest {
    @Property
    void toDBO(@ForAll Integer id, @ForAll("randomItemType") ItemTypes type, @ForAll Integer pos, @ForAll String txt, @ForAll String val){
        Item item = new Item(id, mock(Section.class), type, pos, txt, val);
        SectionDBO exSection = mock(SectionDBO.class);

        ItemDBO itemDBO = ItemMapper.toDBO(item, exSection);

        assertEquals(id, itemDBO.getID());
        assertEquals(exSection, itemDBO.getSectionID());
        assertEquals(type, itemDBO.getType());
        assertEquals(pos, itemDBO.getPosition());
        assertEquals(txt, itemDBO.getDisplayText());
        assertEquals(val, itemDBO.getAffectiveValue());
    }

    @Property
    void fromDBO(@ForAll Integer id, @ForAll("randomItemType") ItemTypes type, @ForAll Integer pos, @ForAll String txt, @ForAll String val){
        ItemDBO itemDBO = new ItemDBO(id, mock(SectionDBO.class), type, pos, txt, val);
        Section exSection = mock(Section.class);

        Item item = ItemMapper.fromDBO(itemDBO, exSection);

        assertEquals(id, item.getID());
        assertEquals(exSection, item.getSection());
        assertEquals(type, item.getType());
        assertEquals(pos, item.getPosition());
        assertEquals(txt, item.getDisplayText());
        assertEquals(val, item.getAffectiveValue());
    }

    @Provide
    Arbitrary<?> randomItemType() {
        return Arbitraries.of(ItemTypes.values());
    }
}
