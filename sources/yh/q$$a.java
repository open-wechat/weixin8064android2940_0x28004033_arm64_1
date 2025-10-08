package yh;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class q$$a implements o0.a {
    @Override // o0.a
    public final Object apply(Object obj) {
        List list = (List) obj;
        double dDoubleValue = 0.0d;
        if (list.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dDoubleValue += ((Double) it.next()).doubleValue();
        }
        return Double.valueOf(dDoubleValue / list.size());
    }
}
