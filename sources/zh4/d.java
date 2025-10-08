package zh4;

import ai4.l;
import android.content.Context;
import android.text.TextUtils;
import android.view.Window;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.autogen.mmdata.rpt.WCTopicSearchVCActionReportStruct;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.d3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import eo.r0;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import mh4.e3;
import nt0.kc;
import wq4.u66;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f444933a = new d();

    public final String a(Map params) {
        o.g(params, "params");
        String strC = o1.f(6).c();
        b(params);
        StringBuffer stringBuffer = new StringBuffer("file://");
        stringBuffer.append(strC);
        stringBuffer.append("?");
        stringBuffer.append(o1.j(params));
        return stringBuffer.toString();
    }

    public final void b(Map map) {
        String strF = k2.f(a3.f181960a);
        o.f(strF, "getCurrentLanguage(...)");
        map.put("lang", strF);
        map.put("platform", Platform.ANDROID);
        map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, String.valueOf(o1.a(6)));
        map.put(DownloadInfo.NETTYPE, o1.b());
        String CLIENT_VERSION = z.f182622g;
        o.f(CLIENT_VERSION, "CLIENT_VERSION");
        map.put("wechatVersion", CLIENT_VERSION);
    }

    public final l c(Context context, String talker, int i16, ai4.a listener, String query, String sessionId, int i17) throws UnsupportedEncodingException {
        o.g(context, "context");
        o.g(talker, "talker");
        o.g(listener, "listener");
        o.g(query, "query");
        o.g(sessionId, "sessionId");
        h0 h0Var = new h0();
        h0Var.f292782d = new u66();
        HashMap map = new HashMap();
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, String.valueOf(72));
        map.put("sessionId", sessionId);
        map.put("subSessionId", sessionId);
        map.put("isHomePage", "1");
        if (!TextUtils.isEmpty(query)) {
            String strB = r0.b(query, "utf8");
            o.f(strB, "encode(...)");
            map.put("query", strB);
            map.put("cursorIndex", String.valueOf(i17));
        }
        map.put("isOverseaApp", x8.P0(context) ? "1" : "0");
        b(map);
        ((u66) h0Var.f292782d).f411375g = a(map);
        u66 u66Var = (u66) h0Var.f292782d;
        u66Var.f411380o = talker;
        u66Var.f411373e = sessionId;
        u66Var.f411374f = 72;
        u66Var.f411377i = "";
        u66Var.f411372d = "";
        u66Var.f411381p = i16;
        l lVar = new l(context, (u66) h0Var.f292782d, new c(listener, h0Var, i16, talker, sessionId));
        lVar.show();
        Window window = lVar.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        WCTopicSearchVCActionReportStruct wCTopicSearchVCActionReportStruct = new WCTopicSearchVCActionReportStruct();
        wCTopicSearchVCActionReportStruct.f59252d = 1L;
        wCTopicSearchVCActionReportStruct.f59253e = 0L;
        wCTopicSearchVCActionReportStruct.f59254f = i16;
        wCTopicSearchVCActionReportStruct.f59255g = kc.e();
        wCTopicSearchVCActionReportStruct.f59256h = d3.E4(talker) ? 2L : 1L;
        wCTopicSearchVCActionReportStruct.f59257i = wCTopicSearchVCActionReportStruct.b("EnterSceneId", talker, true);
        wCTopicSearchVCActionReportStruct.f59258j = wCTopicSearchVCActionReportStruct.b("SessionId", sessionId, true);
        wCTopicSearchVCActionReportStruct.f59259k = wCTopicSearchVCActionReportStruct.b("QueryKey", query, true);
        wCTopicSearchVCActionReportStruct.k();
        e3.m(wCTopicSearchVCActionReportStruct);
        m2.j("MicroMsg.WebSearch.TagSearchUILogic", "startTagSearchDialog url:" + ((u66) h0Var.f292782d).f411375g, null);
        return lVar;
    }
}
