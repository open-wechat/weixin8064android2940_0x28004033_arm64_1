package yf5;

import android.app.Activity;
import android.widget.FrameLayout;
import gg5.w3;

/* loaded from: classes14.dex */
public class z0 extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public y0 f436283d;

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        Activity activityZ;
        super.onWindowFocusChanged(z16);
        y0 y0Var = this.f436283d;
        if (y0Var != null) {
            m0 m0Var = (m0) y0Var;
            a1 a1Var = m0Var.f436257a;
            if (a1Var.f436206z1 && z16 && (activityZ = a1Var.z()) != null) {
                w3.f("XWebNativeInterface", "window callback, onWindowFocusChanged hasFocus:" + z16 + ", mIsFullscreen:" + a1Var.G1 + ", focus element:" + activityZ.getCurrentFocus() + ", mCurrentOrientation:" + a1Var.V + ", activity.getRequestedOrientation:" + activityZ.getRequestedOrientation());
                if (a1Var.G1) {
                    if (!a1Var.f436174f.getView().hasFocus()) {
                        a1Var.w(new l0(m0Var));
                    }
                    int i16 = a1Var.V;
                    if (i16 != -3 && i16 != activityZ.getRequestedOrientation()) {
                        a1Var.x(a1Var.V);
                    }
                }
                a1Var.f436206z1 = false;
            }
        }
    }

    public void setWindowFocusChangedListener(y0 y0Var) {
        this.f436283d = y0Var;
    }
}
