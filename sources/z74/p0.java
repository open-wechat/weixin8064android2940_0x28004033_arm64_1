package z74;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f442513d;

    public p0(q0 q0Var) {
        this.f442513d = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = this.f442513d;
        m2.j(q0Var.f442529t, "do execute stopLastPlayerCore", null);
        if (q0Var.f442525p != null) {
            q0Var.o0();
        }
    }
}
