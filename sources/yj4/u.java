package yj4;

import com.tencent.mm.plugin.webview.ui.tools.bag.WebViewBag;

/* loaded from: classes6.dex */
public class u implements Runnable {
    public u(w wVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewBag webViewBag = t.INSTANCE.f437440d;
        if (webViewBag == null) {
            return;
        }
        webViewBag.setVisibility(8);
    }
}
