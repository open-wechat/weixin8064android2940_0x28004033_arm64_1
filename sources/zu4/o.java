package zu4;

import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import java.lang.reflect.InvocationTargetException;
import nt0.g9;
import nt0.w1;

/* loaded from: classes7.dex */
public abstract class o {
    public static final int a(i8 i8Var) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(i8Var, "<this>");
        if (!i8Var.n2()) {
            return 0;
        }
        qn4.c cVar = new qn4.c();
        String strJ = i8Var.j();
        if (strJ == null) {
            strJ = "";
        }
        cVar.fromXml(strJ, true);
        bn4.b bVarM = cVar.m();
        if (bVarM != null) {
            return bVarM.getInteger(bVarM.f437858d + 6);
        }
        return 0;
    }

    public static final String b(i8 i8Var) {
        kotlin.jvm.internal.o.g(i8Var, "<this>");
        if (i8Var.J0() != 1 && !d3.E4(i8Var.V0())) {
            return w1.s();
        }
        return i8Var.V0();
    }

    public static final String c(i8 i8Var) {
        kotlin.jvm.internal.o.g(i8Var, "<this>");
        return i8Var.J0() == 1 ? w1.s() : d3.E4(i8Var.V0()) ? g9.s(i8Var.j()) : i8Var.V0();
    }

    public static final int d(i8 i8Var) {
        kotlin.jvm.internal.o.g(i8Var, "<this>");
        return i8Var.getType() & 65535;
    }

    public static final String e(i8 i8Var) {
        kotlin.jvm.internal.o.g(i8Var, "<this>");
        if (f(i8Var)) {
            String strS = w1.s();
            kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
            return strS;
        }
        String strY1 = i8Var.Y1();
        if (strY1 != null) {
            return strY1;
        }
        String strV0 = i8Var.V0();
        kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
        return strV0;
    }

    public static final boolean f(i8 i8Var) {
        kotlin.jvm.internal.o.g(i8Var, "<this>");
        return i8Var.J0() == 1;
    }
}
