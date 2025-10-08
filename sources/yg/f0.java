package yg;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class f0 implements Comparator {
    public f0(c1 c1Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Map.Entry entry = (Map.Entry) obj2;
        Iterator it = ((List) ((Map.Entry) obj).getValue()).iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += ((Long) ((f) ((o2) ((f4.d) it.next()).f225779b).f436476c).f436367g.f436542a).longValue();
        }
        Iterator it5 = ((List) entry.getValue()).iterator();
        long jLongValue2 = 0;
        while (it5.hasNext()) {
            jLongValue2 += ((Long) ((f) ((o2) ((f4.d) it5.next()).f225779b).f436476c).f436367g.f436542a).longValue();
        }
        long j16 = jLongValue - jLongValue2;
        if (j16 == 0) {
            return 0;
        }
        return j16 > 0 ? -1 : 1;
    }
}
