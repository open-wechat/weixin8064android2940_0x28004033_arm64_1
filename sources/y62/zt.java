package y62;

import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zt {
    public zt(kotlin.jvm.internal.i iVar) {
    }

    public final void a(int i16, Map map) {
        Set<Map.Entry> setEntrySet;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("LiveShopMsgDataController", "[report] json: " + jSONObject, null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.f434347c2, strR, 0L, null, null, null, null, null, 252, null);
    }
}
