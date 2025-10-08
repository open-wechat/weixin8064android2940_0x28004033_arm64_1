package ye0;

import af0.c;
import com.tencent.mm.ipcinvoker.b0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f435040a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f435041b = new HashMap();

    public static void a(String str) {
        Set<b> set;
        if (str == null || str.length() == 0) {
            return;
        }
        Map map = f435041b;
        synchronized (map) {
            set = (Set) ((HashMap) map).remove(str);
        }
        if (set == null) {
            return;
        }
        c.b("IPC.ObjectRecycler", "recycleAll(%s)", str);
        synchronized (set) {
            for (b bVar : set) {
                c.b("IPC.ObjectRecycler", "recycle(%s)", Integer.valueOf(bVar.hashCode()));
                ((b0) bVar).e();
            }
            set.clear();
        }
    }
}
