package zd2;

import wq4.hh1;
import wq4.l00;

/* loaded from: classes3.dex */
public final class h0 {
    public h0(kotlin.jvm.internal.i iVar) {
    }

    public final String a(l00 l00Var) {
        kotlin.jvm.internal.o.g(l00Var, "<this>");
        return "url: " + l00Var.getString(0) + " duration: " + l00Var.getLong(2) + " md5: " + l00Var.getString(1);
    }

    public final String b(hh1 hh1Var) {
        kotlin.jvm.internal.o.g(hh1Var, "<this>");
        StringBuilder sb6 = new StringBuilder("cheer_button_url: ");
        sb6.append(hh1Var.getString(1));
        sb6.append(" enable: ");
        sb6.append(hh1Var.getBoolean(2));
        sb6.append(" landscape_resource: ");
        l00 l00Var = (l00) hh1Var.getCustom(3);
        sb6.append(l00Var != null ? a(l00Var) : null);
        sb6.append(" resource: ");
        l00 l00Var2 = (l00) hh1Var.getCustom(4);
        sb6.append(l00Var2 != null ? a(l00Var2) : null);
        sb6.append(" resource_id: ");
        sb6.append(hh1Var.getLong(6));
        sb6.append(" total_duration: ");
        sb6.append(hh1Var.getLong(7));
        sb6.append(" color: ");
        sb6.append(hh1Var.getList(5));
        return sb6.toString();
    }
}
