package yf3;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.plugin.profile.ui.WxaBindBizInfoUI;

/* loaded from: classes10.dex */
public class og extends View.AccessibilityDelegate {
    public og(WxaBindBizInfoUI wxaBindBizInfoUI) {
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setClickable(false);
    }
}
