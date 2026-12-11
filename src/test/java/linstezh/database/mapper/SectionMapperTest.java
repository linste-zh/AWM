package linstezh.database.mapper;

import linstezh.businessLogicObjects.Experiment.Experiment;
import linstezh.businessLogicObjects.Item.Item;
import linstezh.businessLogicObjects.Item.ItemTypes;
import linstezh.businessLogicObjects.Section.Section;
import linstezh.businessLogicObjects.Section.SectionTypes;
import linstezh.database.dbo.ExperimentDBO;
import linstezh.database.dbo.ItemDBO;
import linstezh.database.dbo.SectionDBO;
import net.jqwik.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

@PropertyDefaults(tries = 500)
public class SectionMapperTest {
    @Property
    void toDBO(@ForAll Integer id, @ForAll("randomSectionType") SectionTypes type, @ForAll Integer pos, @ForAll String name){
        Section section = new Section(id, mock(Experiment.class), type, pos, name);
        ExperimentDBO exExperiment = mock(ExperimentDBO.class);

        SectionDBO sectionDBO = SectionMapper.toDBO(section, exExperiment);

        assertEquals(id, sectionDBO.getID());
        assertEquals(exExperiment, sectionDBO.getExperimentID());
        assertEquals(type, sectionDBO.getType());
        assertEquals(pos, sectionDBO.getPosition());
        assertEquals(name, sectionDBO.getName());
    }

    @Property
    void fromDBO(@ForAll Integer id, @ForAll("randomSectionType") SectionTypes type, @ForAll Integer pos, @ForAll String name){
        SectionDBO sectionDBO = new SectionDBO(id, mock(ExperimentDBO.class), type, pos, name);
        Experiment exExperiment = mock(Experiment.class);

        Section section = SectionMapper.fromDBO(sectionDBO, exExperiment);

        assertEquals(id, section.getID());
        assertEquals(exExperiment, section.getExperiment());
        assertEquals(type, section.getType());
        assertEquals(pos, section.getPosition());
        assertEquals(name, section.getName());
        assertEquals(0, section.getItems().size());
    }

    @Provide
    Arbitrary<?> randomSectionType() {
        return Arbitraries.of(SectionTypes.values());
    }
}
