package z0;

/* loaded from: classes12.dex */
public final class i3 extends androidx.compose.ui.platform.i3 implements o2.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final float f440813d;

    /* renamed from: e, reason: collision with root package name */
    public final float f440814e;

    public i3(float f16, float f17, di5.l lVar, kotlin.jvm.internal.i iVar) {
        super(lVar);
        this.f440813d = f16;
        this.f440814e = f17;
    }

    @Override // o2.h0
    public int B(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        int iM = measurable.m(i16);
        float f16 = this.f440813d;
        int iJ = !i3.h.a(f16, Float.NaN) ? uVar.J(f16) : 0;
        return iM < iJ ? iJ : iM;
    }

    @Override // o2.h0
    public int L(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        int iO = measurable.o(i16);
        float f16 = this.f440813d;
        int iJ = !i3.h.a(f16, Float.NaN) ? uVar.J(f16) : 0;
        return iO < iJ ? iJ : iO;
    }

    @Override // o2.h0
    public int e(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        int iH = measurable.h(i16);
        float f16 = this.f440814e;
        int iJ = !i3.h.a(f16, Float.NaN) ? uVar.J(f16) : 0;
        return iH < iJ ? iJ : iH;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i3)) {
            return false;
        }
        i3 i3Var = (i3) obj;
        return i3.h.a(this.f440813d, i3Var.f440813d) && i3.h.a(this.f440814e, i3Var.f440814e);
    }

    @Override // o2.h0
    public int g(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        int iJ = measurable.j(i16);
        float f16 = this.f440814e;
        int iJ2 = !i3.h.a(f16, Float.NaN) ? uVar.J(f16) : 0;
        return iJ < iJ2 ? iJ2 : iJ;
    }

    public int hashCode() {
        return (Float.hashCode(this.f440813d) * 31) + Float.hashCode(this.f440814e);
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
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        float f16 = this.f440813d;
        int i16 = 0;
        if (i3.h.a(f16, Float.NaN) || i3.c.j(j16) != 0) {
            iJ = i3.c.j(j16);
        } else {
            iJ = measure.J(f16);
            int iH = i3.c.h(j16);
            if (iJ > iH) {
                iJ = iH;
            }
            if (iJ < 0) {
                iJ = 0;
            }
        }
        int iH2 = i3.c.h(j16);
        float f17 = this.f440814e;
        if (i3.h.a(f17, Float.NaN) || i3.c.i(j16) != 0) {
            i16 = i3.c.i(j16);
        } else {
            int iJ2 = measure.J(f17);
            int iG = i3.c.g(j16);
            if (iJ2 > iG) {
                iJ2 = iG;
            }
            if (iJ2 >= 0) {
                i16 = iJ2;
            }
        }
        o2.m1 m1VarP = measurable.p(i3.d.a(iJ, iH2, i16, i3.c.g(j16)));
        return o2.u0.b(measure, m1VarP.f316012d, m1VarP.f316013e, null, new h3(m1VarP), 4, null);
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
