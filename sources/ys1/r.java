package ys1;

import android.content.pm.PackageInfo;
import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DownloadMainUI f439186d;

    public r(DownloadMainUI downloadMainUI) {
        this.f439186d = downloadMainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        com.tencent.mm.plugin.downloader_app.model.m0 m0Var;
        com.tencent.mm.plugin.downloader_app.model.q0 q0Var;
        this.f439186d.f92003m = com.tencent.mm.plugin.downloader_app.model.p0.a();
        x3.h(new p(this));
        DownloadMainUI downloadMainUI = this.f439186d;
        String str = downloadMainUI.f92004n;
        if (x8.K0(str)) {
            z16 = true;
        } else if (!com.tencent.mm.plugin.downloader_app.model.r0.b(str) || (m0Var = downloadMainUI.f92003m) == null || (q0Var = (com.tencent.mm.plugin.downloader_app.model.q0) ((HashMap) m0Var.f91933b).get(str)) == null) {
            z16 = false;
        } else if (downloadMainUI.f92005o) {
            x3.i(new u(downloadMainUI), 200L);
            z16 = true;
        } else {
            PackageInfo packageInfoA = zc1.b.a(downloadMainUI, q0Var.f91952m.f293867e);
            if (packageInfoA == null || packageInfoA.versionCode < q0Var.f91952m.f293871i) {
                os1.a aVarD = com.tencent.mm.plugin.downloader.model.m0.d(downloadMainUI.f92004n);
                if (aVarD == null || aVarD.field_status != 3) {
                    ((rd5.t0) rd5.t0.f344539d).j(new t(downloadMainUI, aVarD, q0Var), 200L);
                    x3.i(new u(downloadMainUI), 200L);
                } else if (com.tencent.mm.plugin.downloader_app.model.o.d(downloadMainUI, q0Var)) {
                    downloadMainUI.finish();
                }
            } else {
                com.tencent.mm.ipcinvoker.w0.d(new s(downloadMainUI), 200L);
            }
            z16 = true;
        }
        if (z16) {
            DownloadMainUI downloadMainUI2 = this.f439186d;
            LinkedList linkedListC = com.tencent.mm.plugin.downloader_app.model.r0.c();
            downloadMainUI2.getClass();
            com.tencent.mm.plugin.downloader_app.model.p0.b(linkedListC, new j(downloadMainUI2, null));
            return;
        }
        LinkedList linkedListC2 = com.tencent.mm.plugin.downloader_app.model.r0.c();
        if (!linkedListC2.contains(this.f439186d.f92004n)) {
            linkedListC2.add(this.f439186d.f92004n);
        }
        DownloadMainUI downloadMainUI3 = this.f439186d;
        com.tencent.mm.plugin.downloader_app.model.p0.b(linkedListC2, new j(downloadMainUI3, downloadMainUI3.f92004n));
        com.tencent.mm.ipcinvoker.w0.c(true, new q(this));
    }
}
