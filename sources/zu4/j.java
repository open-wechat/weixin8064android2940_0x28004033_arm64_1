package zu4;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.p3;
import com.tencent.wcdb.core.Database;
import java.util.Comparator;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class j implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p((String) obj2);
        long jF0 = Database.DictDefaultMatchValue;
        Long lValueOf = Long.valueOf(p3VarP != null ? p3VarP.F0() : Long.MAX_VALUE);
        p3 p3VarP2 = ((u1) ((i3) j1.s(i3.class))).ga().p((String) obj);
        if (p3VarP2 != null) {
            jF0 = p3VarP2.F0();
        }
        return rh5.a.b(lValueOf, Long.valueOf(jF0));
    }
}
