package zz2;

import android.os.Bundle;
import com.tencent.liteapp.ui.WxaLiteAppUI;
import com.tencent.mm.plugin.appbrand.jsapi.media.x3;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.plugin.webview.core.k3;
import com.tencent.mm.plugin.webview.permission.v;
import com.tencent.mm.plugin.webview.stub.WebViewStubService;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gj4.m;
import gj4.y2;
import i40.j0;

/* loaded from: classes6.dex */
public class d implements j0 {

    /* renamed from: a */
    public final m f448456a;

    /* renamed from: b */
    public long f448457b = 0;

    /* renamed from: c */
    public long f448458c = 0;

    public d() {
        try {
            this.f448456a = a(this, "liteapp", "wxaliteapp", JsapiPermissionWrapper.f181713h);
        } catch (ClassNotFoundException e16) {
            throw new RuntimeException(e16);
        }
    }

    public m a(d dVar, String str, String str2, JsapiPermissionWrapper jsapiPermissionWrapper) {
        int iHashCode = hashCode();
        if (j.f448470c == null) {
            j.f448470c = new j();
        }
        m mVar = new m((MMWebView) null, (v) null, iHashCode, j.f448470c);
        Bundle bundle = new Bundle();
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
        bundle.putString("appId", str2);
        mVar.H = jsapiPermissionWrapper;
        mVar.I = bundle;
        mVar.f247422J = true;
        k3 k3Var = k3.f171845a;
        int i16 = WebViewStubService.B;
        k3Var.a(true, WebViewStubService.class, new b(this, mVar, dVar, iHashCode));
        return mVar;
    }

    public final void b(p pVar, y2 y2Var) {
        if (x3.NAME.equals(pVar.f335422d)) {
            if (pVar.c() instanceof WxaLiteAppUI) {
                y2Var.f247333a.put("liteAppNavigationBarHeight", Integer.valueOf(((WxaLiteAppUI) pVar.c()).D));
            } else {
                m2.s("LiteAppJsApiBridgeWebViewHandler", "appBridgeWebViewJsApi.getContext(): " + pVar.c(), null);
            }
        }
    }
}
