package yf3;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.app.f7;

/* loaded from: classes7.dex */
public final class m6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n6 f435748d;

    public m6(n6 n6Var) {
        this.f435748d = n6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        n6 n6Var = this.f435748d;
        com.tencent.mm.storage.d3 d3Var = n6Var.f435768e;
        vj.o oVarB = bu0.z.b(d3Var != null ? d3Var.h1() : null);
        vj.r6 r6Var = (vj.r6) bv4.n0.c(vj.r6.class);
        Activity activity = n6Var.f435767d;
        com.tencent.mm.storage.d3 d3Var2 = n6Var.f435768e;
        ((f7) r6Var).getClass();
        com.tencent.mm.ui.tools.u0.a(oVarB, activity, d3Var2, true, 0);
    }
}
