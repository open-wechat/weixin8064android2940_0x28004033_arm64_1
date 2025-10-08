package ze;

import android.view.KeyEvent;
import com.tencent.mm.plugin.appbrand.page.ha;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import com.tencent.xweb.i2;
import java.util.Locale;
import mf.b0;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes8.dex */
public abstract class i {
    public static nf.c a(WebView webView, nf.d dVar, lf.c cVar, ha haVar) {
        if (!(XWalkEnvironment.o() && XWalkEnvironment.d() >= 300)) {
            m2.s("MicroMsg.SameLayer.WebViewExtendPluginUtil", "applyExtendPluginClientIfNeed, current version not support extend plugin", null);
            return null;
        }
        if (webView == null || !webView.isXWalkKernel()) {
            m2.j("MicroMsg.SameLayer.WebViewExtendPluginUtil", "applyExtendPluginClientIfNeed, current webview is not xweb kernel", null);
        } else {
            KeyEvent.Callback webViewUI = webView.getWebViewUI();
            if ((webViewUI instanceof i2) && dVar != null) {
                i2 i2Var = (i2) webViewUI;
                nf.c cVarCreateClientProxy = dVar.createClientProxy();
                h hVar = new h(i2Var);
                hVar.f444403a = cVarCreateClientProxy;
                ((nf.a) cVarCreateClientProxy).f310820c = hVar;
                i2Var.setExtendPluginClient(hVar);
                if (haVar != null) {
                    of.h hVar2 = new of.h(i2Var);
                    hVar2.f319246a = haVar;
                    i2Var.setExtendTextAreaClient(hVar2);
                    b0 b0Var = new b0(i2Var);
                    b0Var.f304626d = haVar;
                    i2Var.setExtendInputClient(b0Var);
                }
                if (cVar != null) {
                    ((nf.a) cVarCreateClientProxy).f310818a = cVar;
                }
                m2.j("MicroMsg.SameLayer.WebViewExtendPluginUtil", "applyExtendPluginClientIfNeed, set extend plugin client success", null);
                return cVarCreateClientProxy;
            }
            m2.j("MicroMsg.SameLayer.WebViewExtendPluginUtil", "applyExtendPluginClientIfNeed, set extend plugin client fail", null);
        }
        return null;
    }

    public static void b(nf.c cVar, String str, int i16) {
        if (cVar == null || ((nf.a) cVar).f310820c == null) {
            return;
        }
        m2.j("MicroMsg.SameLayer.WebViewExtendPluginUtil", "applyPluginScreenshot, %s#%d", str, Integer.valueOf(i16));
        ((nf.a) cVar).f310820c.takePluginScreenshot(str, i16);
    }

    public static void c(nf.c cVar, String str, int i16, float f16, float f17) {
        if (cVar == null || ((nf.a) cVar).f310820c == null) {
            return;
        }
        m2.j("MicroMsg.SameLayer.WebViewExtendPluginUtil", "applyPluginTextureScale, %s#%d, scale:[%s,%s]", str, Integer.valueOf(i16), Float.valueOf(f16), Float.valueOf(f17));
        ((nf.a) cVar).f310820c.setPluginTextureScale(str, i16, f16, f17);
    }

    public static String d(String str, int i16) {
        return String.format(Locale.US, "%s#%d", str, Integer.valueOf(i16));
    }
}
