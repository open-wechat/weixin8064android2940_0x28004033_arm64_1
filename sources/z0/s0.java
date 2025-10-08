package z0;

/* loaded from: classes12.dex */
public final class s0 extends androidx.compose.ui.platform.i3 implements o2.h0 {

    /* renamed from: d */
    public final q0 f440865d;

    /* renamed from: e */
    public final float f440866e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(q0 direction, float f16, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(direction, "direction");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f440865d = direction;
        this.f440866e = f16;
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
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        if (this.f440865d == s0Var.f440865d) {
            return (this.f440866e > s0Var.f440866e ? 1 : (this.f440866e == s0Var.f440866e ? 0 : -1)) == 0;
        }
        return false;
    }

    @Override // o2.h0
    public int g(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.c(this, uVar, tVar, i16);
    }

    public int hashCode() {
        return (this.f440865d.hashCode() * 31) + Float.hashCode(this.f440866e);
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
        int iJ;
        int iH;
        int iG;
        int iF;
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        boolean zD = i3.c.d(j16);
        float f16 = this.f440866e;
        q0 q0Var = this.f440865d;
        if (!zD || q0Var == q0.Vertical) {
            iJ = i3.c.j(j16);
            iH = i3.c.h(j16);
        } else {
            iJ = ji5.p.f(fi5.d.b(i3.c.h(j16) * f16), i3.c.j(j16), i3.c.h(j16));
            iH = iJ;
        }
        if (!i3.c.c(j16) || q0Var == q0.Horizontal) {
            int i16 = i3.c.i(j16);
            iG = i3.c.g(j16);
            iF = i16;
        } else {
            iF = ji5.p.f(fi5.d.b(i3.c.g(j16) * f16), i3.c.i(j16), i3.c.g(j16));
            iG = iF;
        }
        o2.m1 m1VarP = measurable.p(i3.d.a(iJ, iH, iF, iG));
        return o2.u0.b(measure, m1VarP.f316012d, m1VarP.f316013e, null, new r0(m1VarP), 4, null);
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
