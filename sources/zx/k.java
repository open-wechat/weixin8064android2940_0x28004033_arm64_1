package zx;

import android.content.Context;
import et1.i;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ox.y1;
import urgen.ur_E2DE.UR_0D25;

/* loaded from: classes7.dex */
public final class k implements n {
    @Override // zx.n
    public e a() {
        e eVar = f.f447813a;
        return f.f447827o;
    }

    @Override // zx.n
    public void c(int i16, Context context, JSONObject data, y1 callback, JSONObject jSONObject) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        data.toString();
        int i17 = et1.c.f223812d;
        et1.a aVar = (et1.a) UR_0D25.UR_1332();
        if (aVar == null) {
            callback.a();
            return;
        }
        JSONArray jSONArrayOptJSONArray = data.optJSONArray("keys");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray == null) {
            callback.a();
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        int i18 = 0;
        while (true) {
            if (i18 >= length) {
                break;
            }
            String strOptString = jSONArrayOptJSONArray.optString(i18);
            if (strOptString != null) {
                if (strOptString.length() > 0) {
                    arrayList.add(strOptString);
                }
            }
            i18++;
        }
        if (arrayList.isEmpty()) {
            callback.a();
            return;
        }
        String[] keys = (String[]) arrayList.toArray(new String[0]);
        kotlin.jvm.internal.o.g(keys, "keys");
        byte[][] bArrUR_7E4B = UR_0D25.UR_7E4B(((et1.c) aVar).getCppPointer(), keys);
        int length2 = bArrUR_7E4B.length;
        u.b[] bVarArr = new u.b[length2];
        for (int i19 = 0; i19 < length2; i19++) {
            bVarArr[i19] = new u.b();
        }
        for (int i26 = 0; i26 < length2; i26++) {
            i.b(bArrUR_7E4B[i26], bVarArr[i26]);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i27 = 0; i27 < length2; i27++) {
            u.b bVar = bVarArr[i27];
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("key", bVar.f368534t2[1] ? bVar.f368531q2 : "");
            jSONObject2.put("data", bVar.getData());
            jSONObject2.put("time", bVar.f368533s2);
            arrayList2.add(jSONObject2);
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("kvData", arrayList2);
        arrayList2.size();
        callback.c(jSONObject3);
    }

    @Override // zx.n
    public boolean e() {
        return false;
    }
}
