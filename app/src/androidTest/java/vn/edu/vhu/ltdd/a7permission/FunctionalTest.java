package vn.edu.vhu.ltdd.a7permission;

import android.Manifest;
import android.app.Activity;
import android.app.Instrumentation.ActivityResult;
import android.app.NotificationManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.provider.MediaStore;
import androidx.test.core.app.ActivityScenario;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.espresso.intent.Intents;
import org.junit.Test;
import org.junit.runner.RunWith;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static androidx.test.espresso.intent.Intents.intending;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasAction;
import static org.junit.Assert.*;
import static org.hamcrest.Matchers.containsString;

@RunWith(AndroidJUnit4.class)
public class FunctionalTest {
    @Test public void grantedCameraPreviewAndNotification() {
        String pkg = "vn.edu.vhu.ltdd.a7permission";
        android.app.Instrumentation instrumentation = InstrumentationRegistry.getInstrumentation();
        instrumentation.getUiAutomation().grantRuntimePermission(pkg, Manifest.permission.CAMERA);
        instrumentation.getUiAutomation().grantRuntimePermission(pkg, Manifest.permission.POST_NOTIFICATIONS);
        Intents.init();
        try {
            Intent thumbnail = new Intent();
            thumbnail.putExtra("data", Bitmap.createBitmap(32, 24, Bitmap.Config.ARGB_8888));
            intending(hasAction(MediaStore.ACTION_IMAGE_CAPTURE)).respondWith(new ActivityResult(Activity.RESULT_OK, thumbnail));
            try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
                onView(withId(R.id.tvTrangThai)).check(matches(withText(containsString("ĐÃ CẤP"))));
                onView(withId(R.id.btnChupAnh)).perform(click());
                onView(withId(R.id.tvTrangThai)).check(matches(withText(containsString("Ảnh xem trước: 32 x 24 pixel"))));
                scenario.moveToState(androidx.lifecycle.Lifecycle.State.CREATED);
                scenario.moveToState(androidx.lifecycle.Lifecycle.State.RESUMED);
                onView(withId(R.id.tvTrangThai)).check(matches(withText(containsString("Ảnh xem trước: 32 x 24 pixel"))));
                scenario.recreate();
                onView(withId(R.id.tvTrangThai)).check(matches(withText(containsString("Ảnh xem trước: 32 x 24 pixel"))));
                scenario.onActivity(a -> assertNotNull(((android.widget.ImageView)a.findViewById(R.id.imgAnh)).getDrawable()));
                onView(withId(R.id.btnThongBao)).perform(click());
                instrumentation.waitForIdleSync();
                NotificationManager manager = instrumentation.getTargetContext().getSystemService(NotificationManager.class);
                assertTrue(manager.areNotificationsEnabled());
                assertNotNull(manager.getNotificationChannel("a7_channel"));
                // NotificationManager gửi sang tiến trình hệ thống bất đồng bộ.
                long deadline = android.os.SystemClock.elapsedRealtime() + 5000;
                while (manager.getActiveNotifications().length == 0
                        && android.os.SystemClock.elapsedRealtime() < deadline) {
                    android.os.SystemClock.sleep(100);
                }
                assertEquals(1, manager.getActiveNotifications().length);
                assertNotNull(manager.getActiveNotifications()[0].getNotification().contentIntent);
                manager.cancel(1001);
            }
        } finally { Intents.release(); }
    }
}
