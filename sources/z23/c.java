package z23;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.v;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gx.e2;
import gx.r1;
import hx.p1;
import hx.t1;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import l23.a0;
import rg0.j1;
import zc1.k0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lz23/c;", "Lcom/tencent/mm/plugin/magicbrush/jsapi/base/d;", "<init>", "()V", "mb-jsapi_release"}, k = 1, mv = {1, 9, 0})
@w23.a(name = v.NAME)
/* loaded from: classes.dex */
public final class c extends com.tencent.mm.plugin.magicbrush.jsapi.base.d {
    @Override // com.tencent.mm.plugin.magicbrush.jsapi.base.d
    public void c(a0 data) {
        o.g(data, "data");
        HashMap map = new HashMap();
        f0 f0Var = new f0();
        h0 h0Var = new h0();
        h0Var.f292782d = "";
        p1 p1Var = (p1) n0.c(p1.class);
        b bVar = new b(map, this, f0Var, h0Var);
        ((e2) p1Var).getClass();
        Context context = a3.f181960a;
        if (x8.n1(Boolean.valueOf(j1.u().d().o(y2.USERINFO_SETTING_TEEN_MODE_STATE_BOOLEAN_SYNC, false)))) {
            m2.j("MicroMsg.MBJsApiGameDownloadManager", "addDownloadTaskStraight isTeenMode and ignore", null);
            bVar.d(810, "fail:This content is not accessible in Teen Mode");
            return;
        }
        if (x8.K0(data.optString("taskUrl"))) {
            m2.e("MicroMsg.MBJsApiGameDownloadManager", "url is null", null);
            bVar.d(700, "url is null");
            return;
        }
        String strOptString = data.optString("appId");
        int iOptInt = data.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
        int iOptInt2 = data.optInt("downloadType", 1);
        int iOptInt3 = data.optInt(TPDownloadProxyEnum.USER_SSID);
        ns1.c cVar = new ns1.c(strOptString, iOptInt, data.optString("extInfo"), data.optInt("uiarea"), iOptInt3, data.optInt("noticeId"), iOptInt2);
        ((r1) ((t1) n0.c(t1.class))).getClass();
        ns1.b.c(9, cVar);
        k0.b(new com.tencent.mm.plugin.downloader.model.m2(context, com.tencent.mm.plugin.downloader_app.model.a.a(data), bVar));
    }
}
