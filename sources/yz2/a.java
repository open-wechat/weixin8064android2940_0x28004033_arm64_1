package yz2;

import com.tencent.mm.plugin.game.luggage.liteapp.LiteLuggageGameJsRuntimeImpl;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.plugin.webview.luggage.jsapi.t5;
import com.tencent.mm.sdk.platformtools.m2;
import i40.h0;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import zc.l0;

/* loaded from: classes6.dex */
public class a extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        d dVar;
        LinkedList linkedList;
        LinkedList linkedList2;
        m2.j("LiteAppBridgeLuggageJsApi", "invoke " + this.f335422d, null);
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        synchronized (d.class) {
            if (d.f440683d == null) {
                d.f440683d = new d();
            }
            dVar = d.f440683d;
        }
        String string = jSONObject.toString();
        dVar.getClass();
        dVar.f440686c.put(Integer.valueOf((int) this.f134946e.f335427e), this.f134946e);
        h0 h0Var = dVar.f440685b;
        c cVar = new c(dVar);
        com.tencent.mm.plugin.game.luggage.liteapp.a aVar = (com.tencent.mm.plugin.game.luggage.liteapp.a) h0Var;
        aVar.getClass();
        try {
            com.tencent.mm.plugin.game.luggage.liteapp.c cVar2 = aVar.f131394a;
            if (cVar2 == null || cVar2.f131397d != c()) {
                aVar.f131394a = new com.tencent.mm.plugin.game.luggage.liteapp.c(c(), LiteLuggageGameJsRuntimeImpl.class, cVar);
            }
            l0 l0Var = aVar.f131394a.f131398e;
            synchronized (t5.class) {
                t5.f172435a = new LinkedList();
                t5.b();
                linkedList = t5.f172435a;
            }
            l0Var.g(linkedList, aVar.f131394a);
            l0 l0Var2 = aVar.f131394a.f131398e;
            synchronized (com.tencent.mm.plugin.game.luggage.jsapi.a.class) {
                com.tencent.mm.plugin.game.luggage.jsapi.a.f131173a = new LinkedList();
                com.tencent.mm.plugin.game.luggage.jsapi.a.b();
                linkedList2 = com.tencent.mm.plugin.game.luggage.jsapi.a.f131173a;
            }
            l0Var2.g(linkedList2, aVar.f131394a);
            String str2 = this.f335422d;
            JSONObject jSONObjectPut = new JSONObject(string).put("liteCallbackId", this.f134946e.f335427e);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(oa.b.METHOD, str2);
            jSONObject2.put("data", jSONObjectPut);
            jSONObject2.put("liteCallbackId", this.f134946e.f335427e);
            jSONObject2.put("liteAppId", this.f134946e.f335424b);
            HashMap map = new HashMap();
            map.put("type", "INVOKE");
            map.put("data", jSONObject2);
            ((com.tencent.mm.plugin.game.luggage.liteapp.b) aVar.f131394a.f131398e).f131396g.f380919b.a(new JSONObject(map).toString(), false);
        } catch (JSONException e16) {
            this.f134946e.b("params error");
            m2.n("LiteAppJsApiBridgeLuggageHandler", e16, "liteApp params error", new Object[0]);
        }
    }
}
