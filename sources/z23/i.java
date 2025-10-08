package z23;

import android.app.Activity;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.app.x;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader.model.p2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gx.c2;
import gx.e2;
import hx.a2;
import hx.p1;
import hx.q1;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import l23.a0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lz23/i;", "Lcom/tencent/mm/plugin/magicbrush/jsapi/base/d;", "<init>", "()V", "mb-jsapi_release"}, k = 1, mv = {1, 9, 0})
@w23.a(name = h1.NAME)
/* loaded from: classes.dex */
public final class i extends com.tencent.mm.plugin.magicbrush.jsapi.base.d {
    @Override // com.tencent.mm.plugin.magicbrush.jsapi.base.d
    public void c(a0 data) {
        o.g(data, "data");
        f0 f0Var = new f0();
        h0 h0Var = new h0();
        h0Var.f292782d = "";
        long jOptLong = data.optLong("downloadId");
        WeakReference weakReferenceJ = x.INSTANCE.j();
        p1 p1Var = (p1) n0.c(p1.class);
        Activity activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
        h hVar = new h(this, f0Var, h0Var);
        ((e2) p1Var).getClass();
        Context context = activity == null ? a3.f181960a : activity;
        if (jOptLong <= 0) {
            m2.e("MicroMsg.MBJsApiGameDownloadManager", "fail, invalid downloadId = " + jOptLong, null);
            hVar.d(808, "invalid_downloadid");
            return;
        }
        ((gx.p1) ((q1) n0.c(q1.class))).getClass();
        os1.a aVarC = m0.c(jOptLong);
        if (aVarC == null) {
            hVar.d(805, "get DownloadInfo fail");
            return;
        }
        int iOptInt = data.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
        int iOptInt2 = data.optInt("uiarea");
        int iOptInt3 = data.optInt("noticeId");
        int iOptInt4 = data.optInt(TPDownloadProxyEnum.USER_SSID);
        boolean z16 = data.optInt("ignoreNetwork", 0) == 1;
        boolean z17 = data.optInt("showDialog", 0) == 1;
        aVarC.field_scene = iOptInt;
        aVarC.field_uiarea = iOptInt2;
        aVarC.field_noticeId = iOptInt3;
        aVarC.field_ssid = iOptInt4;
        aVarC.field_downloadInWifi = false;
        ((gx.p1) ((q1) n0.c(q1.class))).getClass();
        m0.k(aVarC);
        ((c2) ((a2) n0.c(a2.class))).aa(context, jOptLong, z16, z17, new p2(hVar));
    }
}
