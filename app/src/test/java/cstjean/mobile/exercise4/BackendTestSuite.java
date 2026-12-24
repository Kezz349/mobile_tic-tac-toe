package cstjean.mobile.exercise4;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

/**
 * Classe qui regroupe tous les tests en un test suite.
 */
@RunWith(Suite.class)
@Suite.SuiteClasses({
    TestBoard.class,
    TestGame.class,
    TestPlayer.class
})
public class BackendTestSuite {

}
