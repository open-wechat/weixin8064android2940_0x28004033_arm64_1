package y65;

import android.content.Context;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.q4;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import j1.d5;
import j1.e4;
import j1.g3;
import j1.h4;
import j1.h5;
import j1.k3;
import z0.a2;
import z0.e3;
import z0.n2;

/* loaded from: classes12.dex */
public abstract class p1 {
    public static final void a(d selectType, d type, di5.l onClick, j1.o oVar, int i16) {
        int i17;
        String strJ;
        b3.r rVar;
        long jB;
        j1.y0 y0Var;
        kotlin.jvm.internal.o.g(selectType, "selectType");
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(-779191347);
        if ((i16 & 14) == 0) {
            i17 = (y0Var2.e(selectType) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var2.e(type) ? 32 : 16;
        }
        if ((i16 & y61.h.CTRL_INDEX) == 0) {
            i17 |= y0Var2.e(onClick) ? 256 : 128;
        }
        if ((i17 & 731) == 146 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
        } else {
            Object obj = j1.e1.f275590a;
            int iOrdinal = type.ordinal();
            if (iOrdinal == 0) {
                strJ = a3.j(R.string.fzx);
            } else if (iOrdinal == 1) {
                strJ = a3.j(R.string.fzz);
            } else {
                if (iOrdinal != 2) {
                    throw new oh5.j();
                }
                strJ = a3.j(R.string.fzy);
            }
            int i18 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            y0Var2.U(-341085522);
            Object objY = y0Var2.y();
            int i19 = j1.o.f275753a;
            Object obj2 = j1.n.f275719a;
            if (objY == obj2) {
                objY = new y0.p();
                y0Var2.g0(objY);
            }
            y0.o oVar2 = (y0.o) objY;
            y0Var2.o(false);
            y0Var2.U(-341085481);
            boolean zE = y0Var2.e(onClick) | y0Var2.e(type);
            Object objY2 = y0Var2.y();
            if (zE || objY2 == obj2) {
                objY2 = new j1(onClick, type);
                y0Var2.g0(objY2);
            }
            y0Var2.o(false);
            v1.t tVarC = w0.d0.c(pVar, oVar2, null, false, null, null, (di5.a) objY2, 28, null);
            int i26 = yo.o.f438023a ? R.color.BW_0_Alpha_0_0_5 : R.color.f35355w;
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            float f16 = 8;
            v1.t tVarB = w0.b.b(tVarC, ct0.a.b(i26, context), e1.f.a(2 * f16));
            y0Var2.U(733328855);
            int i27 = v1.d.f377760a;
            o2.s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var2, 0);
            y0Var2.U(-1323940314);
            g3 g3Var = m2.f6320e;
            i3.f fVar = (i3.f) y0Var2.i(g3Var);
            i3.s sVar = (i3.s) y0Var2.i(m2.f6326k);
            q4 q4Var = (q4) y0Var2.i(m2.f6330o);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarB);
            if (!(y0Var2.f275858b instanceof j1.e)) {
                j1.l.a();
                throw null;
            }
            y0Var2.X();
            if (y0Var2.L) {
                y0Var2.j(aVar);
            } else {
                y0Var2.i0();
            }
            y0Var2.f275881y = false;
            fVar2.getClass();
            h5.a(y0Var2, s0VarC, q2.f.f332390e);
            fVar2.getClass();
            h5.a(y0Var2, fVar, q2.f.f332389d);
            fVar2.getClass();
            h5.a(y0Var2, sVar, q2.f.f332391f);
            fVar2.getClass();
            h5.a(y0Var2, q4Var, q2.f.f332392g);
            y0Var2.n();
            ((q1.h) qVarA).invoke(new h4(y0Var2), y0Var2, 0);
            y0Var2.U(2058660585);
            y0Var2.U(-2137368960);
            float f17 = ((float) 1.5d) * f16;
            float f18 = ((float) 0.5d) * f16;
            v1.t tVarH = a2.h(pVar, f17, f18, f17, f18);
            long jD = ((i3.f) y0Var2.i(g3Var)).D(((float) 1.88d) * f16);
            if (selectType == type) {
                b3.r rVar2 = b3.r.f11480e;
                rVar = b3.r.f11485m;
            } else {
                rVar = null;
            }
            if (selectType == type) {
                y0Var2.U(1962776744);
                int i28 = yo.o.f438023a ? R.color.FG_0 : R.color.BW_100_Alpha_0_8;
                Context context2 = a3.f181960a;
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                jB = ct0.a.b(i28, context2);
                y0Var2.o(false);
            } else {
                y0Var2.U(1962776793);
                int i29 = yo.o.f438023a ? R.color.FG_1 : R.color.BW_100_Alpha_0_5;
                Context context3 = a3.f181960a;
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                jB = ct0.a.b(i29, context3);
                y0Var2.o(false);
            }
            kotlin.jvm.internal.o.d(strJ);
            et0.x.a(strJ, tVarH, jB, jD, null, rVar, null, 0L, null, new h3.f(3), 0L, 0, false, 0, null, null, y0Var2, 3072, 0, 64976);
            y0Var = y0Var2;
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new k1(selectType, type, onClick, i16);
        }
    }

    public static final void b(z65.n0 viewModel, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(610569425);
        Object obj = j1.e1.f275590a;
        d5 d5VarJ3 = viewModel.J3(y0Var, 8);
        int i17 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        float f16 = 8;
        float f17 = ((float) 1.5d) * f16;
        v1.t tVarI = a2.i(pVar, f17, f17, 0.0f, f17, 4, null);
        y0Var.U(693286680);
        z0.p pVar2 = z0.p.f440844a;
        z0.d dVar = z0.p.f440845b;
        int i18 = v1.d.f377760a;
        o2.s0 s0VarA = n2.a(dVar, v1.a.f377756i, y0Var, 0);
        y0Var.U(-1323940314);
        i3.f fVar = (i3.f) y0Var.i(m2.f6320e);
        i3.s sVar = (i3.s) y0Var.i(m2.f6326k);
        q4 q4Var = (q4) y0Var.i(m2.f6330o);
        q2.f fVar2 = q2.g.P0;
        fVar2.getClass();
        di5.a aVar = q2.f.f332387b;
        di5.q qVarA = o2.f0.a(tVarI);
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
        h5.a(y0Var, s0VarA, q2.f.f332390e);
        fVar2.getClass();
        h5.a(y0Var, fVar, q2.f.f332389d);
        fVar2.getClass();
        h5.a(y0Var, sVar, q2.f.f332391f);
        fVar2.getClass();
        h5.a(y0Var, q4Var, q2.f.f332392g);
        y0Var.n();
        ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, 0);
        y0Var.U(2058660585);
        y0Var.U(-678309503);
        Object value = d5VarJ3.getValue();
        kotlin.jvm.internal.o.f(value, "<get-value>(...)");
        a((d) value, d.f432519d, new l1(viewModel), y0Var, 48);
        float f18 = 1 * f16;
        e3.a(z0.a3.h(pVar, f18), y0Var, 6);
        Object value2 = d5VarJ3.getValue();
        kotlin.jvm.internal.o.f(value2, "<get-value>(...)");
        a((d) value2, d.f432520e, new m1(viewModel), y0Var, 48);
        e3.a(z0.a3.h(pVar, f18), y0Var, 6);
        Object value3 = d5VarJ3.getValue();
        kotlin.jvm.internal.o.f(value3, "<get-value>(...)");
        a((d) value3, d.f432521f, new n1(viewModel), y0Var, 48);
        y0Var.o(false);
        y0Var.o(false);
        y0Var.o(true);
        y0Var.o(false);
        y0Var.o(false);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new o1(viewModel, i16);
        }
    }
}
