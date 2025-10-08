package yq1;

import java.util.HashMap;
import java.util.Map;
import ym5.l;

/* loaded from: classes12.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public String f438679a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f438680b = new HashMap();

    public void a(String str, Object obj) {
        if (l.e(str) || obj == null) {
            return;
        }
        ((HashMap) this.f438680b).put(str, obj);
    }

    public void b(Map map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        ((HashMap) this.f438680b).putAll(map);
    }
}
