package linstezh.database.mapper;

import linstezh.businessLogicObjects.Experiment.Experiment;
import linstezh.businessLogicObjects.Item.Item;
import linstezh.businessLogicObjects.Item.ItemTypes;
import linstezh.businessLogicObjects.Section.Section;
import linstezh.businessLogicObjects.Section.SectionTypes;
import linstezh.database.dbo.ExperimentDBO;
import linstezh.database.dbo.ItemDBO;
import linstezh.database.dbo.SectionDBO;
import linstezh.exceptions.MapperForeignKeyMismatch;
import net.jqwik.api.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@PropertyDefaults(tries = 500)
public class SectionMapperTest {
    Experiment mockExperiment = mock(Experiment.class);
    ExperimentDBO mockExperimentDBO = mock(ExperimentDBO.class);

    @Property
    void toDBO(@ForAll Integer id, @ForAll("randomSectionType") SectionTypes type, @ForAll Integer pos, @ForAll String name){
        when(mockExperiment.getID()).thenReturn(1);
        when(mockExperimentDBO.getID()).thenReturn(1);

        Section section = new Section(id, mockExperiment, type, pos, name);
        SectionDBO sectionDBO = SectionMapper.toDBO(section, mockExperimentDBO);

        assertEquals(id, sectionDBO.getID());
        assertEquals(mockExperimentDBO, sectionDBO.getExperiment());
        assertEquals(type, sectionDBO.getType());
        assertEquals(pos, sectionDBO.getPosition());
        assertEquals(name, sectionDBO.getName());
    }

    @Property
    void fromDBO(@ForAll Integer id, @ForAll("randomSectionType") SectionTypes type, @ForAll Integer pos, @ForAll String name){
        when(mockExperiment.getID()).thenReturn(1);
        when(mockExperimentDBO.getID()).thenReturn(1);

        SectionDBO sectionDBO = new SectionDBO(id, mockExperimentDBO, type, pos, name);
        Section section = SectionMapper.fromDBO(sectionDBO, mockExperiment);

        assertEquals(id, section.getID());
        assertEquals(mockExperiment, section.getExperiment());
        assertEquals(type, section.getType());
        assertEquals(pos, section.getPosition());
        assertEquals(name, section.getName());
        assertEquals(0, section.getItems().size());
    }

    @Provide
    Arbitrary<?> randomSectionType() {
        return Arbitraries.of(SectionTypes.values());
    }

    @Test
    void toDBO_IdMismatch() {
        when(mockExperiment.getID()).thenReturn(1);
        when(mockExperimentDBO.getID()).thenReturn(2);

        Section section = new Section(1, mockExperiment, SectionTypes.EXPERIMENT, 1, "name");
        assertThrows(MapperForeignKeyMismatch.class, () -> SectionMapper.toDBO(section, mockExperimentDBO));
    }

    @Test
    void fromDBO_IdMismatch() {
        when(mockExperiment.getID()).thenReturn(1);
        when(mockExperimentDBO.getID()).thenReturn(2);

        SectionDBO sectionDBO = new SectionDBO(1, mockExperimentDBO, SectionTypes.EXPERIMENT, 1, "name");
        assertThrows(MapperForeignKeyMismatch.class, () -> SectionMapper.fromDBO(sectionDBO, mockExperiment));
    }
}
