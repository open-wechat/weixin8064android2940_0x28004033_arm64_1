package z0;

import java.util.List;

/* loaded from: classes12.dex */
public final class i2 implements o2.s0 {

    /* renamed from: a */
    public final /* synthetic */ t1 f440808a;

    /* renamed from: b */
    public final /* synthetic */ float f440809b;

    /* renamed from: c */
    public final /* synthetic */ b3 f440810c;

    /* renamed from: d */
    public final /* synthetic */ di5.s f440811d;

    /* renamed from: e */
    public final /* synthetic */ p0 f440812e;

    public i2(t1 t1Var, float f16, b3 b3Var, di5.s sVar, p0 p0Var) {
        this.f440808a = t1Var;
        this.f440809b = f16;
        this.f440810c = b3Var;
        this.f440811d = sVar;
        this.f440812e = p0Var;
    }

    @Override // o2.s0
    public int a(o2.u uVar, List measurables, int i16) {
        di5.q qVar;
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        if (this.f440808a == t1.Horizontal) {
            int i17 = s1.f440867a;
            qVar = f1.f440776d;
        } else {
            int i18 = s1.f440867a;
            qVar = r1.f440863d;
        }
        return ((Number) qVar.invoke(measurables, Integer.valueOf(i16), Integer.valueOf(uVar.J(this.f440809b)))).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:232:0x01ed  */
    @Override // o2.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public o2.t0 b(o2.w0 r27, java.util.List r28, long r29) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.i2.b(o2.w0, java.util.List, long):o2.t0");
    }

    @Override // o2.s0
    public int c(o2.u uVar, List measurables, int i16) {
        di5.q qVar;
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        if (this.f440808a == t1.Horizontal) {
            int i17 = s1.f440867a;
            qVar = w0.f440891d;
        } else {
            int i18 = s1.f440867a;
            qVar = i1.f440807d;
        }
        return ((Number) qVar.invoke(measurables, Integer.valueOf(i16), Integer.valueOf(uVar.J(this.f440809b)))).intValue();
    }

    @Override // o2.s0
    public int d(o2.u uVar, List measurables, int i16) {
        di5.q qVar;
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        if (this.f440808a == t1.Horizontal) {
            int i17 = s1.f440867a;
            qVar = c1.f440751d;
        } else {
            int i18 = s1.f440867a;
            qVar = o1.f440843d;
        }
        return ((Number) qVar.invoke(measurables, Integer.valueOf(i16), Integer.valueOf(uVar.J(this.f440809b)))).intValue();
    }

    @Override // o2.s0
    public int e(o2.u uVar, List measurables, int i16) {
        di5.q qVar;
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        if (this.f440808a == t1.Horizontal) {
            int i17 = s1.f440867a;
            qVar = z0.f440909d;
        } else {
            int i18 = s1.f440867a;
            qVar = l1.f440827d;
        }
        return ((Number) qVar.invoke(measurables, Integer.valueOf(i16), Integer.valueOf(uVar.J(this.f440809b)))).intValue();
    }
}
