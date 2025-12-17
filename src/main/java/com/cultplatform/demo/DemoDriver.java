package com.cultplatform.demo;

import com.cultplatform.facade.CultFitnessPlatform;

public class DemoDriver {

    public static void runTestCases() {
        CultFitnessPlatform platform = new CultFitnessPlatform();

        TestCase1.run(platform);


    }
}
