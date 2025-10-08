package ye2;

/* loaded from: classes2.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f435214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f435215e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(int i16, f1 f1Var) {
        super(0);
        this.f435214d = i16;
        this.f435215e = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f435214d == 0) {
            f1 f1Var = this.f435215e;
            f1Var.f435133g = true;
            if (f1Var.f435132f) {
                f1Var.e().setVisibility(0);
            }
        }
        return oh5.f0.f319900a;
    }
}
