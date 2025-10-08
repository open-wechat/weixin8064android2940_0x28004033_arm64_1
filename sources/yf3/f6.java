package yf3;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.app.f7;

/* loaded from: classes7.dex */
public class f6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h6 f435539d;

    public f6(h6 h6Var) {
        this.f435539d = h6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vj.u6 u6Var = (vj.u6) bv4.n0.c(vj.u6.class);
        h6 h6Var = this.f435539d;
        String strH1 = h6Var.f435614e.h1();
        ((nt0.n0) u6Var).getClass();
        vj.o oVarB = bu0.z.b(strH1);
        vj.r6 r6Var = (vj.r6) bv4.n0.c(vj.r6.class);
        Activity activity = (Activity) h6Var.f435613d;
        com.tencent.mm.storage.d3 d3Var = h6Var.f435614e;
        ((f7) r6Var).getClass();
        com.tencent.mm.ui.tools.u0.a(oVarB, activity, d3Var, false, 0);
        h6Var.d();
    }
}
