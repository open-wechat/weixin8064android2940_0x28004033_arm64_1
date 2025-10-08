package yj4;

import android.graphics.Point;
import com.tencent.mm.plugin.webview.ui.tools.bag.WebViewBag;

/* loaded from: classes9.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewBag f437418d;

    public j(WebViewBag webViewBag) {
        this.f437418d = webViewBag;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        WebViewBag webViewBag = this.f437418d;
        float f16 = ((jCurrentTimeMillis - webViewBag.f173922r) * 1.0f) / 200.0f;
        if (f16 > 1.0f) {
            Point point = webViewBag.f173921q;
            webViewBag.c(point.x, point.y);
            webViewBag.onAnimationEnd();
            return;
        }
        webViewBag.f173917m.postDelayed(webViewBag.f173925u, 5L);
        Point point2 = webViewBag.f173920p;
        int i16 = point2.x;
        Point point3 = webViewBag.f173921q;
        int i17 = point2.y;
        webViewBag.c(i16 + ((int) (((point3.x * 1.0f) - i16) * f16)), i17 + ((int) (((point3.y * 1.0f) - i17) * f16)));
    }
}
