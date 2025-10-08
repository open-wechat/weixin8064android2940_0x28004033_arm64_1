package yf3;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.app.f7;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class a7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f435371d;

    public a7(b7 b7Var) {
        this.f435371d = b7Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
        vj.u6 u6Var = (vj.u6) bv4.n0.c(vj.u6.class);
        b7 b7Var = this.f435371d;
        String strH1 = b7Var.f435420e.h1();
        ((nt0.n0) u6Var).getClass();
        vj.o oVarB = bu0.z.b(strH1);
        vj.r6 r6Var = (vj.r6) bv4.n0.c(vj.r6.class);
        Activity activity = (Activity) b7Var.f435419d;
        com.tencent.mm.storage.d3 d3Var = b7Var.f435420e;
        ((f7) r6Var).getClass();
        com.tencent.mm.ui.tools.u0.a(oVarB, activity, d3Var, false, 0);
        b7Var.d();
        b7Var.a("clearAllMessage", true);
    }
}
