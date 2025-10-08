package zz2;

import bv4.n0;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.plugin.lite.w;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.m;
import gj4.y2;
import gj4.z2;
import i40.g0;
import i40.j0;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        g gVar;
        m2.j("LiteAppBridgeWebViewJsApi", "invoke " + this.f335422d, null);
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        synchronized (g.class) {
            if (g.f448461d == null) {
                g.f448461d = new g();
            }
            gVar = g.f448461d;
        }
        String string = jSONObject.toString();
        gVar.getClass();
        gVar.f448464c.put(Integer.valueOf((int) this.f134946e.f335427e), this.f134946e);
        j0 j0Var = gVar.f448463b;
        f fVar = new f(gVar);
        d dVar = (d) j0Var;
        m mVar = dVar.f448456a;
        try {
            y2 y2VarC = z2.c(this.f335422d, string, String.valueOf(this.f134946e.f335427e));
            ((HashMap) y2VarC.f247333a).put("liteAppId", this.f134946e.f335424b);
            ((HashMap) y2VarC.f247333a).put("liteAppUuid", Long.valueOf(this.f134946e.f335423a));
            ((HashMap) y2VarC.f247333a).put("liteAppPageId", Long.valueOf(this.f134946e.f335425c));
            Map map = y2VarC.f247333a;
            g0 g0Var = (g0) n0.c(g0.class);
            String str2 = this.f134946e.f335424b;
            ((com.tencent.mm.feature.lite.i) g0Var).getClass();
            yt4.g0 g0VarB = w.b(str2);
            ((HashMap) map).put("liteAppBusinessScene", g0VarB != null ? g0VarB.f439616d : "");
            dVar.b(this, y2VarC);
            qc.c cVar = this.f134946e;
            dVar.f448457b = cVar.f335423a;
            dVar.f448458c = cVar.f335425c;
            mVar.f247425c = c();
            mVar.d(y2VarC, fVar);
            mVar.f247425c = null;
        } catch (JSONException e16) {
            this.f134946e.b("params error");
            m2.n("LiteAppJsApiBridgeWebViewHandler", e16, "", new Object[0]);
        }
    }
}
