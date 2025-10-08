package z74;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f442463d;

    public h0(q0 q0Var) {
        this.f442463d = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = this.f442463d;
        a84.c cVar = q0Var.f442518f;
        m2.j(q0Var.f442529t, "Ting-Trace [" + q0Var.j0() + "] call playerCore[" + cVar + "] pause()", null);
        if (cVar != null) {
            cVar.f(true);
        }
    }
}
