package linstezh.businessLogicObjects.Experiment;

import linstezh.businessLogicObjects.Section.Section;
import linstezh.businessLogicObjects.Section.SectionInterface;
import linstezh.businessLogicObjects.Section.SectionTypes;
import net.jqwik.api.*;
import net.jqwik.api.constraints.IntRange;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.params.provider.Arguments.of;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@PropertyDefaults(tries = 20)
public class ExperimentTest {
    private Experiment exExperiment;

    @BeforeEach
    void createExExperiment(){
        exExperiment = new Experiment(1, "name", 100);
    }

    @Property
    void createInitialisedExperiment(@ForAll Integer id, @ForAll String name, @ForAll Integer timer){
        Experiment newExperiment = new Experiment(id, name, timer);
        assertEquals(id, newExperiment.getID());
        assertEquals(name, newExperiment.getName());
        assertEquals(timer, newExperiment.getTimerValue());
    }

    @Property
    void getAndSetId(@ForAll Integer id) {
        createExExperiment();
        exExperiment.setID(id);
        assertEquals(id, exExperiment.getID());
    }

    @Property
    void getAndSetName(@ForAll String name) {
        createExExperiment();
        exExperiment.setName(name);
        assertEquals(name, exExperiment.getName());
    }

    @Property
    void getAndSetTimer(@ForAll Integer time) {
        createExExperiment();
        exExperiment.setTimerValue(time);
        assertEquals(time, exExperiment.getTimerValue());
    }

    @Property
    void getAndsetSections(@ForAll @IntRange(min = 0, max = 100) int n) {
        createExExperiment();
        List<SectionInterface> sections = new ArrayList<>();
        for(int x = 0; x < n; x++){
            sections.add(mock(SectionInterface.class));
        }
        exExperiment.setSections(sections);
        assertEquals(sections, exExperiment.getSections());
    }

    @Test
    void addSectionWhenEmpty(){
        SectionInterface section = mock(SectionInterface.class);

        createExExperiment();
        assertEquals(0, exExperiment.getSections().size());
        exExperiment.addSection(section);
        assertEquals(1, exExperiment.getSections().size());
        assertTrue(exExperiment.getSections().contains(section));
    }

    @Property
    void addSectionWhenNotEmpty(@ForAll @IntRange(min = 1, max = 100) int n){
        SectionInterface section = mock(SectionInterface.class);

        createExExperiment();
        List<SectionInterface> sections = new ArrayList<>();
        for(int x = 0; x < n; x++){
            sections.add(mock(SectionInterface.class));
        }

        exExperiment.setSections(sections);
        assertEquals(sections, exExperiment.getSections());
        assertEquals(sections.size(), exExperiment.getSections().size());
        exExperiment.addSection(section);
        assertEquals(sections.size() + 1, exExperiment.getSections().size());
        assertTrue(exExperiment.getSections().contains(section));
    }

    @Property
    void sortSections(@ForAll @IntRange(min = 1, max = 100) int n){
        createExExperiment();

        List<SectionInterface> sectionsSorted = new ArrayList<>();
        for(int i = 0; i < n; i++){
            sectionsSorted.add(new Section(i, exExperiment, SectionTypes.EXPERIMENT, i, "name"));
        }
        List<SectionInterface> sectionsRandom = new ArrayList<>(sectionsSorted);
        Collections.shuffle(sectionsRandom);

        exExperiment.setSections(sectionsRandom);
        exExperiment.sortSections();
        assertEquals(sectionsSorted, exExperiment.getSections());
    }

    @ParameterizedTest
    @MethodSource("sectionLists")
    void getExperimentSections(int nrExp, List<SectionTypes> sectionTypes){
        createExExperiment();
        List<SectionInterface> Sections = new ArrayList<>();
        for(SectionTypes sectionType : sectionTypes) {
            SectionInterface Section = mock(SectionInterface.class);
            when(Section.getType()).thenReturn(sectionType);
            Sections.add(Section);
        }
        exExperiment.setSections(Sections);

        assertEquals(Sections, exExperiment.getSections());
        assertEquals(nrExp, exExperiment.getExperimentSections().size());
    }

    @ValueSource
    static Stream<Arguments> sectionLists() {
        return Stream.of(
                of(0, List.of()),
                of(0, List.of(SectionTypes.START)),
                of(0, List.of(SectionTypes.TRIAL)),
                of(0, List.of(SectionTypes.END)),
                of(1, List.of(SectionTypes.EXPERIMENT)),
                of(1, List.of(SectionTypes.EXPERIMENT, SectionTypes.START)),
                of(1, List.of(SectionTypes.EXPERIMENT, SectionTypes.TRIAL)),
                of(1, List.of(SectionTypes.EXPERIMENT, SectionTypes.END)),
                of(1, List.of(SectionTypes.START, SectionTypes.EXPERIMENT)),
                of(1, List.of(SectionTypes.TRIAL, SectionTypes.EXPERIMENT)),
                of(1, List.of(SectionTypes.END, SectionTypes.EXPERIMENT)),
                of(2, List.of(SectionTypes.EXPERIMENT, SectionTypes.EXPERIMENT)),
                of(4, List.of(SectionTypes.START, SectionTypes.EXPERIMENT, SectionTypes.EXPERIMENT, SectionTypes.END, SectionTypes.START, SectionTypes.END, SectionTypes.EXPERIMENT, SectionTypes.TRIAL, SectionTypes.EXPERIMENT))
        );
    }


    //TODO: decide how to handle dir first
    /*@BeforeEach
    void createExpExperiment(){
        exmplExperiment = new Experiment(1, "experiment_name");
    }

    @Test
    void makeDir(){
        String expectedDir = "C/user" + File.separator + "Documents" + File.separator + "CARE_Experiments" + File.separator + exmplExperiment.getName();

        try (MockedStatic<Files> mockFiles = mockStatic(Files.class);
             MockedStatic<File> mockFile = mockStatic(File.class);
             MockedStatic<Path> mockPath = mockStatic(Path.class)) {

            //mockPath.when(() -> Path.of(any())).thenReturn(mockPath);

            String genDir = exmplExperiment.getExpDirPath();

            mockFiles.verify(() -> Files.createDirectories(Path.of(expectedDir)));
            assertEquals(expectedDir, genDir);
        }
    }*/
}
