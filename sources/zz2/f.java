package zz2;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class f implements gj4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f448460a;

    public f(g gVar) {
        this.f448460a = gVar;
    }

    @Override // gj4.e
    public void c(String str, String str2, Map map) throws JSONException {
        g gVar = this.f448460a;
        if (gVar.f448464c.containsKey(Integer.valueOf(str))) {
            gVar.getClass();
            int iIntValue = Integer.valueOf(str).intValue();
            qc.c cVar = (qc.c) gVar.f448464c.get(Integer.valueOf(iIntValue));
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
                m2.n("LiteAppJsApiWebViewService", e16, "", new Object[0]);
            }
            LiteAppCenter.jsApiCallback(cVar.f335424b, cVar.f335423a, cVar.f335425c, cVar.f335426d, iIntValue, jSONObject.toString(), false, cVar.f335428f);
            gVar.f448464c.remove(Integer.valueOf(str));
        }
    }
}
