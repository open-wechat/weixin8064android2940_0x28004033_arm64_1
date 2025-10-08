package y65;

import j1.e4;
import j1.k3;
import w0.q1;
import z0.a3;

/* loaded from: classes12.dex */
public abstract class g {
    public static final void a(d2.c painter, v1.t modifier, String str, j1.o oVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(painter, "painter");
        kotlin.jvm.internal.o.g(modifier, "modifier");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1959201981);
        String str2 = (i17 & 4) != 0 ? null : str;
        Object obj = j1.e1.f275590a;
        int i18 = o2.p.f316027a;
        o2.p pVar = o2.o.f316019a;
        int i19 = v1.d.f377760a;
        q1.a(painter, str2, modifier, v1.a.f377751d, pVar, 0.0f, null, y0Var, ((i16 >> 3) & 112) | 27656 | ((i16 << 3) & y61.h.CTRL_INDEX), 96);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new e(painter, modifier, str2, i16, i17);
        }
    }

    public static final void b(d2.c painter, float f16, float f17, String str, j1.o oVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(painter, "painter");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1010960939);
        if ((i17 & 8) != 0) {
            str = null;
        }
        Object obj = j1.e1.f275590a;
        int i18 = v1.t.f377779a1;
        a(painter, a3.i(v1.p.f377778d, f16, f17), str, y0Var, ((i16 >> 3) & y61.h.CTRL_INDEX) | 8, 0);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new f(painter, f16, f17, str, i16, i17);
        }
    }
}
