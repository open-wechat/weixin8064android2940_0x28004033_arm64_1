package yz2;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.e;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f440682a;

    public c(d dVar) {
        this.f440682a = dVar;
    }

    @Override // gj4.e
    public void c(String str, String str2, Map map) throws JSONException, NumberFormatException {
        d dVar = this.f440682a;
        if (dVar.f440686c.containsKey(Integer.valueOf(str))) {
            dVar.getClass();
            int i16 = Integer.parseInt(str);
            qc.c cVar = (qc.c) dVar.f440686c.get(Integer.valueOf(i16));
            if (cVar != null) {
                HashMap map2 = map != null ? new HashMap(map) : new HashMap();
                map2.put("err_msg", str2);
                JSONObject jSONObject = new JSONObject();
                try {
                    if (str2.contains("fail")) {
                        jSONObject.put("result", false);
                        jSONObject.put("errMsg", str2);
                    } else {
                        jSONObject.put("result", true);
                        jSONObject.put("errMsg", "");
                    }
                    jSONObject.put("data", new JSONObject(map2));
                } catch (JSONException e16) {
                    m2.n("LiteAppJsApiBridgeLuggageService", e16, "", new Object[0]);
                }
                LiteAppCenter.jsApiCallback(cVar.f335424b, cVar.f335423a, cVar.f335425c, cVar.f335426d, i16, jSONObject.toString(), false, true);
            }
            dVar.f440686c.remove(Integer.valueOf(str));
        }
    }
}
