package zd2;

import java.util.LinkedList;
import wq4.zs5;

/* loaded from: classes.dex */
public final class s5 {
    public s5(kotlin.jvm.internal.i iVar) {
    }

    public final String a(LinkedList showBoxItems) {
        kotlin.jvm.internal.o.g(showBoxItems, "showBoxItems");
        if (showBoxItems.isEmpty()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        for (Object obj : showBoxItems) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sb6.append("[index:" + i16 + ',');
            StringBuilder sb7 = new StringBuilder();
            sb7.append(ah0.b0.g((zs5) obj));
            sb7.append(']');
            sb6.append(sb7.toString());
            i16 = i17;
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
