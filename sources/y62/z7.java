package y62;

import wq4.fp1;

/* loaded from: classes2.dex */
public final class z7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final z7 f432309d = new z7();

    public z7() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        fp1 it = (fp1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(it.getString(2));
        sb6.append(" port:");
        wq4.g7 g7Var = (wq4.g7) it.getCustom(1);
        sb6.append(g7Var != null ? g7Var.getString(0) : null);
        sb6.append(", duration");
        wq4.g7 g7Var2 = (wq4.g7) it.getCustom(1);
        sb6.append(g7Var2 != null ? Integer.valueOf(g7Var2.getInteger(1)) : null);
        sb6.append(", land:");
        wq4.g7 g7Var3 = (wq4.g7) it.getCustom(0);
        sb6.append(g7Var3 != null ? g7Var3.getString(0) : null);
        sb6.append(", duration:");
        wq4.g7 g7Var4 = (wq4.g7) it.getCustom(0);
        sb6.append(g7Var4 != null ? Integer.valueOf(g7Var4.getInteger(1)) : null);
        return sb6.toString();
    }
}
