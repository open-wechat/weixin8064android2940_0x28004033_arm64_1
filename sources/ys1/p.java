package ys1;

import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;

/* loaded from: classes9.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r f439182d;

    public p(r rVar) {
        this.f439182d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        DownloadMainUI downloadMainUI = this.f439182d.f439186d;
        downloadMainUI.M6(downloadMainUI.f92003m, false);
    }
}
