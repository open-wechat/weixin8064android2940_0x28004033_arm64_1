package yj4;

import android.app.Activity;
import android.view.View;
import bv4.n0;
import vt.i0;
import wt.e0;
import y45.e2;

/* loaded from: classes6.dex */
public class a0 extends wh1.t implements e2 {

    /* renamed from: m, reason: collision with root package name */
    public final boolean f437393m;

    public a0(Activity activity) {
        super(activity);
        this.f437393m = ((i0) ((e0) n0.c(e0.class))).fa();
    }

    @Override // y45.e2
    public void d(int i16, int i17, int i18, int i19, View view) {
    }

    @Override // y45.e2
    public void e(int i16, int i17, boolean z16, boolean z17, View view) {
    }

    @Override // wh1.t, wh1.w
    public boolean i() {
        return this.f437393m;
    }

    @Override // wh1.t, wh1.w
    public boolean j() {
        return this.f437393m;
    }

    @Override // y45.e2
    public boolean m(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16) {
        if (!this.f437393m) {
            return false;
        }
        if (((i18 != 0 || i16 >= 0) && (Math.abs(i18 - i26) >= 160 || i16 >= 0)) || i17 != 0) {
            return false;
        }
        y();
        return false;
    }

    @Override // wh1.t, wh1.w
    public boolean p() {
        return true;
    }

    @Override // wh1.t, wh1.w
    public boolean t() {
        return this.f437393m;
    }

    @Override // wh1.t
    public boolean w() {
        return !this.f437393m;
    }

    @Override // wh1.t
    public boolean x() {
        return this.f437393m;
    }
}
