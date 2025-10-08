package yj4;

import com.tencent.mm.plugin.webview.ui.tools.bag.WebViewBagBgView;

/* loaded from: classes9.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewBagBgView f437419d;

    public l(WebViewBagBgView webViewBagBgView) {
        this.f437419d = webViewBagBgView;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewBagBgView webViewBagBgView = this.f437419d;
        webViewBagBgView.f173936q = true;
        webViewBagBgView.invalidate();
    }
}
