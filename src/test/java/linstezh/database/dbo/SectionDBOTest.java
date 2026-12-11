package linstezh.database.dbo;

import linstezh.businessLogicObjects.Experiment.Experiment;
import linstezh.businessLogicObjects.Section.Section;
import linstezh.businessLogicObjects.Section.SectionTypes;
import net.jqwik.api.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

@PropertyDefaults(tries = 20)
public class SectionDBOTest {
    private final ExperimentDBO exExperimentDBO = mock(ExperimentDBO.class);
    private SectionDBO exSectionDBO;

    @BeforeEach
    void createExSectionDBO(){
        exSectionDBO = new SectionDBO();
    }

    @Property(tries = 1000)
    void createInitialisedSectionDBO(@ForAll Integer id, @ForAll("randomSectionType") SectionTypes type, @ForAll Integer pos, @ForAll String name){
        SectionDBO newSectionDBO = new SectionDBO(id, exExperimentDBO, type, pos, name);
        assertEquals(id, newSectionDBO.getID());
        assertEquals(exExperimentDBO, newSectionDBO.getExperimentID());
        assertEquals(type, newSectionDBO.getType());
        assertEquals(pos, newSectionDBO.getPosition());
        assertEquals(name, newSectionDBO.getName());
    }

    @Provide
    Arbitrary<?> randomSectionType() {
        return Arbitraries.of(SectionTypes.values());
    }

    @Property
    void getAndSetId(@ForAll Integer id) {
        createExSectionDBO();
        exSectionDBO.setID(id);
        assertEquals(id, exSectionDBO.getID());
    }

    @Property
    void getAndSetExperimentDBO(@ForAll Integer id) {
        createExSectionDBO();
        ExperimentDBO newExperimentDBO = new ExperimentDBO(id, "name", 1000);
        exSectionDBO.setExperimentID(newExperimentDBO);
        assertEquals(newExperimentDBO, exSectionDBO.getExperimentID());
    }

    @ParameterizedTest
    @EnumSource(SectionTypes.class)
    void getAndSetType(SectionTypes type) {
        exSectionDBO.setType(type);
        assertEquals(type, exSectionDBO.getType());
    }

    @Property
    void getAndSetPosition(@ForAll Integer pos) {
        createExSectionDBO();
        exSectionDBO.setPosition(pos);
        assertEquals(pos, exSectionDBO.getPosition());
    }

    @Property
    void getAndSetName(@ForAll String name) {
        createExSectionDBO();
        exSectionDBO.setName(name);
        assertEquals(name, exSectionDBO.getName());
    }
}
