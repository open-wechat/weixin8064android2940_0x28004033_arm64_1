package zx;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.json.JSONObject;
import ox.b2;

/* loaded from: classes.dex */
public final class a {
    public a(i iVar) {
    }

    public final JSONObject a(JSONObject paramsObject, int i16) {
        kotlin.jvm.internal.o.g(paramsObject, "paramsObject");
        String strOptString = paramsObject.optString(oa.b.METHOD);
        if (!kotlin.jvm.internal.o.b(strOptString, "isActionAvailable")) {
            if (!kotlin.jvm.internal.o.b(strOptString, "getAllSupportAction")) {
                m2.s("MicroMsg.CheckActionEcsActionHandler", "unSupport check method: " + strOptString, null);
                return null;
            }
            Map mapAa = ((nx.u0) ((b2) bv4.n0.c(b2.class))).aa(i16);
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : mapAa.entrySet()) {
                jSONObject.put((String) entry.getKey(), ((Number) entry.getValue()).intValue());
            }
            return jSONObject;
        }
        String strOptString2 = paramsObject.optString("actionName");
        int iOptInt = paramsObject.optInt("actionVersion", Integer.MAX_VALUE);
        Integer num = (Integer) ((nx.u0) ((b2) bv4.n0.c(b2.class))).aa(i16).get(strOptString2);
        if (num == null) {
            return b.f447808c;
        }
        if (iOptInt <= num.intValue()) {
            return b.f447807b;
        }
        m2.j("MicroMsg.CheckActionEcsActionHandler", "unSupport action version: " + strOptString2 + '/' + iOptInt, null);
        return b.f447808c;
    }
}
