package ys1;

import android.view.MenuItem;
import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;

/* loaded from: classes9.dex */
public class k implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DownloadMainUI f439172d;

    public k(DownloadMainUI downloadMainUI) {
        this.f439172d = downloadMainUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.plugin.downloader_app.model.l0 l0Var;
        int i16 = DownloadMainUI.f91997t;
        DownloadMainUI downloadMainUI = this.f439172d;
        if ((downloadMainUI.f92006p == 2) && (l0Var = downloadMainUI.f92009s) != null && l0Var.p2(1)) {
            downloadMainUI.K6();
            return true;
        }
        downloadMainUI.finish();
        return true;
    }
}
