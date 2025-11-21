package de.tum.cit.aet.pse.app;

import de.tum.cit.aet.pse.model.AppStatus;
import de.tum.cit.aet.pse.model.EnvironmentData;

/**
 * BlindApp - Controls the blinds in the smart home based on environment data.
 * Blinds close when sun level is high (above 70) to protect from sun.
 */
public class BlindApp extends App {

    // TODO: Create the main method to start the app similar to LightApp

    private static final int SUN_LEVEL_THRESHOLD = 70;

    public static void main(String[] args) throws InterruptedException {
        BlindApp app = new BlindApp();
        app.start();
        // Keep running until interrupted
        Thread.currentThread().join();
        app.stop();
    }

    @Override
    public void onEnvironmentData(EnvironmentData data) {

        // TODO: Implement blind control logic:
        //  1) Evaluate sun level and set the blinds status
        //      Blinds should be "CLOSED" if sun level is above the threshold of 70 else "OPEN"
        String status = (data.getSunLevel() > SUN_LEVEL_THRESHOLD) ? "CLOSED" : "OPEN";
        
        //  2) Optional: Print environment and blinds status
        System.out.println(getAppPrefix() + " Environment: " + data);
        System.out.println(getAppPrefix() + " Light is now: " + status);

        //  3) Publish AppStatus with current app name and status
        AppStatus appStatus = new AppStatus(getAppName(), status);
        publishStatus(appStatus);
    }

    @Override
    protected String getAppName() {
        return "Blinds";
    }

    @Override
    protected String getAppPrefix() {
        return "🪟 [BLINDS]";
    }
}
