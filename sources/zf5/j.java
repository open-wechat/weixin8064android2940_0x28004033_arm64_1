package zf5;

import android.util.Log;
import bg5.w;
import com.tencent.xweb.WebView;
import com.tencent.xweb.f1;
import com.tencent.xweb.n1;
import com.tencent.xweb.sys.p;
import gg5.r;
import gg5.t0;
import gg5.w3;
import java.util.Arrays;

/* loaded from: classes6.dex */
public abstract class j {
    public static f a(f1 f1Var, WebView webView) {
        int i16;
        i iVarC;
        w3.a("XWebViewProviderWrapper", "getWebView, try to create webview type = " + f1Var);
        r rVarC = r.c("CREATE_WEBVIEW", f1Var);
        rVarC.g();
        f fVarB = null;
        try {
            iVarC = c(f1Var);
        } catch (Throwable th6) {
            n1 n1Var = t0.f247072c;
            if (n1Var != null) {
                if (f1Var != f1.WV_KIND_CW && f1Var != f1.WV_KIND_PINUS) {
                    i16 = f1Var == f1.WV_KIND_SYS ? 84 : 86;
                }
                n1Var.b(577L, i16, 1L);
            }
            String stackTraceString = Log.getStackTraceString(th6);
            r.a(stackTraceString);
            w3.a("XWebViewProviderWrapper", "getWebView, create webview error:" + stackTraceString);
            dg5.g.a(2, stackTraceString, f1Var.ordinal(), "");
        }
        if (iVarC == null) {
            w3.a("XWebViewProviderWrapper", "getWebView, provider not exist");
            return null;
        }
        fVarB = iVarC.b(webView);
        if (fVarB != null) {
            w3.a("XWebViewProviderWrapper", "getWebView, create webview success");
            rVarC.f();
        } else {
            w3.a("XWebViewProviderWrapper", "getWebView, create webview failed");
        }
        return fVarB;
    }

    public static h b(f1 f1Var) {
        i iVarC = c(f1Var);
        if (iVarC != null) {
            return iVarC.g();
        }
        w3.c("XWebViewProviderWrapper", "Get core failed, provider is null.");
        return null;
    }

    public static i c(f1 f1Var) {
        if (f1Var == f1.WV_KIND_SYS) {
            return p.f204560a;
        }
        if (f1Var == f1.WV_KIND_PINUS) {
            return w.f15805a;
        }
        return null;
    }

    public static Object d(int i16, Object[] objArr) {
        try {
            h hVarB = b(WebView.getCurrentModuleWebCoreType());
            if (hVarB != null) {
                return hVarB.invokeRuntimeChannel(i16, objArr);
            }
            w3.c("XWebViewProviderWrapper", "Invoke current runtime failed, core is null.");
            return null;
        } catch (Throwable unused) {
            w3.c("XWebViewProviderWrapper", "Invoke current runtime failed. [cmd:" + i16 + "][params:" + Arrays.toString(objArr) + "]");
            return null;
        }
    }
}
