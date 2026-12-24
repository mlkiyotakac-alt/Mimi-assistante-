package com.mim.assistant;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Toast;

public class AppAccessibilityService extends AccessibilityService {

    private String lastPackage = "";

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event.getEventType() != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            return;
        }
        if (event.getPackageName() == null) {
            return;
        }

        String packageName = event.getPackageName().toString();

        if (packageName.equals(lastPackage)) {
            return;
        }
        if (packageName.equals(getPackageName())) {
            return;
        }

        lastPackage = packageName;
        Toast.makeText(this, "Mim : " + packageName, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onInterrupt() {
    }
}
