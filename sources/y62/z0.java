package y62;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class z0 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ e1 f432297d;

    public z0(e1 e1Var) {
        this.f432297d = e1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            e1 e1Var = this.f432297d;
            g4Var.f(1, e1Var.B3().getResources().getString(R.string.e61));
            g4Var.f(2, e1Var.B3().getResources().getString(R.string.e64));
        }
    }
}
