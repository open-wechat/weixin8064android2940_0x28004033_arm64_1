package yh4;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.n0;

/* loaded from: classes9.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f436969a;

    /* renamed from: b, reason: collision with root package name */
    public final String f436970b;

    public g(JSONObject json) throws UnsupportedEncodingException {
        String str;
        String strDecode;
        String strD;
        kotlin.jvm.internal.o.g(json, "json");
        String strOptString = json.optString("extReqParams");
        String strOptString2 = json.optString("extParams");
        str = "";
        kotlin.jvm.internal.o.d(strOptString2);
        try {
            strDecode = URLDecoder.decode(strOptString2, rv.f32703b);
            kotlin.jvm.internal.o.d(strDecode);
        } catch (Exception e16) {
            m2.e("FTSWebSearchPreGetData", "safeUrlDecode error: ".concat(strOptString2), e16);
            strDecode = "";
        }
        if (strDecode.length() > 0) {
            JSONObject jSONObjectF = ii4.a.f(strDecode);
            Object obj = null;
            String strOptString3 = jSONObjectF != null ? jSONObjectF.optString("parentSearchID", "") : null;
            str = strOptString3 != null ? strOptString3 : "";
            JSONArray jSONArrayOptJSONArray = jSONObjectF != null ? jSONObjectF.optJSONArray("crossExtReqParams") : null;
            kotlin.jvm.internal.o.d(strOptString);
            JSONArray jSONArrayE = ii4.a.e(strOptString);
            List<JSONObject> listT0 = jSONArrayOptJSONArray != null ? n0.T0(ii4.a.g(jSONArrayOptJSONArray)) : new ArrayList();
            if (jSONArrayE != null) {
                Iterator it = ii4.a.g(jSONArrayE).iterator();
                while (it.hasNext()) {
                    listT0.add((JSONObject) it.next());
                }
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList arrayList = new ArrayList();
            for (JSONObject jSONObject : listT0) {
                String strOptString4 = jSONObject.optString("key");
                kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
                if (linkedHashSet.add(strOptString4)) {
                    arrayList.add(jSONObject);
                }
            }
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next = it5.next();
                if (kotlin.jvm.internal.o.b(((JSONObject) next).optString("key"), "parentSearchID")) {
                    obj = next;
                    break;
                }
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            if (jSONObject2 != null && (strD = ii4.a.d(jSONObject2, "textValue")) != null) {
                str = strD;
            }
            if (!arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    jSONArray.put((JSONObject) it6.next());
                }
                strOptString = jSONArray.toString();
                kotlin.jvm.internal.o.d(strOptString);
            }
            this.f436969a = strOptString;
        } else {
            kotlin.jvm.internal.o.d(strOptString);
            this.f436969a = strOptString;
        }
        this.f436970b = str;
    }
}
