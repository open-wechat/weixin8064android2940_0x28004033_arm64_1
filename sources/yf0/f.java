package yf0;

import android.content.Context;
import bv4.w;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import fg0.j;
import fg0.l;
import fg0.m;
import fg0.o;
import fg0.q;
import fg0.r;
import java.util.HashMap;
import nf0.i;
import qr.v0;
import rd5.t0;
import rg0.j1;
import xu4.a0;

@cv4.b
/* loaded from: classes9.dex */
public class f extends w implements v0 {
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        boolean z16 = false;
        if ((z.f182626k || tf0.a.a()) && x8.O(qy1.d.g().j("clicfg_plugin_kara_feature_open", "1", false, true), 0) != 0) {
            z16 = true;
        }
        if (!z16) {
            m2.j("MicroMsg.KaraBusinessFeatureService", "expt 0", null);
            return;
        }
        m2.j("MicroMsg.KaraBusinessFeatureService", "PluginKara execute", null);
        a0 a0Var = wf0.e.f391540a;
        String str = j1.u().h() + "KaraMM.db";
        m2.j("MicroMsg.KaraBusinessFeatureService", "pluginKara cacheDbPath = %s", str);
        a0 a0VarA = wf0.e.a();
        HashMap map = new HashMap();
        map.put(-1137075586, new f$$a());
        map.put(-512314412, new f$$b());
        map.put(-174884489, new f$$c());
        map.put(1180022710, new f$$d());
        if (!a0VarA.x(str, map, true, true)) {
            m2.e("MicroMsg.KaraBusinessFeatureService", "dataDB.initDb fail, cacheDbPath = %s", str);
            return;
        }
        cg0.b.f23555a = new dg0.a(wf0.e.a());
        cg0.b.f23556b = new dg0.d(wf0.e.a());
        cg0.b.f23557c = new dg0.c(wf0.e.a());
        cg0.b.f23558d = new dg0.b(wf0.e.a());
        ((t0) t0.f344539d).q(new cg0.a(), "KaraEvent");
        r rVar = r.f228941d;
        rVar.getClass();
        i.f310821a = new o(rVar);
        i.f310822b = new q(rVar);
        m mVar = m.f228926b;
        i.f310823c = new fg0.b(mVar);
        i.f310824d = new fg0.d(mVar);
        i.f310825e = new fg0.f(mVar);
        i.f310826f = new fg0.h(mVar);
        i.f310827g = new j(mVar);
        i.f310828h = new l(mVar);
        com.tencent.mm.kara.feature.bridge.a.a();
        xw3.m mVar2 = xw3.m.f427995a;
        ag0.a aVar = new ag0.a();
        SnsMethodCalculate.markStartTimeMs("setSnsInfoToFeatureGroupCallback", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        m2.j("MicroMsg.SnsKaraOptionConfig", "setSnsInfoToFeatureGroupCallback", null);
        xw3.m.f427996b = aVar;
        SnsMethodCalculate.markEndTimeMs("setSnsInfoToFeatureGroupCallback", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
    }
}
