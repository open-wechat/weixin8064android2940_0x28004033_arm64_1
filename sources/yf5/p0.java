package yf5;

import android.widget.FrameLayout;
import gg5.w3;

/* loaded from: classes14.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436260d;

    public p0(a1 a1Var) {
        this.f436260d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a1 a1Var = this.f436260d;
        if (a1Var.f436174f.isXWalkKernel() && (a1Var.r(a1Var.f436179m) != null || a1Var.s(a1Var.f436179m) != null)) {
            w3.f("XWebNativeInterface", "attach, xwalk kernel and video view has surface view or texture view");
            FrameLayout frameLayout = a1Var.f436177i;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(-16777216);
            }
        }
        a1Var.t(true);
        x0 x0Var = a1Var.D1;
        x0 x0Var2 = x0.AttachingDetached;
        x0 x0Var3 = x0.Attached;
        if (x0Var != x0Var2) {
            a1Var.D1 = x0Var3;
        } else {
            a1Var.D1 = x0Var3;
            a1Var.n();
        }
    }
}
