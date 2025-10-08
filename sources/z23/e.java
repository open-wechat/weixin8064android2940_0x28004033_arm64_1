package z23;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.x;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.sdk.platformtools.m2;
import gx.e2;
import gx.v1;
import hx.p1;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import l23.a0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lz23/e;", "Lcom/tencent/mm/plugin/magicbrush/jsapi/base/d;", "<init>", "()V", "mb-jsapi_release"}, k = 1, mv = {1, 9, 0})
@w23.a(name = x.NAME)
/* loaded from: classes.dex */
public final class e extends com.tencent.mm.plugin.magicbrush.jsapi.base.d {
    @Override // com.tencent.mm.plugin.magicbrush.jsapi.base.d
    public void c(a0 data) {
        o.g(data, "data");
        f0 f0Var = new f0();
        h0 h0Var = new h0();
        h0Var.f292782d = "";
        long jOptLong = data.optLong("downloadId");
        p1 p1Var = (p1) n0.c(p1.class);
        d dVar = new d(this, f0Var, h0Var);
        ((e2) p1Var).getClass();
        if (jOptLong <= 0) {
            m2.e("MicroMsg.MBJsApiGameDownloadManager", "fail, invalid downloadId = " + jOptLong, null);
            dVar.d(808, "invalid_downloadid");
            return;
        }
        ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
        if (r0.i().t(jOptLong) > 0) {
            dVar.d(0, "cancel DownloadTask success");
        } else {
            dVar.d(809, "cancel DownloadTask fail");
        }
    }
}
