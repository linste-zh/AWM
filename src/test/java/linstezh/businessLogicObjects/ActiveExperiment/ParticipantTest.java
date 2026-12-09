package linstezh.businessLogicObjects.ActiveExperiment;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.PropertyDefaults;
import net.jqwik.api.constraints.StringLength;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

@PropertyDefaults(tries = 20)
public class ParticipantTest {

    @Property
    void testName(@ForAll @StringLength(100) String name){
        Participant par = new Participant(name);
        assertEquals(name, par.getName());
    }
}
