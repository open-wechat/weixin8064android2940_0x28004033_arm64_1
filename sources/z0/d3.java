package z0;

/* loaded from: classes12.dex */
public final class d3 extends androidx.compose.ui.platform.i3 implements o2.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final float f440765d;

    /* renamed from: e, reason: collision with root package name */
    public final float f440766e;

    /* renamed from: f, reason: collision with root package name */
    public final float f440767f;

    /* renamed from: g, reason: collision with root package name */
    public final float f440768g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f440769h;

    public /* synthetic */ d3(float f16, float f17, float f18, float f19, boolean z16, di5.l lVar, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? Float.NaN : f16, (i16 & 2) != 0 ? Float.NaN : f17, (i16 & 4) != 0 ? Float.NaN : f18, (i16 & 8) != 0 ? Float.NaN : f19, z16, lVar, null);
    }

    @Override // o2.h0
    public int B(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        long jA = a(uVar);
        return i3.c.f(jA) ? i3.c.h(jA) : i3.d.e(jA, measurable.m(i16));
    }

    @Override // o2.h0
    public int L(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        long jA = a(uVar);
        return i3.c.f(jA) ? i3.c.h(jA) : i3.d.e(jA, measurable.o(i16));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long a(i3.f r8) {
        /*
            r7 = this;
            float r0 = r7.f440767f
            r1 = 2143289344(0x7fc00000, float:NaN)
            boolean r2 = i3.h.a(r0, r1)
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = 0
            if (r2 != 0) goto L27
            i3.h r2 = new i3.h
            r2.<init>(r0)
            float r0 = (float) r4
            i3.h r5 = new i3.h
            r5.<init>(r0)
            int r0 = r2.compareTo(r5)
            if (r0 >= 0) goto L20
            r2 = r5
        L20:
            float r0 = r2.f266497d
            int r0 = r8.J(r0)
            goto L28
        L27:
            r0 = r3
        L28:
            float r2 = r7.f440768g
            boolean r5 = i3.h.a(r2, r1)
            if (r5 != 0) goto L49
            i3.h r5 = new i3.h
            r5.<init>(r2)
            float r2 = (float) r4
            i3.h r6 = new i3.h
            r6.<init>(r2)
            int r2 = r5.compareTo(r6)
            if (r2 >= 0) goto L42
            r5 = r6
        L42:
            float r2 = r5.f266497d
            int r2 = r8.J(r2)
            goto L4a
        L49:
            r2 = r3
        L4a:
            float r5 = r7.f440765d
            boolean r6 = i3.h.a(r5, r1)
            if (r6 != 0) goto L5f
            int r5 = r8.J(r5)
            if (r5 <= r0) goto L59
            r5 = r0
        L59:
            if (r5 >= 0) goto L5c
            r5 = r4
        L5c:
            if (r5 == r3) goto L5f
            goto L60
        L5f:
            r5 = r4
        L60:
            float r6 = r7.f440766e
            boolean r1 = i3.h.a(r6, r1)
            if (r1 != 0) goto L75
            int r8 = r8.J(r6)
            if (r8 <= r2) goto L6f
            r8 = r2
        L6f:
            if (r8 >= 0) goto L72
            r8 = r4
        L72:
            if (r8 == r3) goto L75
            r4 = r8
        L75:
            long r0 = i3.d.a(r5, r0, r4, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.d3.a(i3.f):long");
    }

    @Override // o2.h0
    public int e(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        long jA = a(uVar);
        return i3.c.e(jA) ? i3.c.g(jA) : i3.d.d(jA, measurable.h(i16));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d3)) {
            return false;
        }
        d3 d3Var = (d3) obj;
        return i3.h.a(this.f440765d, d3Var.f440765d) && i3.h.a(this.f440766e, d3Var.f440766e) && i3.h.a(this.f440767f, d3Var.f440767f) && i3.h.a(this.f440768g, d3Var.f440768g) && this.f440769h == d3Var.f440769h;
    }

    @Override // o2.h0
    public int g(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        long jA = a(uVar);
        return i3.c.e(jA) ? i3.c.g(jA) : i3.d.d(jA, measurable.j(i16));
    }

    public int hashCode() {
        return ((((((Float.hashCode(this.f440765d) * 31) + Float.hashCode(this.f440766e)) * 31) + Float.hashCode(this.f440767f)) * 31) + Float.hashCode(this.f440768g)) * 31;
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
        int i16;
        int iG;
        long jA;
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        long jA2 = a(measure);
        if (this.f440769h) {
            jA = i3.d.a(ji5.p.f(i3.c.j(jA2), i3.c.j(j16), i3.c.h(j16)), ji5.p.f(i3.c.h(jA2), i3.c.j(j16), i3.c.h(j16)), ji5.p.f(i3.c.i(jA2), i3.c.i(j16), i3.c.g(j16)), ji5.p.f(i3.c.g(jA2), i3.c.i(j16), i3.c.g(j16)));
        } else {
            if (i3.h.a(this.f440765d, Float.NaN)) {
                iJ = i3.c.j(j16);
                int iH2 = i3.c.h(jA2);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = i3.c.j(jA2);
            }
            if (i3.h.a(this.f440767f, Float.NaN)) {
                iH = i3.c.h(j16);
                int iJ2 = i3.c.j(jA2);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = i3.c.h(jA2);
            }
            if (i3.h.a(this.f440766e, Float.NaN)) {
                i16 = i3.c.i(j16);
                int iG2 = i3.c.g(jA2);
                if (i16 > iG2) {
                    i16 = iG2;
                }
            } else {
                i16 = i3.c.i(jA2);
            }
            if (i3.h.a(this.f440768g, Float.NaN)) {
                iG = i3.c.g(j16);
                int i17 = i3.c.i(jA2);
                if (iG < i17) {
                    iG = i17;
                }
            } else {
                iG = i3.c.g(jA2);
            }
            jA = i3.d.a(iJ, iH, i16, iG);
        }
        o2.m1 m1VarP = measurable.p(jA);
        return o2.u0.b(measure, m1VarP.f316012d, m1VarP.f316013e, null, new c3(m1VarP), 4, null);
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

    public d3(float f16, float f17, float f18, float f19, boolean z16, di5.l lVar, kotlin.jvm.internal.i iVar) {
        super(lVar);
        this.f440765d = f16;
        this.f440766e = f17;
        this.f440767f = f18;
        this.f440768g = f19;
        this.f440769h = z16;
    }
}
