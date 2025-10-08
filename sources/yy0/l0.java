package yy0;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public abstract class l0 {

    /* renamed from: a */
    public static final ConcurrentHashMap f440436a = new ConcurrentHashMap();

    public static final k0 a(int i16, String str, HashMap map, boolean z16) {
        nh5.a.g(null, (x8.K0(str) || map == null) ? false : true);
        int iHashCode = str.hashCode();
        ConcurrentHashMap concurrentHashMap = f440436a;
        k0 k0Var = (k0) concurrentHashMap.get(Integer.valueOf(iHashCode));
        if (k0Var == null) {
            k0 k0Var2 = new k0(str, z16);
            if (z16) {
                if (!k0Var2.w("", str, "", rg0.j1.b().h(), vn.w0.g(true), map, true)) {
                    throw new nt0.c(1);
                }
            } else if (!k0Var2.x(str, map, true, false)) {
                throw new nt0.c(1);
            }
            concurrentHashMap.put(Integer.valueOf(iHashCode), k0Var2);
            k0Var = k0Var2;
        } else {
            nh5.a.g(null, z16 == k0Var.f440429i);
            long jN = k0Var.n();
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                for (String str2 : ((xu4.c0) it.next()).a()) {
                    try {
                        k0Var.i(null, str2);
                    } catch (Exception e16) {
                        nh5.a.g("CreateTable failed:[" + str2 + "][" + e16.getMessage() + "]", false);
                    }
                }
            }
            k0Var.h(jN);
        }
        k0Var.f440431k.put(i16, true);
        return k0Var;
    }
}
