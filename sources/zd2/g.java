package zd2;

import java.util.Iterator;
import java.util.Map;
import x52.nl;

/* loaded from: classes3.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String liveId) {
        boolean z16;
        kotlin.jvm.internal.o.g(liveId, "liveId");
        Iterator it = w.f444277v.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            if (wk5.n0.A((CharSequence) ((Map.Entry) it.next()).getKey(), liveId, false, 2, null)) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            nl nlVar = nl.f420402a;
            if (((Number) ((o32.g) ((oh5.n) nl.f420484k1).getValue()).p()).intValue() == 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(String liveId_adId) {
        kotlin.jvm.internal.o.g(liveId_adId, "liveId_adId");
        Boolean bool = (Boolean) w.f444277v.get(liveId_adId);
        if (!(bool == null ? false : bool.booleanValue())) {
            return false;
        }
        nl nlVar = nl.f420402a;
        return ((Number) ((o32.g) ((oh5.n) nl.f420484k1).getValue()).p()).intValue() == 0;
    }
}
