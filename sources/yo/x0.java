package yo;

import android.util.Pair;
import com.tencent.mm.storage.v7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class x0 {
    public final ArrayList a(String str) {
        boolean z16 = true;
        ArrayList<Pair> arrayListI = r0.f438043a.i(str, true);
        if (arrayListI != null && !arrayListI.isEmpty()) {
            z16 = false;
        }
        if (z16) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : arrayListI) {
            Object second = pair.second;
            kotlin.jvm.internal.o.f(second, "second");
            if (b((ArrayList) second)) {
                Object first = pair.first;
                kotlin.jvm.internal.o.f(first, "first");
                Object second2 = pair.second;
                kotlin.jvm.internal.o.f(second2, "second");
                arrayList.add(new v0((String) first, (List) second2));
            }
        }
        return arrayList;
    }

    public final boolean b(ArrayList arrayList) {
        boolean z16;
        Iterator it = arrayList.iterator();
        do {
            z16 = false;
            if (!it.hasNext()) {
                return false;
            }
            if (v7.f183842a.e(String.valueOf(((Number) it.next()).intValue()), o.f438024b).isEmpty()) {
                z16 = true;
            }
        } while (z16);
        return true;
    }
}
