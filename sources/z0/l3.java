package z0;

/* loaded from: classes12.dex */
public final class l3 extends androidx.compose.ui.platform.i3 implements o2.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final q0 f440829d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f440830e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.p f440831f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f440832g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(q0 direction, boolean z16, di5.p alignmentCallback, Object align, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(direction, "direction");
        kotlin.jvm.internal.o.g(alignmentCallback, "alignmentCallback");
        kotlin.jvm.internal.o.g(align, "align");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f440829d = direction;
        this.f440830e = z16;
        this.f440831f = alignmentCallback;
        this.f440832g = align;
    }

    @Override // o2.h0
    public int B(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.d(this, uVar, tVar, i16);
    }

    @Override // o2.h0
    public int L(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.b(this, uVar, tVar, i16);
    }

    @Override // o2.h0
    public int e(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.a(this, uVar, tVar, i16);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l3)) {
            return false;
        }
        l3 l3Var = (l3) obj;
        return this.f440829d == l3Var.f440829d && this.f440830e == l3Var.f440830e && kotlin.jvm.internal.o.b(this.f440832g, l3Var.f440832g);
    }

    @Override // o2.h0
    public int g(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.c(this, uVar, tVar, i16);
    }

    public int hashCode() {
        return (((this.f440829d.hashCode() * 31) + Boolean.hashCode(this.f440830e)) * 31) + this.f440832g.hashCode();
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return v1.r.a(this, predicate);
    }

    @Override // v1.t
    public v1.t p(v1.t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return v1.q.a(this, other);
    }

    @Override // o2.h0
    public o2.t0 q(o2.w0 measure, o2.q0 measurable, long j16) {
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        q0 q0Var = q0.Vertical;
        q0 q0Var2 = this.f440829d;
        int iJ = q0Var2 != q0Var ? 0 : i3.c.j(j16);
        q0 q0Var3 = q0.Horizontal;
        int i16 = q0Var2 == q0Var3 ? i3.c.i(j16) : 0;
        boolean z16 = this.f440830e;
        o2.m1 m1VarP = measurable.p(i3.d.a(iJ, (q0Var2 == q0Var || !z16) ? i3.c.h(j16) : Integer.MAX_VALUE, i16, (q0Var2 == q0Var3 || !z16) ? i3.c.g(j16) : Integer.MAX_VALUE));
        int iF = ji5.p.f(m1VarP.f316012d, i3.c.j(j16), i3.c.h(j16));
        int iF2 = ji5.p.f(m1VarP.f316013e, i3.c.i(j16), i3.c.g(j16));
        return o2.u0.b(measure, iF, iF2, null, new k3(this, iF, m1VarP, iF2, measure), 4, null);
    }

    @Override // v1.t
    public Object w(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(this, obj);
    }

    @Override // v1.t
    public Object x(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }
}
