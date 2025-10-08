package zc1;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f443474a = new t0.b();

    public void a() {
        synchronized (this.f443474a) {
            Iterator it = ((t0.b) this.f443474a).values().iterator();
            while (it.hasNext()) {
                ((Set) it.next()).clear();
            }
            ((t0.n) this.f443474a).clear();
        }
    }

    public final Set b(Object obj, boolean z16) {
        Set hashSet;
        synchronized (this.f443474a) {
            hashSet = (Set) ((t0.n) this.f443474a).getOrDefault(obj, null);
            if (hashSet == null && z16) {
                hashSet = new HashSet();
                ((t0.n) this.f443474a).put(obj, hashSet);
            }
        }
        return hashSet;
    }

    public Set c(Object obj) {
        HashSet hashSet;
        if (obj == null) {
            return null;
        }
        Set setB = b(obj, false);
        if (setB == null) {
            return Collections.emptySet();
        }
        synchronized (setB) {
            hashSet = new HashSet(setB);
        }
        return hashSet;
    }

    public boolean d(Object obj, Object obj2) {
        boolean zAdd;
        if (obj == null || obj2 == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return false;
        }
        Set setB = b(obj, true);
        synchronized (setB) {
            zAdd = setB.add(obj2);
        }
        return zAdd;
    }

    public boolean e(Object obj, Object obj2) {
        Set setB;
        boolean zRemove;
        if (obj2 == null || (setB = b(obj, false)) == null) {
            return false;
        }
        synchronized (setB) {
            zRemove = setB.remove(obj2);
        }
        return zRemove;
    }

    public Set f(Object obj) {
        Set set;
        if (obj == null) {
            return null;
        }
        synchronized (this.f443474a) {
            set = (Set) ((t0.n) this.f443474a).remove(obj);
        }
        return set;
    }
}
