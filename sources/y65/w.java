package y65;

import android.content.Context;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.q4;
import com.tencent.mm.R;
import j1.d5;
import j1.e4;
import j1.h4;
import j1.h5;
import j1.k3;
import j1.r4;
import j1.u2;
import java.util.ArrayList;
import z0.a2;
import z0.a3;
import z0.e3;
import z0.l3;

/* loaded from: classes12.dex */
public abstract class w {
    public static final void a(di5.l onDetailClick, z65.n0 viewModel, j1.o oVar, int i16) {
        int size;
        kotlin.jvm.internal.o.g(onDetailClick, "onDetailClick");
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1936400087);
        Object obj = j1.e1.f275590a;
        y0Var.U(1058851250);
        d5 d5VarA = r1.c.a(viewModel.f442189n, new ArrayList(), y0Var, 72);
        y0Var.o(false);
        ArrayList arrayList = (ArrayList) d5VarA.getValue();
        a1.f1 f1VarA = a1.h1.a(0, 0, y0Var, 0, 3);
        float f16 = 8;
        float f17 = ((float) 1.5d) * f16;
        a1.f.b(null, f1VarA, a2.b(f17, 0.0f, 2, null), false, z0.p.f440844a.g(((float) 2.75d) * f16), null, null, false, new o(arrayList, onDetailClick), y0Var, 24960, 233);
        y0Var.U(475164255);
        Object objY = y0Var.y();
        if (objY == j1.n.f275719a) {
            objY = r4.c(0, null, 2, null);
            y0Var.g0(objY);
        }
        u2 u2Var = (u2) objY;
        y0Var.o(false);
        if (f1VarA.f().b().isEmpty()) {
            e4 e4VarQ = y0Var.q();
            if (e4VarQ != null) {
                ((k3) e4VarQ).f275697d = new p(onDetailClick, viewModel, i16);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.o.b(((z65.o0) viewModel.G3(y0Var, 8).getValue()).name(), "STOP")) {
            if (((Number) u2Var.getValue()).intValue() == 0) {
                u2Var.setValue(Integer.valueOf(f1VarA.f().b().size()));
            }
            size = ((Number) u2Var.getValue()).intValue();
        } else {
            size = f1VarA.f().b().size();
        }
        int size2 = arrayList.size() % size == 0 ? arrayList.size() / size : (arrayList.size() / size) + 1;
        if (size2 > 1) {
            e3.a(a3.h(v1.p.f377778d, f17), y0Var, 6);
            c(size2, f1VarA.d(), y0Var, 0);
        }
        e4 e4VarQ2 = y0Var.q();
        if (e4VarQ2 != null) {
            ((k3) e4VarQ2).f275697d = new q(onDetailClick, viewModel, i16);
        }
    }

    public static final void b(di5.l onDetailClick, z65.n0 viewModel, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(onDetailClick, "onDetailClick");
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1674245758);
        Object obj = j1.e1.f275590a;
        String strJ = com.tencent.mm.sdk.platformtools.a3.j(R.string.fzp);
        long jD = ((i3.f) y0Var.i(m2.f6320e)).D(is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36662gz)));
        int i17 = yo.o.f438023a ? R.color.FG_0 : R.color.BW_100_Alpha_0_8;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        long jB = ct0.a.b(i17, context);
        int i18 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        float f16 = 8;
        v1.t tVarI = a2.i(pVar, ((float) 1.5d) * f16, 1 * f16, 0.0f, 2 * f16, 4, null);
        kotlin.jvm.internal.o.d(strJ);
        et0.x.a(strJ, tVarI, jB, jD, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, y0Var, 0, 0, 65520);
        a(onDetailClick, viewModel, y0Var, (i16 & 14) | 64);
        e3.a(a3.h(pVar, 3 * f16), y0Var, 6);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new r(onDetailClick, viewModel, i16);
        }
    }

    public static final void c(int i16, int i17, j1.o oVar, int i18) {
        int i19;
        l3 l3VarC;
        l3 l3Var;
        j1.y0 y0Var;
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(164702642);
        if ((i18 & 14) == 0) {
            i19 = (y0Var2.c(i16) ? 4 : 2) | i18;
        } else {
            i19 = i18;
        }
        if ((i18 & 112) == 0) {
            i19 |= y0Var2.c(i17) ? 32 : 16;
        }
        if ((i19 & 91) == 18 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
        } else {
            Object obj = j1.e1.f275590a;
            int i26 = yo.o.f438023a ? R.color.FG_1 : R.color.f36098um;
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            long jB = ct0.a.b(i26, context);
            int i27 = yo.o.f438023a ? R.color.FG_4 : R.color.f36097ul;
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            long jB2 = ct0.a.b(i27, context2);
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            int i28 = i17 + i16;
            int i29 = i28 % i16;
            int i36 = i28 / i16;
            if (i29 != 0) {
                i36++;
            }
            f0Var.f292775d = i36;
            if (i36 > i16) {
                f0Var.f292775d = i16;
            }
            int i37 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            v1.t tVarF = a3.f(pVar, 0.0f, 1, null);
            int i38 = v1.d.f377760a;
            v1.d dVar = v1.a.f377749b;
            y0Var2.U(733328855);
            o2.s0 s0VarC = z0.y.c(dVar, false, y0Var2, 6);
            y0Var2.U(-1323940314);
            i3.f fVar = (i3.f) y0Var2.i(m2.f6320e);
            i3.s sVar = (i3.s) y0Var2.i(m2.f6326k);
            q4 q4Var = (q4) y0Var2.i(m2.f6330o);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarF);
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
            v1.b bVar = v1.a.f377759l;
            if (kotlin.jvm.internal.o.b(bVar, bVar)) {
                l3Var = a3.f440731d;
            } else if (kotlin.jvm.internal.o.b(bVar, v1.a.f377758k)) {
                l3Var = a3.f440732e;
            } else {
                l3VarC = a3.c(bVar, false);
                pVar.p(l3VarC);
                z0.e eVarG = z0.p.f440844a.g(1 * 8);
                u uVar = new u(i16, f0Var, jB, jB2);
                y0Var = y0Var2;
                a1.f.b(l3VarC, null, null, false, eVarG, null, null, false, uVar, y0Var, 24582, 238);
                y0Var.o(false);
                y0Var.o(false);
                y0Var.o(true);
                y0Var.o(false);
                y0Var.o(false);
            }
            l3VarC = l3Var;
            pVar.p(l3VarC);
            z0.e eVarG2 = z0.p.f440844a.g(1 * 8);
            u uVar2 = new u(i16, f0Var, jB, jB2);
            y0Var = y0Var2;
            a1.f.b(l3VarC, null, null, false, eVarG2, null, null, false, uVar2, y0Var, 24582, 238);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new v(i16, i17, i18);
        }
    }
}
