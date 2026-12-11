package linstezh.database.dbo;

import linstezh.businessLogicObjects.Item.Item;
import linstezh.businessLogicObjects.Item.ItemTypes;
import linstezh.businessLogicObjects.Section.Section;
import linstezh.businessLogicObjects.Section.SectionTypes;
import net.jqwik.api.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Date;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.params.provider.Arguments.of;
import static org.mockito.Mockito.mock;

@PropertyDefaults(tries = 20)
public class ItemDBOTest {
    private final SectionDBO exSection = mock(SectionDBO.class);
    private ItemDBO exItemDBO;

    @BeforeEach
    void createExItemDBO(){
        exItemDBO = new ItemDBO();
    }

    @Property(tries=100)
    void createInitialisedItemDBO(@ForAll Integer id, @ForAll("randomItemType") ItemTypes type, @ForAll Integer pos, @ForAll String txt, @ForAll String val){
        ItemDBO newItemDBO = new ItemDBO(id, exSection, type, pos, txt, val);
        assertEquals(id, newItemDBO.getID());
        assertEquals(exSection, newItemDBO.getSectionID());
        assertEquals(type, newItemDBO.getType());
        assertEquals(pos, newItemDBO.getPosition());
        assertEquals(txt, newItemDBO.getDisplayText());
        assertEquals(val, newItemDBO.getAffectiveValue());
    }

    @Provide
    Arbitrary<?> randomItemType() {
        return Arbitraries.of(ItemTypes.values());
    }

    @Property
    void getAndSetId(@ForAll Integer id) {
        createExItemDBO();
        exItemDBO.setID(id);
        assertEquals(id, exItemDBO.getID());
    }

    @Property
    void getAndSetSectionID(@ForAll Integer id) {
        createExItemDBO();
        SectionDBO newSection = new SectionDBO(id, mock(ExperimentDBO.class), SectionTypes.EXPERIMENT, 1, "name");
        exItemDBO.setSectionID(newSection);
        assertEquals(newSection, exItemDBO.getSectionID());
    }

    @ParameterizedTest
    @EnumSource(ItemTypes.class)
    void getAndSetType(ItemTypes type) {
        exItemDBO.setType(type);
        assertEquals(type, exItemDBO.getType());
    }

    @Property
    void getAndSetPosition(@ForAll Integer pos) {
        createExItemDBO();
        exItemDBO.setPosition(pos);
        assertEquals(pos, exItemDBO.getPosition());
    }

    @Property
    void getAndSetDisplayText(@ForAll String text) {
        createExItemDBO();
        exItemDBO.setDisplayText(text);
        assertEquals(text, exItemDBO.getDisplayText());
    }

    @Property
    void getAndSetAffectiveValue(@ForAll String val) {
        createExItemDBO();
        exItemDBO.setAffectiveValue(val);
        assertEquals(val, exItemDBO.getAffectiveValue());
    }
}
