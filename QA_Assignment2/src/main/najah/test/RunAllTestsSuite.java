package main.najah.test;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("Main Code Test Suite")
@SelectClasses({
        RecipeTest.class
})
public class RunAllTestsSuite {
}