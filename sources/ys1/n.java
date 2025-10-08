package ys1;

import android.view.View;
import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class n implements m0 {

    /* renamed from: a */
    public final /* synthetic */ DownloadMainUI f439177a;

    public n(DownloadMainUI downloadMainUI) {
        this.f439177a = downloadMainUI;
    }

    public boolean a(View view, int i16) {
        boolean zA = com.tencent.mm.plugin.webview.luggage.util.a.a();
        m2.j("MicroMsg.DownloadMainUI", "onOnItemButtonClick isTeenMode: %s", Boolean.valueOf(zA));
        if (!zA) {
            return false;
        }
        com.tencent.mm.plugin.webview.luggage.util.a.b(this.f439177a);
        return true;
    }
}
