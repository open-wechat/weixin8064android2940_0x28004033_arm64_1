package z0;

/* loaded from: classes12.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ z1 f440905d;

    /* renamed from: e */
    public final /* synthetic */ o2.w0 f440906e;

    /* renamed from: f */
    public final /* synthetic */ o2.m1 f440907f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(z1 z1Var, o2.w0 w0Var, o2.m1 m1Var) {
        super(1);
        this.f440905d = z1Var;
        this.f440906e = w0Var;
        this.f440907f = m1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        z1 z1Var = this.f440905d;
        long j16 = ((i3.m) z1Var.f440910d.invoke(this.f440906e)).f266507a;
        if (z1Var.f440911e) {
            o2.l1.f(layout, this.f440907f, (int) (j16 >> 32), i3.m.b(j16), 0.0f, null, 12, null);
        } else {
            o2.l1.h(layout, this.f440907f, (int) (j16 >> 32), i3.m.b(j16), 0.0f, null, 12, null);
        }
        return oh5.f0.f319900a;
    }
}
