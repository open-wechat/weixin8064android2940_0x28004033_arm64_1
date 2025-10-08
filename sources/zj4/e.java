package zj4;

import android.content.DialogInterface;
import rd5.t0;
import rd5.u0;

/* loaded from: classes6.dex */
public final class e implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f445321d;

    public e(p pVar) {
        this.f445321d = pVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        p pVar = this.f445321d;
        pVar.getClass();
        u0 u0Var = t0.f344539d;
        o oVar = new o(pVar);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(oVar, 100L, false);
        s.b(pVar.f445338b, 3, pVar.f445340d);
    }
}
