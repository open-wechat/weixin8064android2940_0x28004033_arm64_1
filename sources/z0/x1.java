package z0;

/* loaded from: classes12.dex */
public final class x1 extends androidx.compose.ui.platform.i3 implements o2.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final float f440899d;

    /* renamed from: e, reason: collision with root package name */
    public final float f440900e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f440901f;

    public x1(float f16, float f17, boolean z16, di5.l lVar, kotlin.jvm.internal.i iVar) {
        super(lVar);
        this.f440899d = f16;
        this.f440900e = f17;
        this.f440901f = z16;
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
        x1 x1Var = obj instanceof x1 ? (x1) obj : null;
        if (x1Var == null) {
            return false;
        }
        return i3.h.a(this.f440899d, x1Var.f440899d) && i3.h.a(this.f440900e, x1Var.f440900e) && this.f440901f == x1Var.f440901f;
    }

    @Override // o2.h0
    public int g(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.c(this, uVar, tVar, i16);
    }

    public int hashCode() {
        return (((Float.hashCode(this.f440899d) * 31) + Float.hashCode(this.f440900e)) * 31) + Boolean.hashCode(this.f440901f);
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
        return o2.u0.b(measure, m1VarP.f316012d, m1VarP.f316013e, null, new w1(this, m1VarP, measure), 4, null);
    }

    public String toString() {
        return "OffsetModifier(x=" + ((Object) i3.h.b(this.f440899d)) + ", y=" + ((Object) i3.h.b(this.f440900e)) + ", rtlAware=" + this.f440901f + ')';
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
