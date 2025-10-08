package zz2;

import bv4.n0;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.jsapi.bridge.webview.LiteAppTingAudioStateApi;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import f74.k8;
import f74.m;
import gf5.kb0;
import org.json.JSONException;
import org.json.JSONObject;
import vj.i9;

/* loaded from: classes9.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f448465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kb0 f448466e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LiteAppTingAudioStateApi f448467f;

    public h(int i16, kb0 kb0Var, LiteAppTingAudioStateApi liteAppTingAudioStateApi) {
        this.f448465d = i16;
        this.f448466e = kb0Var;
        this.f448467f = liteAppTingAudioStateApi;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        int i16 = this.f448465d;
        m2.j("LiteAppSetTingAudioStateApi", "backgroundAudioListener callback event:%s", Integer.valueOf(i16));
        try {
            JSONObject jSONObject = new JSONObject();
            k8 k8Var = (k8) ((i9) n0.c(i9.class));
            jSONObject.put("currentTime", k8Var.ma() / 1000);
            jSONObject.put("err_code", i16 == 12 ? -1 : 0);
            jSONObject.put("status", m.f226833a.a(k8Var.Ba()));
            kb0 kb0Var = this.f448466e;
            if (kb0Var != null) {
                String strE = kb0Var.d().e();
                boolean z16 = x8.f182599a;
                if (strE == null) {
                    strE = "";
                }
                jSONObject.put("categoryId", strE);
                int iFa = k8Var.fa() / 1000;
                jSONObject.put("duration", iFa);
                jSONObject.put("item", k8Var.Ca(kb0Var, iFa));
                jSONObject.put("buffered", (k8Var.da() * iFa) / 100);
            }
            m2.j("LiteAppSetTingAudioStateApi", "onTingAudioStateChanged param=%s", jSONObject.toString());
            LiteAppCenter.publishGlobalEventToTopPage(this.f448467f.f134979g, "onTingAudioStateChanged", jSONObject);
        } catch (Exception e16) {
            m2.e("LiteAppSetTingAudioStateApi", "onPlayerEvent ex " + e16.getMessage(), null);
        }
    }
}
