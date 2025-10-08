package z74;

/* loaded from: classes9.dex */
public final class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f442497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f442498e;

    public m0(q0 q0Var, float f16) {
        this.f442497d = q0Var;
        this.f442498e = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f16 = this.f442498e;
        Float fValueOf = Float.valueOf(f16);
        q0 q0Var = this.f442497d;
        q0Var.f442522m = fValueOf;
        a84.c cVar = q0Var.f442518f;
        if (cVar != null) {
            cVar.d(f16);
        }
        q0Var.f442522m = null;
    }
}
