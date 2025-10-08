package z74;

/* loaded from: classes9.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f442501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f442502e;

    public n0(q0 q0Var, float f16) {
        this.f442501d = q0Var;
        this.f442502e = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a84.c cVar = this.f442501d.f442518f;
        if (cVar != null) {
            cVar.setVolume(this.f442502e);
        }
    }
}
