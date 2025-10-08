package z74;

/* loaded from: classes9.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f442494d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f442495e;

    public l0(q0 q0Var, long j16) {
        this.f442494d = q0Var;
        this.f442495e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = this.f442494d;
        q0Var.f442521i = true;
        long j16 = this.f442495e;
        q0Var.f442520h = j16;
        q0Var.f442519g = true;
        a84.c cVar = q0Var.f442518f;
        if (cVar != null) {
            cVar.seek(j16);
        }
        q0Var.f442519g = false;
    }
}
