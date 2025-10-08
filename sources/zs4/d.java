package zs4;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class d {
    public d(i iVar) {
    }

    public final Object a(String key) {
        o.g(key, "key");
        ConcurrentHashMap concurrentHashMap = e.f447318b;
        Object obj = concurrentHashMap.get(key);
        if (obj == null) {
            obj = null;
        }
        if (obj != null) {
            concurrentHashMap.remove(key);
        }
        return obj;
    }
}
