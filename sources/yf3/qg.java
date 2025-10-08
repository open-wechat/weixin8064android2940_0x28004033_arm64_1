package yf3;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* loaded from: classes10.dex */
public class qg extends View.AccessibilityDelegate {

    /* renamed from: a, reason: collision with root package name */
    public String f435882a = null;

    public qg(ng ngVar) {
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setContentDescription(this.f435882a);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        accessibilityNodeInfo.setFocusable(true);
        accessibilityNodeInfo.setClickable(true);
    }
}
