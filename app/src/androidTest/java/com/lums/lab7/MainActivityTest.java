package com.lums.lab7;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.hamcrest.CoreMatchers.anything;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    /**
     * Test 1: Check whether the activity correctly switched.
     * We add a city, click it, and check if the ShowActivity layout (specifically the back button) is displayed.
     */
    @Test
    public void testActivitySwitch() {
        // Add a city
        onView(withId(R.id.add_city_field)).perform(typeText("Edmonton"));
        onView(withId(R.id.confirm_button)).perform(click());

        // Click the city in the list
        onData(anything()).inAdapterView(withId(R.id.city_list)).atPosition(0).perform(click());

        // Check if ShowActivity is displayed by looking for its BACK button
        onView(withId(R.id.back_button)).check(matches(isDisplayed()));
    }

    /**
     * Test 2: Test whether the city name is consistent.
     * We add a city, click it, and check if the TextView in ShowActivity shows that city name.
     */
    @Test
    public void testCityNameConsistency() {
        String cityName = "Edmonton";
        // Add a city
        onView(withId(R.id.add_city_field)).perform(typeText(cityName));
        onView(withId(R.id.confirm_button)).perform(click());

        // Click the city in the list
        onData(anything()).inAdapterView(withId(R.id.city_list)).atPosition(0).perform(click());

        // Check if the TextView shows the correct city name
        onView(withId(R.id.city_name_textview)).check(matches(withText(cityName)));
    }

    /**
     * Test 3: Test the "back" button.
     * We go to ShowActivity, click the back button, and verify we are back in MainActivity.
     */
    @Test
    public void testBackButton() {
        // Add a city
        onView(withId(R.id.add_city_field)).perform(typeText("Edmonton"));
        onView(withId(R.id.confirm_button)).perform(click());

        // Click the city in the list
        onData(anything()).inAdapterView(withId(R.id.city_list)).atPosition(0).perform(click());

        // Click the BACK button in ShowActivity
        onView(withId(R.id.back_button)).perform(click());

        // Check if we are back in MainActivity (verify the ADD CITY button is displayed)
        onView(withId(R.id.add_city_button)).check(matches(isDisplayed()));
    }
}
