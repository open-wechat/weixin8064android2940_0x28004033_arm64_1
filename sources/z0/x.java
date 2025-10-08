package z0;

import java.util.List;

/* loaded from: classes12.dex */
public final class x implements o2.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f440896a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v1.d f440897b;

    public x(boolean z16, v1.d dVar) {
        this.f440896a = z16;
        this.f440897b = dVar;
    }

    @Override // o2.s0
    public int a(o2.u uVar, List list, int i16) {
        return o2.r0.d(this, uVar, list, i16);
    }

    @Override // o2.s0
    public final o2.t0 b(o2.w0 MeasurePolicy, List measurables, long j16) {
        int iJ;
        o2.m1 m1VarP;
        int iMax;
        kotlin.jvm.internal.o.g(MeasurePolicy, "$this$MeasurePolicy");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        if (measurables.isEmpty()) {
            return o2.u0.b(MeasurePolicy, i3.c.j(j16), i3.c.i(j16), null, u.f440873d, 4, null);
        }
        long jA = this.f440896a ? j16 : i3.c.a(j16, 0, 0, 0, 0, 10, null);
        if (measurables.size() == 1) {
            o2.q0 q0Var = (o2.q0) measurables.get(0);
            Object objG = q0Var.g();
            q qVar = objG instanceof q ? (q) objG : null;
            if (qVar != null ? qVar.f440853e : false) {
                iJ = i3.c.j(j16);
                int i16 = i3.c.i(j16);
                i3.b bVar = i3.c.f266490b;
                int iJ2 = i3.c.j(j16);
                int i17 = i3.c.i(j16);
                if (!(iJ2 >= 0 && i17 >= 0)) {
                    throw new IllegalArgumentException(("width(" + iJ2 + ") and height(" + i17 + ") must be >= 0").toString());
                }
                m1VarP = q0Var.p(bVar.b(iJ2, iJ2, i17, i17));
                iMax = i16;
            } else {
                o2.m1 m1VarP2 = q0Var.p(jA);
                int iMax2 = Math.max(i3.c.j(j16), m1VarP2.f316012d);
                iMax = Math.max(i3.c.i(j16), m1VarP2.f316013e);
                m1VarP = m1VarP2;
                iJ = iMax2;
            }
            return o2.u0.b(MeasurePolicy, iJ, iMax, null, new v(m1VarP, q0Var, MeasurePolicy, iJ, iMax, this.f440897b), 4, null);
        }
        o2.m1[] m1VarArr = new o2.m1[measurables.size()];
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = i3.c.j(j16);
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        f0Var2.f292775d = i3.c.i(j16);
        int size = measurables.size();
        boolean z16 = false;
        for (int i18 = 0; i18 < size; i18++) {
            o2.q0 q0Var2 = (o2.q0) measurables.get(i18);
            Object objG2 = q0Var2.g();
            q qVar2 = objG2 instanceof q ? (q) objG2 : null;
            if (qVar2 != null ? qVar2.f440853e : false) {
                z16 = true;
            } else {
                o2.m1 m1VarP3 = q0Var2.p(jA);
                m1VarArr[i18] = m1VarP3;
                f0Var.f292775d = Math.max(f0Var.f292775d, m1VarP3.f316012d);
                f0Var2.f292775d = Math.max(f0Var2.f292775d, m1VarP3.f316013e);
            }
        }
        if (z16) {
            int i19 = f0Var.f292775d;
            int i26 = i19 != Integer.MAX_VALUE ? i19 : 0;
            int i27 = f0Var2.f292775d;
            long jA2 = i3.d.a(i26, i19, i27 != Integer.MAX_VALUE ? i27 : 0, i27);
            int size2 = measurables.size();
            for (int i28 = 0; i28 < size2; i28++) {
                o2.q0 q0Var3 = (o2.q0) measurables.get(i28);
                Object objG3 = q0Var3.g();
                q qVar3 = objG3 instanceof q ? (q) objG3 : null;
                if (qVar3 != null ? qVar3.f440853e : false) {
                    m1VarArr[i28] = q0Var3.p(jA2);
                }
            }
        }
        return o2.u0.b(MeasurePolicy, f0Var.f292775d, f0Var2.f292775d, null, new w(m1VarArr, measurables, MeasurePolicy, f0Var, f0Var2, this.f440897b), 4, null);
    }

    @Override // o2.s0
    public int c(o2.u uVar, List list, int i16) {
        return o2.r0.a(this, uVar, list, i16);
    }

    @Override // o2.s0
    public int d(o2.u uVar, List list, int i16) {
        return o2.r0.c(this, uVar, list, i16);
    }

    @Override // o2.s0
    public int e(o2.u uVar, List list, int i16) {
        return o2.r0.b(this, uVar, list, i16);
    }
}
