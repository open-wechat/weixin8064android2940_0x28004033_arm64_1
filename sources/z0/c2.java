package z0;

/* loaded from: classes12.dex */
public final class c2 extends androidx.compose.ui.platform.i3 implements o2.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final float f440752d;

    /* renamed from: e, reason: collision with root package name */
    public final float f440753e;

    /* renamed from: f, reason: collision with root package name */
    public final float f440754f;

    /* renamed from: g, reason: collision with root package name */
    public final float f440755g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f440756h;

    public c2(float f16, float f17, float f18, float f19, boolean z16, di5.l lVar, kotlin.jvm.internal.i iVar) {
        super(lVar);
        this.f440752d = f16;
        this.f440753e = f17;
        this.f440754f = f18;
        this.f440755g = f19;
        this.f440756h = z16;
        if (!((f16 >= 0.0f || i3.h.a(f16, Float.NaN)) && (f17 >= 0.0f || i3.h.a(f17, Float.NaN)) && ((f18 >= 0.0f || i3.h.a(f18, Float.NaN)) && (f19 >= 0.0f || i3.h.a(f19, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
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
        c2 c2Var = obj instanceof c2 ? (c2) obj : null;
        return c2Var != null && i3.h.a(this.f440752d, c2Var.f440752d) && i3.h.a(this.f440753e, c2Var.f440753e) && i3.h.a(this.f440754f, c2Var.f440754f) && i3.h.a(this.f440755g, c2Var.f440755g) && this.f440756h == c2Var.f440756h;
    }

    @Override // o2.h0
    public int g(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.c(this, uVar, tVar, i16);
    }

    public int hashCode() {
        return (((((((Float.hashCode(this.f440752d) * 31) + Float.hashCode(this.f440753e)) * 31) + Float.hashCode(this.f440754f)) * 31) + Float.hashCode(this.f440755g)) * 31) + Boolean.hashCode(this.f440756h);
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
        int iJ = measure.J(this.f440752d) + measure.J(this.f440754f);
        int iJ2 = measure.J(this.f440753e) + measure.J(this.f440755g);
        o2.m1 m1VarP = measurable.p(i3.d.f(j16, -iJ, -iJ2));
        return o2.u0.b(measure, i3.d.e(j16, m1VarP.f316012d + iJ), i3.d.d(j16, m1VarP.f316013e + iJ2), null, new b2(this, m1VarP, measure), 4, null);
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
