package z0;

/* loaded from: classes12.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c2 f440742d;

    /* renamed from: e */
    public final /* synthetic */ o2.m1 f440743e;

    /* renamed from: f */
    public final /* synthetic */ o2.w0 f440744f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(c2 c2Var, o2.m1 m1Var, o2.w0 w0Var) {
        super(1);
        this.f440742d = c2Var;
        this.f440743e = m1Var;
        this.f440744f = w0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        c2 c2Var = this.f440742d;
        boolean z16 = c2Var.f440756h;
        float f16 = c2Var.f440753e;
        float f17 = c2Var.f440752d;
        o2.w0 w0Var = this.f440744f;
        if (z16) {
            o2.l1.e(layout, this.f440743e, w0Var.J(f17), w0Var.J(f16), 0.0f, 4, null);
        } else {
            o2.l1.b(layout, this.f440743e, w0Var.J(f17), w0Var.J(f16), 0.0f, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
