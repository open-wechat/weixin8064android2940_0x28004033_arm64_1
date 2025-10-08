package z0;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f440878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2.q0 f440879e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o2.w0 f440880f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f440881g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f440882h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ v1.d f440883i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(o2.m1 m1Var, o2.q0 q0Var, o2.w0 w0Var, int i16, int i17, v1.d dVar) {
        super(1);
        this.f440878d = m1Var;
        this.f440879e = q0Var;
        this.f440880f = w0Var;
        this.f440881g = i16;
        this.f440882h = i17;
        this.f440883i = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        y.b(layout, this.f440878d, this.f440879e, this.f440880f.getLayoutDirection(), this.f440881g, this.f440882h, this.f440883i);
        return oh5.f0.f319900a;
    }
}
