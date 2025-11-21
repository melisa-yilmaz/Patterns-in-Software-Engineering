package de.tum.cit.aet.pse.app;

import de.tum.cit.aet.pse.model.AppStatus;
import de.tum.cit.aet.pse.model.EnvironmentData;

/**
 * HeatingApp - Controls the heating in the smart home based on environment data.
 * Heating turns on when temperature is below 18°C.
 */
public class HeatingApp extends App {

    // TODO: Create the main method to start the app similar to LightApp
    private static final double TEMPERATURE_THRESHOLD = 18.0;

    public static void main(String[] args) throws InterruptedException {
        HeatingApp app = new HeatingApp();
        app.start();
        // Keep running until interrupted
        Thread.currentThread().join();
        app.stop();
    }

    @Override
    public void onEnvironmentData(EnvironmentData data) {
        // TODO: Implement heating control logic:
        //  1) Evaluate the temperature and set the heating status and turn
        //      Heating should be "ON" when temperature is below threshold of 18.0, else "OFF"
        String status = (data.getTemperature() < TEMPERATURE_THRESHOLD) ? "ON" : "OFF";
        //  2) Optional: Log environment and heating status
        System.out.println(getAppPrefix() + " Environment: " + data);
        System.out.println(getAppPrefix() + " Temperature is now: " + status);

        // Publish status to status topic
        AppStatus appStatus = new AppStatus(getAppName(), status);
        publishStatus(appStatus);
    }

    @Override
    protected String getAppName() {
        return "Heating";
    }

    @Override
    protected String getAppPrefix() {
        return "🔥 [HEATING]";
    }
}
