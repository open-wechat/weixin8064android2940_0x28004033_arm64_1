package z65;

import j1.e1;
import j1.e4;
import j1.k3;
import j1.y0;
import java.util.ArrayList;
import s65.s1;

/* loaded from: classes12.dex */
public abstract class t {
    public static final void a(di5.a onBackClick, String headerPath, int i16, ArrayList data, di5.l onDetailClick, j1.o oVar, int i17) {
        kotlin.jvm.internal.o.g(onBackClick, "onBackClick");
        kotlin.jvm.internal.o.g(headerPath, "headerPath");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(onDetailClick, "onDetailClick");
        y0 y0Var = (y0) oVar;
        y0Var.V(954750360);
        Object obj = e1.f275590a;
        s1.a(q1.i.b(y0Var, -427032249, true, new r(onBackClick, headerPath, i16, data, onDetailClick)), y0Var, 6);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new s(onBackClick, headerPath, i16, data, onDetailClick, i17);
        }
    }
}
