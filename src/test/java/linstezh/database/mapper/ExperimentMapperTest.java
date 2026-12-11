package linstezh.database.mapper;

import linstezh.businessLogicObjects.Experiment.Experiment;
import linstezh.businessLogicObjects.Item.ExperimentItem;
import linstezh.businessLogicObjects.Item.Item;
import linstezh.businessLogicObjects.Item.ItemTypes;
import linstezh.businessLogicObjects.Section.Section;
import linstezh.database.dbo.ExperimentDBO;
import linstezh.database.dbo.ExperimentItemDBO;
import linstezh.database.dbo.ItemDBO;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.PropertyDefaults;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;

@PropertyDefaults(tries = 100)
public class ExperimentMapperTest {
    @Property
    void toDBO(@ForAll Integer id, @ForAll String name, @ForAll Integer timer){
        Experiment exp = new Experiment(id, name, timer);
        ExperimentDBO expDBO = ExperimentMapper.toDBO(exp);
        assertEquals(id, expDBO.getID());
        assertEquals(name, expDBO.getName());
        assertEquals(timer, expDBO.getTimerValue());
    }

    @Property
    void fromDBO(@ForAll Integer id, @ForAll String name, @ForAll Integer timer){
        ExperimentDBO expDBO = new ExperimentDBO(id, name, timer);
        Experiment exp = ExperimentMapper.fromDBO(expDBO);
        assertEquals(id, exp.getID());
        assertEquals(name, exp.getName());
        assertEquals(timer, exp.getTimerValue());
        assertEquals(0, exp.getSections().size());
    }
}
