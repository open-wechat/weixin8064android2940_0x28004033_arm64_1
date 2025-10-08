package yc2;

import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastPageOutStruct;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class z0 {

    /* renamed from: a */
    public static final z0 f434729a = new z0();

    /* renamed from: b */
    public static final ConcurrentHashMap f434730b = new ConcurrentHashMap();

    public static void a(z0 z0Var, String hashCode, JSONObject jSONObject, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            jSONObject = null;
        }
        synchronized (z0Var) {
            kotlin.jvm.internal.o.g(hashCode, "hashCode");
            y0 y0Var = (y0) f434730b.get(hashCode);
            if (y0Var != null) {
                if (jSONObject != null) {
                    y0Var.f434702d = jSONObject;
                } else {
                    String str = y0Var.f434700b.f53717l;
                    if (!(str == null || str.length() == 0)) {
                        try {
                            String str2 = y0Var.f434700b.f53717l;
                            kotlin.jvm.internal.o.f(str2, "getPg_udf_kv(...)");
                            y0Var.f434702d = new JSONObject(wk5.i0.r(str2, ";", ",", false));
                        } catch (Throwable th6) {
                            com.tencent.mm.sdk.platformtools.m2.n("LiveExposeTimeReporter", th6, "onDispose", new Object[0]);
                        }
                    }
                }
                FinderBroadcastPageOutStruct finderBroadcastPageOutStruct = new FinderBroadcastPageOutStruct();
                finderBroadcastPageOutStruct.r(y0Var.f434700b.f53710e);
                finderBroadcastPageOutStruct.p(y0Var.f434700b.f53719n);
                finderBroadcastPageOutStruct.q(y0Var.f434700b.f53714i);
                JSONObject jSONObject2 = y0Var.f434702d;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                jSONObject2.put("staytime", kc.c() - y0Var.f434701c);
                String string = jSONObject2.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                finderBroadcastPageOutStruct.s(wk5.i0.r(string, ",", ";", false));
                com.tencent.mm.sdk.platformtools.m2.j("LiveExposeTimeReporter", "onDispose " + y0Var + ", extra:" + jSONObject + ", struct:" + finderBroadcastPageOutStruct.n(), null);
                finderBroadcastPageOutStruct.k();
                f434730b.remove(hashCode);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("LiveExposeTimeReporter", "hashCode " + hashCode + " has been disposed", null);
            }
        }
    }

    public final synchronized void b(y0 pageInfo) {
        kotlin.jvm.internal.o.g(pageInfo, "pageInfo");
        ConcurrentHashMap concurrentHashMap = f434730b;
        if (concurrentHashMap.containsKey(pageInfo.f434699a)) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveExposeTimeReporter", "same page " + pageInfo.f434699a + ", return", null);
            return;
        }
        pageInfo.f434701c = kc.c();
        com.tencent.mm.sdk.platformtools.m2.j("LiveExposeTimeReporter", "onExpose " + pageInfo, null);
        concurrentHashMap.put(pageInfo.f434699a, pageInfo);
        pageInfo.f434700b.k();
    }
}
