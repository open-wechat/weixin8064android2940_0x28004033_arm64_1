package yh;

import java.util.Comparator;
import yg.d3;
import yg.o2;

/* loaded from: classes11.dex */
public final /* synthetic */ class n$$b implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        d3 d3Var;
        o2 o2Var = (o2) obj;
        o2 o2Var2 = (o2) obj2;
        d3 d3Var2 = o2Var.f436476c;
        if (d3Var2 != null && (d3Var = o2Var2.f436476c) != null) {
            long jLongValue = ((Long) ((yg.f) d3Var2).f436367g.f436542a).longValue() - ((Long) ((yg.f) d3Var).f436367g.f436542a).longValue();
            if (jLongValue == 0) {
                return 0;
            }
            return jLongValue > 0 ? -1 : 1;
        }
        vi.j.f("Matrix.battery.listener", "delta should not be null: " + o2Var + " vs " + o2Var2, new Object[0]);
        return 0;
    }
}
