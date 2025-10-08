package y65;

import android.content.Context;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.q4;
import com.tencent.mm.R;
import j1.c2;
import j1.d5;
import j1.e4;
import j1.g3;
import j1.h4;
import j1.h5;
import j1.k3;
import j1.r4;
import j1.u2;
import java.util.ArrayList;
import z0.a2;
import z0.a3;
import z0.e3;
import z0.n2;
import z0.o2;
import z0.q2;

/* loaded from: classes12.dex */
public abstract class i1 {
    public static final void a(v1.t modifier, String value, di5.l onValueChange, String placeHolder, di5.l onConfirm, z65.n0 viewModel, di5.a aVar, j1.o oVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(modifier, "modifier");
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(onValueChange, "onValueChange");
        kotlin.jvm.internal.o.g(placeHolder, "placeHolder");
        kotlin.jvm.internal.o.g(onConfirm, "onConfirm");
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(165242663);
        di5.a aVar2 = (i17 & 64) != 0 ? null : aVar;
        Object obj = j1.e1.f275590a;
        di5.p pVar = c.f432515a;
        c(modifier, value, placeHolder, viewModel, onValueChange, c.f432515a, c.f432516b, null, null, 0L, true, onConfirm, aVar2, y0Var, (i16 & 14) | 1773568 | (i16 & 112) | ((i16 >> 3) & y61.h.CTRL_INDEX) | ((i16 << 6) & 57344), ((i16 >> 9) & 112) | 6 | ((i16 >> 12) & y61.h.CTRL_INDEX), y61.h.CTRL_INDEX);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new o0(modifier, value, onValueChange, placeHolder, onConfirm, viewModel, aVar2, i16, i17);
        }
    }

    public static final void b(z65.n0 viewModel, di5.a onBackClick, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        kotlin.jvm.internal.o.g(onBackClick, "onBackClick");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(383074299);
        Object obj = j1.e1.f275590a;
        y0Var.U(1732794728);
        d5 d5VarA = r1.c.a(viewModel.f442182d, new ArrayList(), y0Var, 72);
        y0Var.o(false);
        d5 d5VarI3 = viewModel.I3(y0Var, 8);
        d5 d5VarG3 = viewModel.G3(y0Var, 8);
        y1.k kVar = (y1.k) y0Var.i(m2.f6321f);
        y0Var.U(-686868307);
        Object objY = y0Var.y();
        int i17 = j1.o.f275753a;
        Object obj2 = j1.n.f275719a;
        if (objY == obj2) {
            objY = new y1.d0();
            y0Var.g0(objY);
        }
        y1.d0 d0Var = (y1.d0) objY;
        y0Var.o(false);
        c3.g0 g0Var = (c3.g0) y0Var.i(m2.f6327l);
        y0Var.U(-686868209);
        Object objY2 = y0Var.y();
        if (objY2 == obj2) {
            objY2 = r4.c(Boolean.FALSE, null, 2, null);
            y0Var.g0(objY2);
        }
        u2 u2Var = (u2) objY2;
        y0Var.o(false);
        y0Var.U(-483455358);
        int i18 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        z0.p pVar2 = z0.p.f440844a;
        z0.l lVar = z0.p.f440847d;
        int i19 = v1.d.f377760a;
        o2.s0 s0VarA = z0.j0.a(lVar, v1.a.f377758k, y0Var, 0);
        y0Var.U(-1323940314);
        g3 g3Var = m2.f6320e;
        i3.f fVar = (i3.f) y0Var.i(g3Var);
        g3 g3Var2 = m2.f6326k;
        i3.s sVar = (i3.s) y0Var.i(g3Var2);
        g3 g3Var3 = m2.f6330o;
        q4 q4Var = (q4) y0Var.i(g3Var3);
        q2.f fVar2 = q2.g.P0;
        fVar2.getClass();
        di5.a aVar = q2.f.f332387b;
        di5.q qVarA = o2.f0.a(pVar);
        j1.e eVar = y0Var.f275858b;
        if (!(eVar instanceof j1.e)) {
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
        di5.p pVar3 = q2.f.f332390e;
        h5.a(y0Var, s0VarA, pVar3);
        fVar2.getClass();
        di5.p pVar4 = q2.f.f332389d;
        h5.a(y0Var, fVar, pVar4);
        fVar2.getClass();
        di5.p pVar5 = q2.f.f332391f;
        h5.a(y0Var, sVar, pVar5);
        fVar2.getClass();
        di5.p pVar6 = q2.f.f332392g;
        h5.a(y0Var, q4Var, pVar6);
        y0Var.n();
        ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, 0);
        y0Var.U(2058660585);
        y0Var.U(-1163856341);
        v1.t tVarF = a3.f(pVar, 0.0f, 1, null);
        v1.c cVar = v1.a.f377757j;
        kotlin.jvm.internal.o.g(tVarF, "<this>");
        v1.t tVarP = tVarF.p(kotlin.jvm.internal.o.b(cVar, cVar) ? a3.f440733f : kotlin.jvm.internal.o.b(cVar, v1.a.f377756i) ? a3.f440734g : a3.a(cVar, false));
        float f16 = 8;
        float f17 = 1 * f16;
        v1.t tVarI = a2.i(tVarP, f17, 0.0f, 2 * f16, 0.0f, 10, null);
        y0Var.U(693286680);
        o2.s0 s0VarA2 = n2.a(z0.p.f440845b, cVar, y0Var, 48);
        y0Var.U(-1323940314);
        i3.f fVar3 = (i3.f) y0Var.i(g3Var);
        i3.s sVar2 = (i3.s) y0Var.i(g3Var2);
        q4 q4Var2 = (q4) y0Var.i(g3Var3);
        fVar2.getClass();
        di5.q qVarA2 = o2.f0.a(tVarI);
        if (!(eVar instanceof j1.e)) {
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
        h5.a(y0Var, s0VarA2, pVar3);
        fVar2.getClass();
        h5.a(y0Var, fVar3, pVar4);
        fVar2.getClass();
        h5.a(y0Var, sVar2, pVar5);
        fVar2.getClass();
        h5.a(y0Var, q4Var2, pVar6);
        y0Var.n();
        ((q1.h) qVarA2).invoke(new h4(y0Var), y0Var, 0);
        y0Var.U(2058660585);
        y0Var.U(-678309503);
        q2 q2Var = q2.f440859a;
        String str = (String) d5VarI3.getValue();
        String strJ = com.tencent.mm.sdk.platformtools.a3.j(viewModel.f442200y ? R.string.fzu : R.string.fzt);
        v1.t tVarA = y1.g0.a(o2.a(q2Var, pVar, 1.0f, false, 2, null), d0Var);
        y0Var.U(-2063281394);
        boolean zE = y0Var.e(u2Var);
        Object objY3 = y0Var.y();
        if (zE || objY3 == obj2) {
            objY3 = new p0(u2Var);
            y0Var.g0(objY3);
        }
        y0Var.o(false);
        v1.t tVarA2 = y1.c.a(tVarA, (di5.l) objY3);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        float f18 = ((float) 1.5d) * f16;
        v1.t tVarI2 = a2.i(a3.g(w0.b.b(tVarA2, ct0.a.b(R.color.w, context), e1.f.a(((float) 0.5d) * f16)), ((float) 4.5d) * f16), f17, 0.0f, f18, 0.0f, 10, null);
        kotlin.jvm.internal.o.d(str);
        q0 q0Var = new q0(viewModel, d5VarG3);
        kotlin.jvm.internal.o.d(strJ);
        a(tVarI2, str, q0Var, strJ, new r0(viewModel), viewModel, new s0(viewModel, d5VarG3, u2Var, g0Var, d0Var), y0Var, 262144, 0);
        int i26 = v1.t.f377779a1;
        e3.a(a3.j(pVar, f18), y0Var, 6);
        v1.t tVarD = w0.d0.d(pVar, false, null, null, new t0(kVar, onBackClick), 7, null);
        String strJ2 = com.tencent.mm.sdk.platformtools.a3.j(R.string.fzs);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        long jB = ct0.a.b(R.color.un, context2);
        long jD = ((i3.f) y0Var.i(g3Var)).D(((float) 2.13d) * f16);
        kotlin.jvm.internal.o.d(strJ2);
        et0.x.a(strJ2, tVarD, jB, jD, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, y0Var, 3072, 0, 65520);
        y0Var.o(false);
        y0Var.o(false);
        y0Var.o(true);
        y0Var.o(false);
        y0Var.o(false);
        e3.a(a3.g(pVar, f17), y0Var, 6);
        e((ArrayList) d5VarA.getValue(), new u0(viewModel, kVar), y0Var, 8);
        y0Var.U(-686864228);
        if (!viewModel.C && viewModel.D) {
            c2.c("MicroMsg.ImageQuerySearchBar", new v0(g0Var, viewModel, d0Var, null), y0Var, 70);
        }
        y0Var.o(false);
        y0Var.o(false);
        y0Var.o(false);
        y0Var.o(true);
        y0Var.o(false);
        y0Var.o(false);
        Object obj3 = j1.e1.f275590a;
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new w0(viewModel, onBackClick, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0325  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c(v1.t r60, java.lang.String r61, java.lang.String r62, z65.n0 r63, di5.l r64, di5.p r65, di5.p r66, w2.o1 r67, w2.o1 r68, long r69, boolean r71, di5.l r72, di5.a r73, j1.o r74, int r75, int r76, int r77) {
        /*
            Method dump skipped, instructions count: 1090
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y65.i1.c(v1.t, java.lang.String, java.lang.String, z65.n0, di5.l, di5.p, di5.p, w2.o1, w2.o1, long, boolean, di5.l, di5.a, j1.o, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void d(java.lang.String r29, di5.a r30, j1.o r31, int r32) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y65.i1.d(java.lang.String, di5.a, j1.o, int):void");
    }

    public static final void e(ArrayList arrayList, di5.l onClick, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(onClick, "onClick");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-182850764);
        Object obj = j1.e1.f275590a;
        if (!(arrayList == null || arrayList.isEmpty())) {
            int i17 = v1.t.f377779a1;
            a1.f.a(a3.g(v1.p.f377778d, 28 * 8), null, null, false, null, null, null, false, new g1(arrayList, onClick), y0Var, 6, 254);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new h1(arrayList, onClick, i16);
        }
    }
}
