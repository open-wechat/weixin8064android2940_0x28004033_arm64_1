package yf3;

import android.text.Layout;

/* loaded from: classes.dex */
public final class l7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o7 f435721d;

    public l7(o7 o7Var) {
        this.f435721d = o7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o7 o7Var = this.f435721d;
        Layout layout = o7Var.f435794d.getLayout();
        boolean z16 = (layout != null ? layout.getEllipsisCount(0) : 0) > 0;
        if (o7Var.f435802l || z16) {
            o7Var.f435795e.setVisibility(0);
        }
    }
}
