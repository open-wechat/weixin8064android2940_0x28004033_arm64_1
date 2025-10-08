package z0;

/* loaded from: classes12.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ x1 f440892d;

    /* renamed from: e */
    public final /* synthetic */ o2.m1 f440893e;

    /* renamed from: f */
    public final /* synthetic */ o2.w0 f440894f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(x1 x1Var, o2.m1 m1Var, o2.w0 w0Var) {
        super(1);
        this.f440892d = x1Var;
        this.f440893e = m1Var;
        this.f440894f = w0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        x1 x1Var = this.f440892d;
        boolean z16 = x1Var.f440901f;
        float f16 = x1Var.f440900e;
        float f17 = x1Var.f440899d;
        o2.w0 w0Var = this.f440894f;
        if (z16) {
            o2.l1.e(layout, this.f440893e, w0Var.J(f17), w0Var.J(f16), 0.0f, 4, null);
        } else {
            o2.l1.b(layout, this.f440893e, w0Var.J(f17), w0Var.J(f16), 0.0f, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
