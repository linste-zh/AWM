package linstezh.businessLogicObjects.Item;

import linstezh.businessLogicObjects.Section.Section;
import net.jqwik.api.*;
import net.jqwik.api.constraints.IntRange;
import net.jqwik.api.constraints.Positive;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Date;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.params.provider.Arguments.of;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@PropertyDefaults(tries = 20)
public class ItemTest {
    private final Section exSection = mock(Section.class);
    private Item exItem;

    @BeforeEach
    void createExItem(){
        exItem = new Item(1, exSection, ItemTypes.INFORMATION, 1, "txt", "val");
    }

    @Property
    void createInitialisedItem(@ForAll Integer id, @ForAll("randomItemType") ItemTypes type, @ForAll Integer pos, @ForAll String txt, @ForAll String val){
        Item newItem = new Item(id, exSection, type, pos, txt, val);
        assertEquals(id, newItem.getID());
        assertEquals(exSection, newItem.getSection());
        assertEquals(type, newItem.getType());
        assertEquals(pos, newItem.getPosition());
        assertEquals(txt, newItem.getDisplayText());
        assertEquals(val, newItem.getAffectiveValue());
        assertNull(newItem.getDisplayDate());
    }

    @Provide
    Arbitrary<?> randomItemType() {
        return Arbitraries.of(ItemTypes.INFORMATION, ItemTypes.EXPERIMENT, ItemTypes.DISTRACTOR_IMG, ItemTypes.DISTRACTOR_TXT);
    }

    @Property
    void getAndSetId(@ForAll Integer id) {
        createExItem();
        exItem.setID(id);
        assertEquals(id, exItem.getID());
    }

    @Test
    void getAndSetSection() {
        exItem.setSection(exSection);
        assertEquals(exSection, exItem.getSection());
    }

    @ParameterizedTest
    @MethodSource("itemTypes")
    void getAndSetType(ItemTypes type) {
        exItem.setType(type);
        assertEquals(type, exItem.getType());
    }

    @ValueSource
    static Stream<Arguments> itemTypes() {
        return Stream.of(
                of(ItemTypes.INFORMATION),
                of(ItemTypes.DISTRACTOR_IMG),
                of(ItemTypes.DISTRACTOR_TXT),
                of(ItemTypes.EXPERIMENT)
        );
    }

    @Property
    void getAndSetPosition(@ForAll Integer pos) {
        createExItem();
        exItem.setPosition(pos);
        assertEquals(pos, exItem.getPosition());
    }

    @Property
    void getAndSetDisplayDate(@ForAll Long dateSeed) {
        createExItem();
        Date date = new Date(dateSeed);
        assertNull(exItem.getDisplayDate());

        exItem.setDisplayDate(date);
        assertEquals(date, exItem.getDisplayDate());
    }

    @Property
    void getAndSetDisplayText(@ForAll String text) {
        createExItem();
        exItem.setDisplayText(text);
        assertEquals(text, exItem.getDisplayText());
    }

    @Property
    void getAndSetAffectiveValue(@ForAll String val) {
        createExItem();
        exItem.setAffectiveValue(val);
        assertEquals(val, exItem.getAffectiveValue());
    }

    @Property
    void comparePosHigher(@ForAll @IntRange(min = 1, max = Integer.MAX_VALUE) Integer pos){
        createExItem();
        exItem.setPosition(pos);

        ItemInterface other = mock(ItemInterface.class);
        when(other.getPosition()).thenReturn(pos - 1);

        assertEquals(1, exItem.compareTo(other));
    }

    @Property
    void comparePosLower(@ForAll @IntRange(min = 0, max = Integer.MAX_VALUE - 1) Integer pos){
        createExItem();
        exItem.setPosition(pos);

        ItemInterface other = mock(ItemInterface.class);
        when(other.getPosition()).thenReturn(pos + 1);

        assertEquals(-1, exItem.compareTo(other));
    }

    @Property
    void comparePosEqual(@ForAll @Positive Integer pos){
        createExItem();
        exItem.setPosition(pos);

        ItemInterface other = mock(ItemInterface.class);
        when(other.getPosition()).thenReturn(pos);

        assertEquals(0, exItem.compareTo(other));
    }
}
