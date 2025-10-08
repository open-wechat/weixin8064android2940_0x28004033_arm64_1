package z74;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f442508d;

    public o0(q0 q0Var) {
        this.f442508d = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x74.l lVar = x74.l.f421331a;
        x74.l.f421335e = null;
        q0 q0Var = this.f442508d;
        q0Var.f442519g = true;
        q0Var.f442526q = false;
        a84.c cVar = q0Var.f442518f;
        m2.j(q0Var.f442529t, "Ting-Trace [" + q0Var.j0() + "] call playerCore[" + cVar + "] stop()", null);
        if (cVar != null) {
            cVar.stop();
        }
        if (cVar != null) {
            cVar.release();
        }
    }
}
