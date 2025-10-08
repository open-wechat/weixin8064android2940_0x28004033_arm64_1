package zi2;

import com.tencent.mm.sdk.platformtools.x8;
import wk5.i0;
import wq4.v72;

/* loaded from: classes12.dex */
public abstract class m {
    public static final int a(v72 v72Var) {
        kotlin.jvm.internal.o.g(v72Var, "<this>");
        if (i0.n(v72Var.getString(3), "h266", true)) {
            return 3;
        }
        return i0.n(v72Var.getString(3), "h265", true) ? 2 : 1;
    }

    public static final String b(v72 v72Var) {
        kotlin.jvm.internal.o.g(v72Var, "<this>");
        StringBuilder sb6 = new StringBuilder("Spec[");
        sb6.append(v72Var.getString(0));
        sb6.append(' ');
        sb6.append(kotlin.jvm.internal.o.b(v72Var.getString(3), "h266") ? "6" : kotlin.jvm.internal.o.b(v72Var.getString(3), "h264") ? "4" : "5");
        sb6.append("  ");
        sb6.append(x8.e0(v72Var.getInteger(1)));
        sb6.append(' ');
        sb6.append(v72Var.getInteger(2));
        sb6.append("  ");
        sb6.append(v72Var.getInteger(13));
        sb6.append(']');
        return sb6.toString();
    }

    public static final String c(v72 v72Var) {
        kotlin.jvm.internal.o.g(v72Var, "<this>");
        return "Spec[" + v72Var.getString(0) + ' ' + v72Var.getString(3) + ' ' + x8.e0(v72Var.getInteger(1)) + ' ' + v72Var.getInteger(2) + ' ' + v72Var.getInteger(6) + ' ' + v72Var.getInteger(7) + ' ' + v72Var.getInteger(13) + ']';
    }
}
