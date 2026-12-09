package linstezh.businessLogicObjects.Section;

import linstezh.businessLogicObjects.Experiment.Experiment;
import linstezh.businessLogicObjects.Item.Item;
import linstezh.businessLogicObjects.Item.ItemInterface;
import linstezh.businessLogicObjects.Item.ItemTypes;
import net.jqwik.api.*;
import net.jqwik.api.constraints.IntRange;
import net.jqwik.api.constraints.Positive;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.params.provider.Arguments.of;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@PropertyDefaults(tries = 20)
public class SectionTest {
    private final Experiment exExperiment = mock(Experiment.class);
    private Section exSection;

    @BeforeEach
    void createExSection(){
        exSection = new Section(1, exExperiment, SectionTypes.EXPERIMENT, 1, "name");
    }

    @Property
    void createInitialisedSection(@ForAll Integer id, @ForAll("randomSectionType") SectionTypes type, @ForAll Integer pos, @ForAll String name){
        Section newSection = new Section(id, exExperiment, type, pos, name);
        assertEquals(id, newSection.getID());
        assertEquals(exExperiment, newSection.getExperiment());
        assertEquals(type, newSection.getType());
        assertEquals(pos, newSection.getPosition());
        assertEquals(name, newSection.getName());
        assertEquals(0, newSection.getItems().size());
    }

    @Provide
    Arbitrary<?> randomSectionType() {
        return Arbitraries.of(SectionTypes.START, SectionTypes.TRIAL, SectionTypes.EXPERIMENT, SectionTypes.EXPERIMENT);
    }

    @Property
    void getAndSetId(@ForAll Integer id) {
        createExSection();
        exSection.setID(id);
        assertEquals(id, exSection.getID());
    }

    @Test
    void getAndSetSection() {
        exSection.setExperiment(exExperiment);
        assertEquals(exExperiment, exSection.getExperiment());
    }

    @ParameterizedTest
    @MethodSource("sectionTypes")
    void getAndSetType(SectionTypes type) {
        exSection.setType(type);
        assertEquals(type, exSection.getType());
    }

    @ValueSource
    static Stream<Arguments> sectionTypes() {
        return Stream.of(
                of(SectionTypes.START),
                of(SectionTypes.TRIAL),
                of(SectionTypes.EXPERIMENT),
                of(SectionTypes.END)
        );
    }

    @Property
    void getAndSetPosition(@ForAll Integer pos) {
        createExSection();
        exSection.setPosition(pos);
        assertEquals(pos, exSection.getPosition());
    }

    @Property
    void getAndSetName(@ForAll String name) {
        createExSection();
        exSection.setName(name);
        assertEquals(name, exSection.getName());
    }

    @Property
    void comparePosHigher(@ForAll @IntRange(min = 1, max = Integer.MAX_VALUE) Integer pos){
        createExSection();
        exSection.setPosition(pos);

        SectionInterface other = mock(SectionInterface.class);
        when(other.getPosition()).thenReturn(pos - 1);

        assertEquals(1, exSection.compareTo(other));
    }

    @Property
    void comparePosLower(@ForAll @IntRange(min = 0, max = Integer.MAX_VALUE - 1) Integer pos){
        createExSection();
        exSection.setPosition(pos);

        SectionInterface other = mock(SectionInterface.class);
        when(other.getPosition()).thenReturn(pos + 1);

        assertEquals(-1, exSection.compareTo(other));
    }

    @Property
    void comparePosEqual(@ForAll @Positive Integer pos){
        createExSection();
        exSection.setPosition(pos);

        SectionInterface other = mock(SectionInterface.class);
        when(other.getPosition()).thenReturn(pos);

        assertEquals(0, exSection.compareTo(other));
    }

    @Property
    void getAndSetItems(@ForAll @IntRange(min = 0, max = 100) int n) {
        createExSection();
        List<ItemInterface> items = new ArrayList<>();
        for(int x = 0; x < n; x++){
            items.add(mock(ItemInterface.class));
        }
        exSection.setItems(items);
        assertEquals(items, exSection.getItems());
    }

