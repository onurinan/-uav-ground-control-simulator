import com.onur.uav.application.service.AlertService;
import com.onur.uav.application.service.MissionService;
import com.onur.uav.application.service.TelemetrySimulator;
import com.onur.uav.console.ConsoleFormatter;
import com.onur.uav.console.SimulationRunner;

public class Main {

    public static void main(String[] args) throws InterruptedException{
        SimulationRunner simulationRunner = new SimulationRunner(
                new TelemetrySimulator(),
                new AlertService(),
                new MissionService(),
                new ConsoleFormatter()
        );

        simulationRunner.run();
    }
}