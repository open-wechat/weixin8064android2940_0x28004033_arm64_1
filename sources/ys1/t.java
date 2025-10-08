package ys1;

import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ os1.a f439196d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.downloader_app.model.q0 f439197e;

    /* renamed from: f */
    public final /* synthetic */ DownloadMainUI f439198f;

    public t(DownloadMainUI downloadMainUI, os1.a aVar, com.tencent.mm.plugin.downloader_app.model.q0 q0Var) {
        this.f439198f = downloadMainUI;
        this.f439196d = aVar;
        this.f439197e = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, UnsupportedEncodingException {
        com.tencent.mm.plugin.downloader_app.model.q0 q0Var = this.f439197e;
        DownloadMainUI downloadMainUI = this.f439198f;
        os1.a aVar = this.f439196d;
        if (aVar == null) {
            com.tencent.mm.plugin.downloader_app.model.o.b(downloadMainUI, q0Var, true);
            return;
        }
        int i16 = aVar.field_status;
        if (i16 == 1) {
            return;
        }
        if (i16 == 2) {
            com.tencent.mm.plugin.downloader_app.model.o.f(downloadMainUI, com.tencent.mm.plugin.downloader.model.m0.d(q0Var.f91945f), q0Var, false, null);
        } else {
            com.tencent.mm.plugin.downloader_app.model.o.b(downloadMainUI, q0Var, true);
        }
    }
}
