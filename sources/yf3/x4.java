package yf3;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class x4 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ bu0.v2 f436067d;

    public x4(b5 b5Var, bu0.v2 v2Var) {
        this.f436067d = v2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        bu0.x2.Ia().getClass();
        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
        bu0.v2 v2Var = this.f436067d;
        s1Var.d(v2Var);
        v2Var.f17963f = null;
    }
}
