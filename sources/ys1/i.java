package ys1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import tw4.e1;

/* loaded from: classes9.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f439167d;

    public i(j jVar) {
        this.f439167d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f439167d;
        boolean zK0 = x8.K0(jVar.f439169a);
        DownloadMainUI downloadMainUI = jVar.f439170b;
        if (!zK0) {
            HashMap map = (HashMap) downloadMainUI.f92003m.f91933b;
            String str = jVar.f439169a;
            com.tencent.mm.plugin.downloader_app.model.q0 q0Var = (com.tencent.mm.plugin.downloader_app.model.q0) map.get(str);
            if (q0Var != null) {
                com.tencent.mm.plugin.downloader_app.model.r0.a(str);
                com.tencent.mm.ipcinvoker.w0.d(new h(this, q0Var), 200L);
            } else {
                e1.r(downloadMainUI, "", downloadMainUI.getResources().getString(R.string.h9x));
            }
        }
        downloadMainUI.M6(downloadMainUI.f92003m, true);
    }
}
