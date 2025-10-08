package z0;

/* loaded from: classes12.dex */
public final class z1 extends androidx.compose.ui.platform.i3 implements o2.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f440910d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f440911e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(di5.l offset, boolean z16, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(offset, "offset");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f440910d = offset;
        this.f440911e = z16;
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
        if (this == obj) {
            return true;
        }
        z1 z1Var = obj instanceof z1 ? (z1) obj : null;
        if (z1Var == null) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f440910d, z1Var.f440910d) && this.f440911e == z1Var.f440911e;
    }

    @Override // o2.h0
    public int g(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.c(this, uVar, tVar, i16);
    }

    public int hashCode() {
        return (this.f440910d.hashCode() * 31) + Boolean.hashCode(this.f440911e);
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
        o2.m1 m1VarP = measurable.p(j16);
        return o2.u0.b(measure, m1VarP.f316012d, m1VarP.f316013e, null, new y1(this, measure, m1VarP), 4, null);
    }

    public String toString() {
        return "OffsetPxModifier(offset=" + this.f440910d + ", rtlAware=" + this.f440911e + ')';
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
