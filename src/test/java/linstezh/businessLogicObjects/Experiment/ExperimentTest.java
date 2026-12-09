package linstezh.businessLogicObjects.Experiment;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;

public class ExperimentTest {
    private Experiment exmplExperiment;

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
