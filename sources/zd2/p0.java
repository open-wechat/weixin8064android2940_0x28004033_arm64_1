package zd2;

import java.util.Iterator;
import java.util.List;
import wq4.tf1;

/* loaded from: classes.dex */
public final class p0 {
    public p0(kotlin.jvm.internal.i iVar) {
    }

    public final String a(List list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb6.append("[" + ah0.b0.g((tf1) it.next()) + ']');
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final void b(List list, String prefix) {
        kotlin.jvm.internal.o.g(prefix, "prefix");
        com.tencent.mm.sdk.platformtools.m2.j("BadgeInfoList", prefix + ':' + a(list), null);
    }

    public final void c(List list, List list2) {
        int size;
        int i16;
        if (list2 != null) {
            try {
                size = list2.size();
            } catch (Exception e16) {
                j42.c.a(e16, "printNewBadgeList");
                return;
            }
        } else {
            size = 0;
        }
        if (size != (list != null ? list.size() : 0)) {
            b(list2, "printNewBadgeList");
            return;
        }
        if (list2 == null || list == null) {
            return;
        }
        for (0; i16 < size; i16 + 1) {
            i16 = (((tf1) list2.get(i16)).getInteger(0) == ((tf1) list.get(i16)).getInteger(0) && ((tf1) list2.get(i16)).getInteger(2) == ((tf1) list.get(i16)).getInteger(2)) ? i16 + 1 : 0;
            b(list2, "printNewBadgeList");
            return;
        }
    }
}
