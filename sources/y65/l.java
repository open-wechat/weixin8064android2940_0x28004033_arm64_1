package y65;

import android.content.Context;
import androidx.compose.ui.platform.e3;
import androidx.compose.ui.platform.f3;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.q4;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import j1.e4;
import j1.h4;
import j1.h5;
import j1.k3;
import java.util.ArrayList;
import z0.a2;

/* loaded from: classes12.dex */
public abstract class l {
    public static final void a(v1.t modifier, int i16, ArrayList data, di5.l onDetailClick, j1.o oVar, int i17) {
        kotlin.jvm.internal.o.g(modifier, "modifier");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(onDetailClick, "onDetailClick");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-405252879);
        Object obj = j1.e1.f275590a;
        int i18 = i17 & 14;
        y0Var.U(-483455358);
        z0.p pVar = z0.p.f440844a;
        z0.l lVar = z0.p.f440847d;
        int i19 = v1.d.f377760a;
        int i26 = i18 >> 3;
        o2.s0 s0VarA = z0.j0.a(lVar, v1.a.f377758k, y0Var, (i26 & 112) | (i26 & 14));
        y0Var.U(-1323940314);
        i3.f fVar = (i3.f) y0Var.i(m2.f6320e);
        i3.s sVar = (i3.s) y0Var.i(m2.f6326k);
        q4 q4Var = (q4) y0Var.i(m2.f6330o);
        q2.f fVar2 = q2.g.P0;
        fVar2.getClass();
        di5.a aVar = q2.f.f332387b;
        di5.q qVarA = o2.f0.a(modifier);
        int i27 = ((((i18 << 3) & 112) << 9) & 7168) | 6;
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
        ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, Integer.valueOf((i27 >> 3) & 112));
        y0Var.U(2058660585);
        y0Var.U(-1163856341);
        if (((i27 >> 9) & 14 & 11) == 2 && y0Var.v()) {
            y0Var.O();
        } else {
            n0.b(null, data, i16, onDetailClick, null, y0Var, ((i17 << 3) & y61.h.CTRL_INDEX) | 64 | (i17 & 7168), 17);
        }
        y0Var.o(false);
        y0Var.o(false);
        y0Var.o(true);
        y0Var.o(false);
        y0Var.o(false);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new h(modifier, i16, data, onDetailClick, i17);
        }
    }

    public static final void b(String imagePath, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(imagePath, "imagePath");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-325852159);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(imagePath) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            int i18 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            int i19 = yo.o.f438023a ? R.color.f35330a : R.color.f35353u;
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            float f16 = 8;
            v1.t tVarI = a2.i(z0.a3.g(z0.a3.f(w0.b.c(pVar, ct0.a.b(i19, context), null, 2, null), 0.0f, 1, null), 17 * f16), 0.0f, 3 * f16, 0.0f, 0.0f, 13, null);
            y0Var.U(733328855);
            int i26 = v1.d.f377760a;
            o2.s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var, 0);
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
            h5.a(y0Var, s0VarC, q2.f.f332390e);
            fVar2.getClass();
            h5.a(y0Var, fVar, q2.f.f332389d);
            fVar2.getClass();
            h5.a(y0Var, sVar, q2.f.f332391f);
            fVar2.getClass();
            h5.a(y0Var, q4Var, q2.f.f332392g);
            y0Var.n();
            ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-2137368960);
            v1.t tVarA = x1.d.a(z0.a3.h(pVar, 10 * f16), e1.f.a(1 * f16));
            v1.d dVar = v1.a.f377749b;
            kotlin.jvm.internal.o.g(tVarA, "<this>");
            boolean z16 = f3.f6243a;
            n0.c(tVarA.p(new z0.q(dVar, false, e3.f6234d)), imagePath, null, null, y0Var, (i17 << 3) & 112, 12);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new i(imagePath, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c(di5.a r29, j1.o r30, int r31) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y65.l.c(di5.a, j1.o, int):void");
    }
}
