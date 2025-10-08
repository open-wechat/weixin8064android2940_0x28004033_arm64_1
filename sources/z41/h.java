package z41;

import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes8.dex */
public final class h {
    public h(kotlin.jvm.internal.i iVar) {
    }

    public final i a(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        ReentrantLock reentrantLock = i.f441882c;
        reentrantLock.lock();
        try {
            return (i) ((LinkedHashMap) i.f441883d).get(appId);
        } finally {
            reentrantLock.unlock();
        }
    }
}
