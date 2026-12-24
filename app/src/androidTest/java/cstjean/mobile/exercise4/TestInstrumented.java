package cstjean.mobile.exercise4;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withContentDescription;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.platform.app.InstrumentationRegistry.getInstrumentation;

import android.os.RemoteException;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.uiautomator.UiDevice;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Classe pour les tests instrumentés de l'application.
 */
@RunWith(AndroidJUnit4.class)
public class TestInstrumented {
    /**
     * Règle pour que le MainActivity soit créé et visible avant les tests.
     */
    @Rule
    public ActivityScenarioRule<MainActivity> rule = new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testPlayerOneVictory() {
        onView(withContentDescription("btn_0,0")).perform(click());
        onView(withContentDescription("btn_1,1")).perform(click());
        onView(withContentDescription("btn_0,1")).perform(click());
        onView(withContentDescription("btn_1,2")).perform(click());
        onView(withContentDescription("btn_0,2")).perform(click());
        onView(withContentDescription("btn_1,3")).perform(click());
        onView(withContentDescription("btn_0,3")).perform(click());
        onView(withContentDescription("btn_2,1")).perform(click());
        onView(withContentDescription("btn_1,0")).perform(click());
        onView(withContentDescription("btn_2,3")).perform(click());
        onView(withContentDescription("btn_2,0")).perform(click());
        onView(withContentDescription("btn_3,1")).perform(click());
        onView(withContentDescription("btn_3,0")).perform(click());
        onView(withContentDescription("btn_3,2")).perform(click());
        onView(withContentDescription("btn_2,2")).perform(click());
        onView(withContentDescription("btn_3,3")).perform(click());

        onView(withId(R.id.turnText)).check(matches(withText("Le joueur 1 (X) gagne la partie avec 6 points!")));

        onView(withId(R.id.resetButton)).perform(click());
    }

    @Test
    public void testPlayerTwoVictory() {
        onView(withContentDescription("btn_1,1")).perform(click());
        onView(withContentDescription("btn_0,0")).perform(click());
        onView(withContentDescription("btn_1,2")).perform(click());
        onView(withContentDescription("btn_0,1")).perform(click());
        onView(withContentDescription("btn_1,3")).perform(click());
        onView(withContentDescription("btn_0,2")).perform(click());
        onView(withContentDescription("btn_2,1")).perform(click());
        onView(withContentDescription("btn_0,3")).perform(click());
        onView(withContentDescription("btn_2,3")).perform(click());
        onView(withContentDescription("btn_1,0")).perform(click());
        onView(withContentDescription("btn_3,1")).perform(click());
        onView(withContentDescription("btn_2,0")).perform(click());
        onView(withContentDescription("btn_3,2")).perform(click());
        onView(withContentDescription("btn_3,0")).perform(click());
        onView(withContentDescription("btn_3,3")).perform(click());
        onView(withContentDescription("btn_2,2")).perform(click());

        onView(withId(R.id.turnText)).check(matches(withText("Le joueur 2 (O) gagne la partie avec 6 points!")));

        onView(withId(R.id.resetButton)).perform(click());
    }

    @Test
    public void testRotationPlayerOneVictory() throws RemoteException {
        onView(withContentDescription("btn_0,0")).perform(click());
        onView(withContentDescription("btn_1,1")).perform(click());
        onView(withContentDescription("btn_0,1")).perform(click());
        onView(withContentDescription("btn_1,2")).perform(click());
        onView(withContentDescription("btn_0,2")).perform(click());
        onView(withContentDescription("btn_1,3")).perform(click());
        onView(withContentDescription("btn_0,3")).perform(click());
        onView(withContentDescription("btn_2,1")).perform(click());

        UiDevice device = UiDevice.getInstance(getInstrumentation());
        device.setOrientationLeft();

        onView(withContentDescription("btn_1,0")).perform(click());
        onView(withContentDescription("btn_2,3")).perform(click());
        onView(withContentDescription("btn_2,0")).perform(click());
        onView(withContentDescription("btn_3,1")).perform(click());
        onView(withContentDescription("btn_3,0")).perform(click());
        onView(withContentDescription("btn_3,2")).perform(click());
        onView(withContentDescription("btn_2,2")).perform(click());
        onView(withContentDescription("btn_3,3")).perform(click());

        onView(withId(R.id.turnText)).check(matches(withText("Le joueur 1 (X) gagne la partie avec 6 points!")));

        onView(withId(R.id.resetButton)).perform(click());
    }

    @Test
    public void testNullGame() {
        onView(withContentDescription("btn_0,0")).perform(click());
        onView(withContentDescription("btn_1,0")).perform(click());
        onView(withContentDescription("btn_1,1")).perform(click());
        onView(withContentDescription("btn_0,2")).perform(click());
        onView(withContentDescription("btn_2,2")).perform(click());
        onView(withContentDescription("btn_0,3")).perform(click());
        onView(withContentDescription("btn_3,3")).perform(click());
        onView(withContentDescription("btn_3,1")).perform(click());
        onView(withContentDescription("btn_2,3")).perform(click());
        onView(withContentDescription("btn_2,1")).perform(click());
        onView(withContentDescription("btn_1,3")).perform(click());
        onView(withContentDescription("btn_0,1")).perform(click());
        onView(withContentDescription("btn_2,0")).perform(click());
        onView(withContentDescription("btn_3,0")).perform(click());
        onView(withContentDescription("btn_3,2")).perform(click());
        onView(withContentDescription("btn_1,2")).perform(click());

        onView(withId(R.id.turnText)).check(matches(withText("La partie est nulle, aucun joueur ne gagne!")));

        onView(withId(R.id.resetButton)).perform(click());
    }
}
