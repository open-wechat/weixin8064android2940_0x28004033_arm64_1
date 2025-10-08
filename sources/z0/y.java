package z0;

import androidx.compose.ui.platform.q4;
import j1.e4;
import j1.h4;
import j1.h5;

/* loaded from: classes12.dex */
public abstract class y {

    /* renamed from: a */
    public static final o2.s0 f440902a = new x(false, v1.a.f377748a);

    /* renamed from: b */
    public static final o2.s0 f440903b = t.f440868a;

    public static final void a(v1.t modifier, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(modifier, "modifier");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-211209833);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(modifier) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var.v()) {
            y0Var.O();
        } else {
            o2.s0 s0Var = f440903b;
            y0Var.U(-1323940314);
            i3.f fVar = (i3.f) y0Var.i(androidx.compose.ui.platform.m2.f6320e);
            i3.s sVar = (i3.s) y0Var.i(androidx.compose.ui.platform.m2.f6326k);
            q4 q4Var = (q4) y0Var.i(androidx.compose.ui.platform.m2.f6330o);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(modifier);
            int i18 = (((((i17 << 3) & 112) | 384) << 9) & 7168) | 6;
            if (!(y0Var.f275858b instanceof j1.e)) {
                j1.l.a();
                throw null;
            }
            y0Var.X();
            if (y0Var.L) {
                y0Var.j(aVar);
            } else {
                y0Var.i0();
            }
            y0Var.f275881y = false;
            fVar2.getClass();
            h5.a(y0Var, s0Var, q2.f.f332390e);
            fVar2.getClass();
            h5.a(y0Var, fVar, q2.f.f332389d);
            fVar2.getClass();
            h5.a(y0Var, sVar, q2.f.f332391f);
            fVar2.getClass();
            h5.a(y0Var, q4Var, q2.f.f332392g);
            y0Var.n();
            ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, Integer.valueOf((i18 >> 3) & 112));
            y0Var.U(2058660585);
            y0Var.U(1021196736);
            if (((i18 >> 9) & 14 & 11) == 2 && y0Var.v()) {
                y0Var.O();
            }
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((j1.k3) e4VarQ).f275697d = new r(modifier, i16);
    }

    public static final void b(o2.l1 l1Var, o2.m1 m1Var, o2.q0 q0Var, i3.s sVar, int i16, int i17, v1.d dVar) {
        v1.d dVar2;
        Object objG = q0Var.g();
        q qVar = objG instanceof q ? (q) objG : null;
        if (qVar == null || (dVar2 = qVar.f440852d) == null) {
            dVar2 = dVar;
        }
        o2.l1.d(l1Var, m1Var, ((v1.g) dVar2).a(i3.r.a(m1Var.f316012d, m1Var.f316013e), i3.r.a(i16, i17), sVar), 0.0f, 2, null);
    }

    public static final o2.s0 c(v1.d alignment, boolean z16, j1.o oVar, int i16) {
        o2.s0 s0Var;
        kotlin.jvm.internal.o.g(alignment, "alignment");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.U(56522820);
        if (!kotlin.jvm.internal.o.b(alignment, v1.a.f377748a) || z16) {
            y0Var.U(1157296644);
            boolean zE = y0Var.e(alignment);
            Object objY = y0Var.y();
            if (zE || objY == j1.n.f275719a) {
                objY = new x(z16, alignment);
                y0Var.g0(objY);
            }
            y0Var.o(false);
            s0Var = (o2.s0) objY;
        } else {
            s0Var = f440902a;
        }
        y0Var.o(false);
        return s0Var;
    }
}
