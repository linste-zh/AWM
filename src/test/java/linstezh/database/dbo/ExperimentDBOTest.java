package linstezh.database.dbo;

import linstezh.businessLogicObjects.Experiment.Experiment;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.PropertyDefaults;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;

@PropertyDefaults(tries = 20)
public class ExperimentDBOTest {
    private ExperimentDBO exExperimentDBO;

    @BeforeEach
    void createEmptyExExperimentDBO(){
        exExperimentDBO = new ExperimentDBO();
    }

    @Property
    void createInitialisedExperimentDBO(@ForAll Integer id, @ForAll String name, @ForAll Integer timer){
        ExperimentDBO newExperimentDBO = new ExperimentDBO(id, name, timer);
        assertEquals(id, newExperimentDBO.getID());
        assertEquals(name, newExperimentDBO.getName());
        assertEquals(timer, newExperimentDBO.getTimerValue());
    }

    @Property
    void createDBOFromExperiment(@ForAll Integer id, @ForAll String name, @ForAll Integer timer){
        Experiment experiment = new Experiment(id, name, timer);
        ExperimentDBO newExperimentDBO = new ExperimentDBO(experiment);
        assertEquals(id, newExperimentDBO.getID());
        assertEquals(name, newExperimentDBO.getName());
        assertEquals(timer, newExperimentDBO.getTimerValue());
    }

    @Property
    void getAndSetId(@ForAll Integer id) {
        createEmptyExExperimentDBO();
        exExperimentDBO.setID(id);
        assertEquals(id, exExperimentDBO.getID());
    }

    @Property
    void getAndSetName(@ForAll String name) {
        createEmptyExExperimentDBO();
        exExperimentDBO.setName(name);
        assertEquals(name, exExperimentDBO.getName());
    }

    @Property
    void getAndSetTimer(@ForAll Integer time) {
        createEmptyExExperimentDBO();
        exExperimentDBO.setTimerValue(time);
        assertEquals(time, exExperimentDBO.getTimerValue());
    }
}
