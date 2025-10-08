package z33;

import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.magicbrush.i5;
import com.tencent.mm.plugin.magicbrush.v3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import j23.k0;
import j23.p;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import rg0.j1;
import rg0.m;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f441380a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f441381b = new HashMap();

    static {
        m2.j("MicroMsg.MagicBrushStorageFactory", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    public final p a(String bizName, String str) {
        o.g(bizName, "bizName");
        i5 i5Var = (i5) ((v3) n0.c(v3.class));
        if (i5Var.f139288d == 0) {
            i5Var.f139288d = a3.q() ? j1.b().h() : m.i();
        }
        int i16 = i5Var.f139288d;
        if (i16 == 0) {
            m2.e("MicroMsg.MagicBrushStorageFactory", "getOrCreateBizStorage uin invalid bizName:%s", bizName);
            return null;
        }
        Set set = k0.f276226a;
        if (!k0.f276228c.contains(bizName) || str == null) {
            return b(bizName, i16);
        }
        List list = (List) f441381b.get(bizName);
        if (list == null || !list.contains(str)) {
            return null;
        }
        return b(str, i16);
    }

    public final p b(String bizName, int i16) {
        Map map = e.f441386c;
        o.g(bizName, "bizName");
        String str = i16 + '-' + bizName;
        Map map2 = e.f441386c;
        synchronized (map2) {
            if (!((LinkedHashMap) map2).keySet().contains(str)) {
                map2.put(str, new e(i16, bizName, "MagicBrushMMKVStorage#" + bizName + '#'));
            }
        }
        Object obj = ((LinkedHashMap) map2).get(str);
        o.d(obj);
        return (e) obj;
    }
}
