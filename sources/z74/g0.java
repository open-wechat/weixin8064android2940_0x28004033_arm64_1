package z74;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f442459d;

    public g0(q0 q0Var) {
        this.f442459d = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = this.f442459d;
        m2.j(q0Var.f442529t, "do execute holdLastPlayerCore", null);
        q0Var.f442525p = q0Var.f442518f;
    }
}
