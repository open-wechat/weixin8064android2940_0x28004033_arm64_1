package z04;

import android.app.Activity;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f440989a = new e();

    public final Rect a(Activity activity) {
        Rect rect;
        SnsMethodCalculate.markStartTimeMs("getNavigationBarHeight", "com.tencent.mm.plugin.sns.util.SystemNavigationBarUtils");
        o.g(activity, "activity");
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 30) {
            SnsMethodCalculate.markStartTimeMs("getNavigationHeightApi30", "com.tencent.mm.plugin.sns.util.SystemNavigationBarUtils");
            WindowMetrics currentWindowMetrics = activity.getWindowManager().getCurrentWindowMetrics();
            o.f(currentWindowMetrics, "getCurrentWindowMetrics(...)");
            Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars());
            o.f(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
            rect = new Rect(insetsIgnoringVisibility.left, insetsIgnoringVisibility.top, insetsIgnoringVisibility.right, insetsIgnoringVisibility.bottom);
            SnsMethodCalculate.markEndTimeMs("getNavigationHeightApi30", "com.tencent.mm.plugin.sns.util.SystemNavigationBarUtils");
        } else if (i16 >= 29) {
            SnsMethodCalculate.markStartTimeMs("getNavigationHeightApi29", "com.tencent.mm.plugin.sns.util.SystemNavigationBarUtils");
            WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets == null) {
                Rect rect2 = new Rect();
                SnsMethodCalculate.markEndTimeMs("getNavigationHeightApi29", "com.tencent.mm.plugin.sns.util.SystemNavigationBarUtils");
                rect = rect2;
            } else {
                rect = new Rect(rootWindowInsets.getSystemWindowInsetLeft(), rootWindowInsets.getSystemWindowInsetTop(), rootWindowInsets.getSystemWindowInsetRight(), rootWindowInsets.getSystemWindowInsetBottom());
                SnsMethodCalculate.markEndTimeMs("getNavigationHeightApi29", "com.tencent.mm.plugin.sns.util.SystemNavigationBarUtils");
            }
        } else {
            rect = new Rect();
        }
        SnsMethodCalculate.markEndTimeMs("getNavigationBarHeight", "com.tencent.mm.plugin.sns.util.SystemNavigationBarUtils");
        return rect;
    }
}