    @Test
    void addItemWhenEmpty(){
        ItemInterface item = mock(ItemInterface.class);

        createExSection();
        assertEquals(0, exSection.getItems().size());
        exSection.addItem(item);
        assertEquals(1, exSection.getItems().size());
        assertTrue(exSection.getItems().contains(item));
    }

    @Property
    void addItemWhenNotEmpty(@ForAll @IntRange(min = 1, max = 100) int nr_items){
        ItemInterface item = mock(ItemInterface.class);

        createExSection();
        List<ItemInterface> items = new ArrayList<>();
        for(int x = 0; x < nr_items; x++){
            items.add(mock(ItemInterface.class));
        }

        exSection.setItems(items);
        assertEquals(items, exSection.getItems());
        exSection.addItem(item);
        assertEquals(items.size() + 1, exSection.getItems().size());
        assertTrue(exSection.getItems().contains(item));
    }

    @ParameterizedTest
    @MethodSource("itemLists")
    void maxEvalScore(int nrExp, List<ItemTypes> itemTypes){
        createExSection();
        List<ItemInterface> items = new ArrayList<>();
        for(ItemTypes itemType : itemTypes) {
            ItemInterface item = mock(ItemInterface.class);
            when(item.getType()).thenReturn(itemType);
            items.add(item);
        }

        exSection.setItems(items);
        assertEquals(items, exSection.getItems());
        assertEquals(nrExp, exSection.maxEvalScore());
    }

    @ParameterizedTest
    @MethodSource("itemLists")
    void maxMemoryScore(int nrExp, List<ItemTypes> itemTypes){
        createExSection();
        List<ItemInterface> items = new ArrayList<>();
        for(ItemTypes itemType : itemTypes) {
            ItemInterface item = mock(ItemInterface.class);
            when(item.getType()).thenReturn(itemType);
            items.add(item);
        }
        exSection.setItems(items);

        assertEquals(items, exSection.getItems());
        assertEquals(nrExp * 2, exSection.maxMemoryScore());
    }

    @ValueSource
    static Stream<Arguments> itemLists() {
        return Stream.of(
                of(0, List.of()),
                of(0, List.of(ItemTypes.INFORMATION)),
                of(0, List.of(ItemTypes.DISTRACTOR_IMG)),
                of(0, List.of(ItemTypes.DISTRACTOR_TXT)),
                of(1, List.of(ItemTypes.EXPERIMENT)),
                of(1, List.of(ItemTypes.EXPERIMENT, ItemTypes.INFORMATION)),
                of(1, List.of(ItemTypes.EXPERIMENT, ItemTypes.DISTRACTOR_IMG)),
                of(1, List.of(ItemTypes.EXPERIMENT, ItemTypes.DISTRACTOR_TXT)),
                of(1, List.of(ItemTypes.INFORMATION, ItemTypes.EXPERIMENT)),
                of(1, List.of(ItemTypes.DISTRACTOR_TXT, ItemTypes.EXPERIMENT)),
                of(1, List.of(ItemTypes.DISTRACTOR_IMG, ItemTypes.EXPERIMENT)),
                of(2, List.of(ItemTypes.EXPERIMENT, ItemTypes.EXPERIMENT)),
                of(4, List.of(ItemTypes.INFORMATION, ItemTypes.EXPERIMENT, ItemTypes.EXPERIMENT, ItemTypes.DISTRACTOR_IMG, ItemTypes.INFORMATION, ItemTypes.INFORMATION, ItemTypes.EXPERIMENT, ItemTypes.DISTRACTOR_IMG, ItemTypes.EXPERIMENT))
        );
    }

    @Property
    void sortItems(@ForAll @IntRange(min = 1, max = 100) int nr_items){
        createExSection();

        List<ItemInterface> itemsSorted = new ArrayList<>();
        for(int i = 0; i < nr_items; i++){
            itemsSorted.add(new Item(i, exSection, ItemTypes.INFORMATION, i,"text", "val"));
        }
        List<ItemInterface> itemsRandom = new ArrayList<>(itemsSorted);
        Collections.shuffle(itemsRandom);

        exSection.setItems(itemsRandom);
        exSection.sortItems();
        assertEquals(itemsSorted, exSection.getItems());
    }
}
