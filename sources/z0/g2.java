package z0;

/* loaded from: classes12.dex */
public final class g2 extends androidx.compose.ui.platform.i3 implements o2.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final d2 f440785d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(d2 paddingValues, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(paddingValues, "paddingValues");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f440785d = paddingValues;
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
        g2 g2Var = obj instanceof g2 ? (g2) obj : null;
        if (g2Var == null) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f440785d, g2Var.f440785d);
    }

    @Override // o2.h0
    public int g(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.c(this, uVar, tVar, i16);
    }

    public int hashCode() {
        return this.f440785d.hashCode();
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
        i3.s layoutDirection = measure.getLayoutDirection();
        d2 d2Var = this.f440785d;
        boolean z16 = false;
        float f16 = 0;
        if (Float.compare(((e2) d2Var).a(layoutDirection), f16) >= 0 && Float.compare(((e2) d2Var).f440772b, f16) >= 0) {
            if (Float.compare(((e2) d2Var).b(measure.getLayoutDirection()), f16) >= 0 && Float.compare(((e2) d2Var).f440774d, f16) >= 0) {
                z16 = true;
            }
        }
        if (!z16) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
        int iJ = measure.J(((e2) d2Var).a(measure.getLayoutDirection())) + measure.J(((e2) d2Var).b(measure.getLayoutDirection()));
        int iJ2 = measure.J(((e2) d2Var).f440772b) + measure.J(((e2) d2Var).f440774d);
        o2.m1 m1VarP = measurable.p(i3.d.f(j16, -iJ, -iJ2));
        return o2.u0.b(measure, i3.d.e(j16, m1VarP.f316012d + iJ), i3.d.d(j16, m1VarP.f316013e + iJ2), null, new f2(m1VarP, measure, this), 4, null);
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
