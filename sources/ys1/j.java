package ys1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.e1;

/* loaded from: classes9.dex */
public class j implements com.tencent.mm.plugin.downloader_app.model.o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f439169a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DownloadMainUI f439170b;

    public j(DownloadMainUI downloadMainUI, String str) {
        this.f439170b = downloadMainUI;
        this.f439169a = str;
    }

    @Override // com.tencent.mm.plugin.downloader_app.model.o0
    public void a(boolean z16) {
        com.tencent.mm.ipcinvoker.w0.c(true, new g(this));
        DownloadMainUI downloadMainUI = this.f439170b;
        if (z16) {
            downloadMainUI.f92003m = com.tencent.mm.plugin.downloader_app.model.p0.a();
            x3.h(new i(this));
        } else {
            if (x8.K0(this.f439169a)) {
                return;
            }
            e1.r(downloadMainUI, "", downloadMainUI.getResources().getString(R.string.awx));
        }
    }
}
