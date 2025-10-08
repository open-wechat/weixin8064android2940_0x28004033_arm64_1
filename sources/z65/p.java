package z65;

import android.content.Context;
import androidx.compose.ui.platform.e3;
import androidx.compose.ui.platform.f3;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.q4;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.wcdb.FileUtils;
import h1.y1;
import j1.d5;
import j1.e1;
import j1.e4;
import j1.g3;
import j1.h4;
import j1.h5;
import j1.k3;
import j1.y0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import o2.s0;
import y65.p1;
import z0.a2;

/* loaded from: classes12.dex */
public abstract class p {
    public static final void a(n0 viewModel, di5.l onPeopleDetailClick, di5.l onDetailClick, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        kotlin.jvm.internal.o.g(onPeopleDetailClick, "onPeopleDetailClick");
        kotlin.jvm.internal.o.g(onDetailClick, "onDetailClick");
        y0 y0Var = (y0) oVar;
        y0Var.V(-1573990129);
        Object obj = e1.f275590a;
        int i17 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        y1.a(w0.b.c(pVar, ct0.a.b(R.color.f35332c, context), null, 2, null), null, 0L, 0L, null, 0.0f, q1.i.b(y0Var, 315683923, true, new e(onPeopleDetailClick, viewModel, onDetailClick)), y0Var, 1572864, 62);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new f(viewModel, onPeopleDetailClick, onDetailClick, i16);
        }
    }

    public static final void b(n0 viewModel, di5.a onBackClick, di5.l onPeopleDetailClick, di5.l onDetailClick, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        kotlin.jvm.internal.o.g(onBackClick, "onBackClick");
        kotlin.jvm.internal.o.g(onPeopleDetailClick, "onPeopleDetailClick");
        kotlin.jvm.internal.o.g(onDetailClick, "onDetailClick");
        y0 y0Var = (y0) oVar;
        y0Var.V(1271529961);
        Object obj = e1.f275590a;
        int i17 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        y1.a(w0.b.c(pVar, ct0.a.b(R.color.f35353u, context), null, 2, null), null, 0L, 0L, null, 0.0f, q1.i.b(y0Var, 519859749, true, new g(viewModel, onBackClick, onPeopleDetailClick, onDetailClick)), y0Var, 1572864, 62);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new h(viewModel, onBackClick, onPeopleDetailClick, onDetailClick, i16);
        }
    }

    public static final void c(v1.t modifier, String loadingText, j1.o oVar, int i16) {
        int i17;
        String str;
        boolean z16;
        kotlin.jvm.internal.o.g(modifier, "modifier");
        kotlin.jvm.internal.o.g(loadingText, "loadingText");
        y0 y0Var = (y0) oVar;
        y0Var.V(917792994);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(modifier) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(loadingText) ? 32 : 16;
        }
        if ((i17 & 91) == 18 && y0Var.v()) {
            y0Var.O();
            str = loadingText;
        } else {
            Object obj = e1.f275590a;
            int i18 = i17 & 14;
            y0Var.U(-483455358);
            z0.p pVar = z0.p.f440844a;
            z0.l lVar = z0.p.f440847d;
            int i19 = v1.d.f377760a;
            int i26 = i18 >> 3;
            s0 s0VarA = z0.j0.a(lVar, v1.a.f377758k, y0Var, (i26 & 112) | (i26 & 14));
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
            di5.q qVarA = o2.f0.a(modifier);
            int i27 = ((((i18 << 3) & 112) << 9) & 7168) | 6;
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
            di5.p pVar2 = q2.f.f332390e;
            h5.a(y0Var, s0VarA, pVar2);
            fVar2.getClass();
            di5.p pVar3 = q2.f.f332389d;
            h5.a(y0Var, fVar, pVar3);
            fVar2.getClass();
            di5.p pVar4 = q2.f.f332391f;
            h5.a(y0Var, sVar, pVar4);
            fVar2.getClass();
            di5.p pVar5 = q2.f.f332392g;
            h5.a(y0Var, q4Var, pVar5);
            y0Var.n();
            ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, Integer.valueOf((i27 >> 3) & 112));
            y0Var.U(2058660585);
            y0Var.U(-1163856341);
            if (((i27 >> 9) & 14 & 11) == 2 && y0Var.v()) {
                y0Var.O();
                str = loadingText;
                z16 = false;
            } else {
                int i28 = v1.t.f377779a1;
                v1.p pVar6 = v1.p.f377778d;
                v1.t tVarF = z0.a3.f(pVar6, 0.0f, 1, null);
                y0Var.U(733328855);
                s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var, 0);
                y0Var.U(-1323940314);
                i3.f fVar3 = (i3.f) y0Var.i(g3Var);
                i3.s sVar2 = (i3.s) y0Var.i(g3Var2);
                q4 q4Var2 = (q4) y0Var.i(g3Var3);
                fVar2.getClass();
                di5.q qVarA2 = o2.f0.a(tVarF);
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
                h5.a(y0Var, s0VarC, pVar2);
                fVar2.getClass();
                h5.a(y0Var, fVar3, pVar3);
                fVar2.getClass();
                h5.a(y0Var, sVar2, pVar4);
                fVar2.getClass();
                h5.a(y0Var, q4Var2, pVar5);
                y0Var.n();
                ((q1.h) qVarA2).invoke(new h4(y0Var), y0Var, 0);
                y0Var.U(2058660585);
                y0Var.U(-2137368960);
                v1.d dVar = v1.a.f377749b;
                boolean z17 = f3.f6243a;
                z0.q qVar = new z0.q(dVar, false, e3.f6234d);
                pVar6.p(qVar);
                str = loadingText;
                y65.n0.d(a2.i(qVar, 0.0f, 25 * 8, 0.0f, 0.0f, 13, null), str, y0Var, i17 & 112);
                z16 = false;
                y0Var.o(false);
                y0Var.o(false);
                y0Var.o(true);
                y0Var.o(false);
                y0Var.o(false);
            }
            y0Var.o(z16);
            y0Var.o(z16);
            y0Var.o(true);
            y0Var.o(z16);
            y0Var.o(z16);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new i(modifier, str, i16);
        }
    }

    public static final void d(v1.t modifier, di5.l onPeopleDetailClick, n0 viewModel, di5.l onDetailClick, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(modifier, "modifier");
        kotlin.jvm.internal.o.g(onPeopleDetailClick, "onPeopleDetailClick");
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        kotlin.jvm.internal.o.g(onDetailClick, "onDetailClick");
        y0 y0Var = (y0) oVar;
        y0Var.V(-1013693);
        Object obj = e1.f275590a;
        d5 d5VarG3 = viewModel.G3(y0Var, 8);
        d5 d5VarE3 = viewModel.E3(y0Var, 8);
        d5 d5VarK3 = viewModel.K3(y0Var, 8);
        d5 d5VarF3 = viewModel.F3(y0Var, 8);
        y0Var.U(190570221);
        if (!kotlin.jvm.internal.o.b(((o0) d5VarG3.getValue()).name(), "NO_START")) {
            kotlin.jvm.internal.o.f(d5VarE3.getValue(), "<get-value>(...)");
            if ((!((Collection) r5).isEmpty()) || (!viewModel.f442192q.isEmpty())) {
                p1.b(viewModel, y0Var, 8);
            }
        }
        y0Var.o(false);
        y0Var.U(190570421);
        if (kotlin.jvm.internal.o.b(((o0) d5VarG3.getValue()).name(), "START") && ((ArrayList) d5VarE3.getValue()).isEmpty()) {
            Object value = d5VarF3.getValue();
            kotlin.jvm.internal.o.f(value, "<get-value>(...)");
            c(modifier, (String) value, y0Var, i16 & 14);
        }
        y0Var.o(false);
        y0Var.U(190570592);
        if (kotlin.jvm.internal.o.b(((p0) d5VarK3.getValue()).name(), "NORMAL")) {
            g(modifier, viewModel, onDetailClick, y0Var, (i16 & 14) | 64 | ((i16 >> 3) & y61.h.CTRL_INDEX));
        }
        y0Var.o(false);
        y0Var.U(190570727);
        if (kotlin.jvm.internal.o.b(((p0) d5VarK3.getValue()).name(), "PERSON")) {
            h(modifier, onPeopleDetailClick, onDetailClick, viewModel, y0Var, (i16 & 14) | 4096 | (i16 & 112) | ((i16 >> 3) & y61.h.CTRL_INDEX));
        }
        y0Var.o(false);
        f(modifier, viewModel, 27 * 8, y0Var, (i16 & 14) | FileUtils.S_IRWXU);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new j(modifier, onPeopleDetailClick, viewModel, onDetailClick, i16);
        }
    }

    public static final void e(v1.t modifier, di5.l onPeopleDetailClick, n0 viewModel, di5.l onDetailClick, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(modifier, "modifier");
        kotlin.jvm.internal.o.g(onPeopleDetailClick, "onPeopleDetailClick");
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        kotlin.jvm.internal.o.g(onDetailClick, "onDetailClick");
        y0 y0Var = (y0) oVar;
        y0Var.V(408473838);
        Object obj = e1.f275590a;
        d5 d5VarG3 = viewModel.G3(y0Var, 8);
        viewModel.J3(y0Var, 8);
        d5 d5VarE3 = viewModel.E3(y0Var, 8);
        d5 d5VarK3 = viewModel.K3(y0Var, 8);
        d5 d5VarF3 = viewModel.F3(y0Var, 8);
        y0Var.U(-1495458354);
        if (!kotlin.jvm.internal.o.b(((o0) d5VarG3.getValue()).name(), "NO_START")) {
            p1.b(viewModel, y0Var, 8);
        }
        y0Var.o(false);
        y0Var.U(-1495458238);
        if (kotlin.jvm.internal.o.b(((o0) d5VarG3.getValue()).name(), "START") && ((ArrayList) d5VarE3.getValue()).isEmpty()) {
            Object value = d5VarF3.getValue();
            kotlin.jvm.internal.o.f(value, "<get-value>(...)");
            c(modifier, (String) value, y0Var, i16 & 14);
        }
        y0Var.o(false);
        y0Var.U(-1495458067);
        if (kotlin.jvm.internal.o.b(((p0) d5VarK3.getValue()).name(), "NORMAL")) {
            g(modifier, viewModel, onDetailClick, y0Var, (i16 & 14) | 64 | ((i16 >> 3) & y61.h.CTRL_INDEX));
        }
        y0Var.o(false);
        y0Var.U(-1495457932);
        if (kotlin.jvm.internal.o.b(((p0) d5VarK3.getValue()).name(), "PERSON")) {
            h(modifier, onPeopleDetailClick, onDetailClick, viewModel, y0Var, (i16 & 14) | 4096 | (i16 & 112) | ((i16 >> 3) & y61.h.CTRL_INDEX));
        }
        y0Var.o(false);
        f(modifier, viewModel, 25 * 8, y0Var, (i16 & 14) | FileUtils.S_IRWXU);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new k(modifier, onPeopleDetailClick, viewModel, onDetailClick, i16);
        }
    }

    public static final void f(v1.t modifier, n0 viewModel, float f16, j1.o oVar, int i16) {
        oh5.l lVar;
        kotlin.jvm.internal.o.g(modifier, "modifier");
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        y0 y0Var = (y0) oVar;
        y0Var.V(1388826100);
        Object obj = e1.f275590a;
        d5 d5VarG3 = viewModel.G3(y0Var, 8);
        d5 d5VarJ3 = viewModel.J3(y0Var, 8);
        d5 d5VarE3 = viewModel.E3(y0Var, 8);
        if (kotlin.jvm.internal.o.b(((o0) d5VarG3.getValue()).name(), "STOP") && ((ArrayList) d5VarE3.getValue()).isEmpty()) {
            Object value = d5VarJ3.getValue();
            kotlin.jvm.internal.o.d(value);
            int iOrdinal = ((y65.d) value).ordinal();
            if (iOrdinal == 0) {
                lVar = new oh5.l(a3.j(R.string.fzh), a3.j(R.string.fzi));
            } else if (iOrdinal == 1) {
                lVar = new oh5.l(a3.j(R.string.fzl), a3.j(R.string.fzm));
            } else {
                if (iOrdinal != 2) {
                    throw new oh5.j();
                }
                lVar = new oh5.l(a3.j(R.string.fzj), a3.j(R.string.fzk));
            }
            String str = (String) lVar.f319907d;
            String str2 = (String) lVar.f319908e;
            int i17 = i16 & 14;
            y0Var.U(733328855);
            int i18 = v1.d.f377760a;
            int i19 = i17 >> 3;
            s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var, (i19 & 112) | (i19 & 14));
            y0Var.U(-1323940314);
            i3.f fVar = (i3.f) y0Var.i(m2.f6320e);
            i3.s sVar = (i3.s) y0Var.i(m2.f6326k);
            q4 q4Var = (q4) y0Var.i(m2.f6330o);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(modifier);
            int i26 = ((((i17 << 3) & 112) << 9) & 7168) | 6;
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
            h5.a(y0Var, s0VarC, q2.f.f332390e);
            fVar2.getClass();
            h5.a(y0Var, fVar, q2.f.f332389d);
            fVar2.getClass();
            h5.a(y0Var, sVar, q2.f.f332391f);
            fVar2.getClass();
            h5.a(y0Var, q4Var, q2.f.f332392g);
            y0Var.n();
            ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, Integer.valueOf((i26 >> 3) & 112));
            y0Var.U(2058660585);
            y0Var.U(-2137368960);
            if (((i26 >> 9) & 14 & 11) == 2 && y0Var.v()) {
                y0Var.O();
            } else {
                kotlin.jvm.internal.o.d(str);
                Object value2 = viewModel.I3(y0Var, 8).getValue();
                kotlin.jvm.internal.o.f(value2, "<get-value>(...)");
                String str3 = (String) value2;
                kotlin.jvm.internal.o.d(str2);
                int i27 = v1.t.f377779a1;
                v1.t tVarI = a2.i(v1.p.f377778d, 0.0f, f16, 0.0f, 0.0f, 13, null);
                v1.d dVar = v1.a.f377749b;
                kotlin.jvm.internal.o.g(tVarI, "<this>");
                boolean z16 = f3.f6243a;
                y65.n0.g(str, str3, str2, tVarI.p(new z0.q(dVar, false, e3.f6234d)), y0Var, 0);
            }
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new l(modifier, viewModel, f16, i16);
        }
    }

    public static final void g(v1.t modifier, n0 viewModel, di5.l onDetailClick, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(modifier, "modifier");
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        kotlin.jvm.internal.o.g(onDetailClick, "onDetailClick");
        y0 y0Var = (y0) oVar;
        y0Var.V(1588648199);
        Object obj = e1.f275590a;
        if (!kotlin.jvm.internal.o.b(((o0) viewModel.G3(y0Var, 8).getValue()).name(), "NO_START")) {
            kotlin.jvm.internal.o.f(viewModel.E3(y0Var, 8).getValue(), "<get-value>(...)");
            if (!((Collection) r1).isEmpty()) {
                int i17 = i16 & 14;
                y0Var.U(-483455358);
                z0.p pVar = z0.p.f440844a;
                z0.l lVar = z0.p.f440847d;
                int i18 = v1.d.f377760a;
                int i19 = i17 >> 3;
                s0 s0VarA = z0.j0.a(lVar, v1.a.f377758k, y0Var, (i19 & 112) | (i19 & 14));
                y0Var.U(-1323940314);
                i3.f fVar = (i3.f) y0Var.i(m2.f6320e);
                i3.s sVar = (i3.s) y0Var.i(m2.f6326k);
                q4 q4Var = (q4) y0Var.i(m2.f6330o);
                q2.f fVar2 = q2.g.P0;
                fVar2.getClass();
                di5.a aVar = q2.f.f332387b;
                di5.q qVarA = o2.f0.a(modifier);
                int i26 = ((((i17 << 3) & 112) << 9) & 7168) | 6;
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
                ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, Integer.valueOf((i26 >> 3) & 112));
                y0Var.U(2058660585);
                y0Var.U(-1163856341);
                if (((i26 >> 9) & 14 & 11) == 2 && y0Var.v()) {
                    y0Var.O();
                } else {
                    y65.n0.b(viewModel, null, 0, onDetailClick, null, y0Var, ((i16 << 3) & 7168) | 8, 22);
                }
                y0Var.o(false);
                y0Var.o(false);
                y0Var.o(true);
                y0Var.o(false);
                y0Var.o(false);
            }
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new m(modifier, viewModel, onDetailClick, i16);
        }
    }

    public static final void h(v1.t modifier, di5.l onPeopleDetailClick, di5.l onDetailClick, n0 viewModel, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(modifier, "modifier");
        kotlin.jvm.internal.o.g(onPeopleDetailClick, "onPeopleDetailClick");
        kotlin.jvm.internal.o.g(onDetailClick, "onDetailClick");
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        y0 y0Var = (y0) oVar;
        y0Var.V(1306111506);
        Object obj = e1.f275590a;
        if (!kotlin.jvm.internal.o.b(((o0) viewModel.G3(y0Var, 8).getValue()).name(), "NO_START")) {
            kotlin.jvm.internal.o.f(viewModel.E3(y0Var, 8).getValue(), "<get-value>(...)");
            if (!((Collection) r1).isEmpty()) {
                int i17 = i16 & 14;
                y0Var.U(-483455358);
                z0.p pVar = z0.p.f440844a;
                z0.l lVar = z0.p.f440847d;
                int i18 = v1.d.f377760a;
                int i19 = i17 >> 3;
                s0 s0VarA = z0.j0.a(lVar, v1.a.f377758k, y0Var, (i19 & 112) | (i19 & 14));
                y0Var.U(-1323940314);
                i3.f fVar = (i3.f) y0Var.i(m2.f6320e);
                i3.s sVar = (i3.s) y0Var.i(m2.f6326k);
                q4 q4Var = (q4) y0Var.i(m2.f6330o);
                q2.f fVar2 = q2.g.P0;
                fVar2.getClass();
                di5.a aVar = q2.f.f332387b;
                di5.q qVarA = o2.f0.a(modifier);
                int i26 = ((((i17 << 3) & 112) << 9) & 7168) | 6;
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
                ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, Integer.valueOf((i26 >> 3) & 112));
                y0Var.U(2058660585);
                y0Var.U(-1163856341);
                if (((i26 >> 9) & 14 & 11) == 2 && y0Var.v()) {
                    y0Var.O();
                } else {
                    y65.n0.b(viewModel, null, 0, onDetailClick, onPeopleDetailClick, y0Var, 8 | ((i16 << 3) & 7168) | ((i16 << 9) & 57344), 6);
                }
                y0Var.o(false);
                y0Var.o(false);
                y0Var.o(true);
                y0Var.o(false);
                y0Var.o(false);
            }
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new n(modifier, onPeopleDetailClick, onDetailClick, viewModel, i16);
        }
    }

    public static final void i(n0 viewModel, j1.o oVar, int i16) {
        oh5.l lVar;
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        y0 y0Var = (y0) oVar;
        y0Var.V(888542173);
        Object obj = e1.f275590a;
        d5 d5VarJ3 = viewModel.J3(y0Var, 8);
        y0Var.U(-758744979);
        d5 d5VarA = r1.c.a(viewModel.f442188m, 0, y0Var, 56);
        y0Var.o(false);
        d5 d5VarI3 = viewModel.I3(y0Var, 8);
        Object value = d5VarJ3.getValue();
        kotlin.jvm.internal.o.d(value);
        int iOrdinal = ((y65.d) value).ordinal();
        if (iOrdinal == 0) {
            String strJ = a3.j(R.string.fzc);
            kotlin.jvm.internal.o.f(strJ, "<get-str>(...)");
            String str = String.format(strJ, Arrays.copyOf(new Object[]{d5VarA.getValue()}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            lVar = new oh5.l(a3.j(R.string.fzb), str);
        } else if (iOrdinal == 1) {
            String strJ2 = a3.j(R.string.fzg);
            kotlin.jvm.internal.o.f(strJ2, "<get-str>(...)");
            String str2 = String.format(strJ2, Arrays.copyOf(new Object[]{d5VarA.getValue()}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            lVar = new oh5.l(a3.j(R.string.fzf), str2);
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            String strJ3 = a3.j(R.string.fze);
            kotlin.jvm.internal.o.f(strJ3, "<get-str>(...)");
            String str3 = String.format(strJ3, Arrays.copyOf(new Object[]{d5VarA.getValue()}, 1));
            kotlin.jvm.internal.o.f(str3, "format(...)");
            lVar = new oh5.l(a3.j(R.string.fzd), str3);
        }
        String str4 = (String) lVar.f319907d;
        String str5 = (String) lVar.f319908e;
        kotlin.jvm.internal.o.d(str4);
        Object value2 = d5VarI3.getValue();
        kotlin.jvm.internal.o.f(value2, "<get-value>(...)");
        int i17 = v1.t.f377779a1;
        float f16 = 8;
        float f17 = 2 * f16;
        y65.n0.g(str4, (String) value2, str5, a2.i(v1.p.f377778d, ((float) 1.5d) * f16, f17, 0.0f, f17, 4, null), y0Var, 0);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new o(viewModel, i16);
        }
    }
}
