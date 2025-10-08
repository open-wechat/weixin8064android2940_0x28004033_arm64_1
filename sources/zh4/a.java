package zh4;

import android.graphics.Bitmap;
import android.webkit.JavascriptInterface;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import mh4.g1;
import mh4.l2;
import org.json.JSONObject;
import rg0.j1;
import ti4.y;
import wq4.ae3;
import wq4.u66;

/* loaded from: classes9.dex */
public final class a extends y {

    /* renamed from: h */
    public final String f444927h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ai4.b uiComponent) {
        super(uiComponent);
        o.g(uiComponent, "uiComponent");
        this.f444927h = "MicroMsg.WebSearch.TagSearchJSApi";
    }

    @JavascriptInterface
    public String appendSearchTag(String str) {
        m2.j(this.f444927h, "appendSearchTag " + str, null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("query", "");
            String strOptString2 = jSONObject.optString("searchId", "");
            String strOptString3 = jSONObject.optString("sessionId", "");
            String strOptString4 = jSONObject.optString("requestId", "");
            vh4.c cVar = this.f381850a;
            ai4.b bVar = cVar instanceof ai4.b ? (ai4.b) cVar : null;
            if (bVar != null) {
                o.d(strOptString);
                o.d(strOptString3);
                o.d(strOptString2);
                o.d(strOptString4);
                bVar.Y4(strOptString, strOptString3, strOptString2, strOptString4);
            }
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @Override // ti4.l
    public int k() {
        return 1;
    }

    @JavascriptInterface
    public String openSearchWebView(String str) {
        u66 u66Var;
        String str2;
        String str3 = "";
        m2.j(this.f444927h, "openSearchWebView " + str, null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("query");
            int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            int iOptInt2 = jSONObject.optInt("type", 0);
            int iOptInt3 = jSONObject.optInt("subType", 0);
            String strOptString2 = jSONObject.optString("searchId", "");
            String strOptString3 = jSONObject.optString("sessionId", "");
            int iOptInt4 = jSONObject.optInt("actionType", 0);
            String strOptString4 = jSONObject.optString("extParams", "");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("nativeConfig");
            String strOptString5 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE) : null;
            if (strOptString5 == null) {
                strOptString5 = "";
            }
            if (iOptInt4 == 3) {
                Map mapC = l2.c(iOptInt, false, iOptInt2, strOptString4);
                HashMap map = (HashMap) mapC;
                map.put("query", strOptString);
                map.put("searchId", strOptString2);
                map.put("subType", String.valueOf(iOptInt3));
                map.put("sessionId", strOptString3);
                map.put("subSessionId", l2.f(iOptInt));
                u66 u66Var2 = new u66();
                vh4.c cVar = this.f381850a;
                ai4.b bVar = cVar instanceof ai4.b ? (ai4.b) cVar : null;
                if (bVar != null && (u66Var = (u66) bVar.o4()) != null && (str2 = u66Var.f411380o) != null) {
                    str3 = str2;
                }
                u66Var2.f411380o = str3;
                u66Var2.f411375g = d.f444933a.a(mapC);
                u66Var2.f411377i = strOptString;
                u66Var2.f411374f = iOptInt;
                u66Var2.f411372d = strOptString2;
                u66Var2.f411373e = strOptString3;
                u66Var2.f411376h = l2.f(iOptInt);
                u66Var2.f411379n = strOptString5;
                vh4.c cVar2 = this.f381850a;
                ai4.b bVar2 = cVar2 instanceof ai4.b ? (ai4.b) cVar2 : null;
                if (bVar2 != null) {
                    bVar2.Z0(u66Var2);
                }
            }
            return g().toString();
        } catch (Exception unused) {
            return f().toString();
        }
    }

    @JavascriptInterface
    public String setSearchTagResult(String str) {
        e eVarD;
        m2.j(this.f444927h, "setSearchTagResult " + str, null);
        if (str == null) {
            return f().toString();
        }
        vh4.c cVar = this.f381850a;
        ai4.b bVar = cVar instanceof ai4.b ? (ai4.b) cVar : null;
        if (bVar != null && (eVarD = bVar.d()) != null) {
            try {
                g1 g1Var = eVarD.f444935m;
                if (g1Var != null) {
                    j1.d().d(g1Var);
                    eVarD.f444935m = null;
                }
                JSONObject jSONObject = new JSONObject(str);
                ae3 ae3Var = new ae3();
                ae3Var.f394696d = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
                ae3Var.f394697e = jSONObject.optString("sessionId", "");
                ae3Var.f394698f = jSONObject.optString("requestId", "");
                ae3Var.f394699g = jSONObject.optString("searchId", "");
                ae3Var.f394701i = jSONObject.optString("query", "");
                ae3Var.f394702m = jSONObject.optString("content", "");
                ae3Var.f394700h = jSONObject.optInt("h5Version", 0);
                g1 g1Var2 = new g1(ae3Var, eVarD.a());
                j1.d().g(g1Var2);
                eVarD.f444935m = g1Var2;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("screenshot");
                ai4.b bVarK = eVarD.k();
                BaseWebSearchWebView webView = bVarK != null ? bVarK.getWebView() : null;
                if (jSONObjectOptJSONObject != null && webView != null) {
                    ai4.b bVarK2 = eVarD.k();
                    int iB = is4.a.b(bVarK2 != null ? bVarK2.I() : null, jSONObjectOptJSONObject.optInt("x", 0));
                    ai4.b bVarK3 = eVarD.k();
                    int iB2 = is4.a.b(bVarK3 != null ? bVarK3.I() : null, jSONObjectOptJSONObject.optInt("y", 0));
                    ai4.b bVarK4 = eVarD.k();
                    int iB3 = is4.a.b(bVarK4 != null ? bVarK4.I() : null, jSONObjectOptJSONObject.optInt("w", 0));
                    ai4.b bVarK5 = eVarD.k();
                    Bitmap bitmapA = x.A(webView.getBitmap(), iB, iB2, iB3, is4.a.b(bVarK5 != null ? bVarK5.I() : null, jSONObjectOptJSONObject.optInt("h", 0)), true);
                    g1 g1Var3 = eVarD.f444935m;
                    if (g1Var3 != null) {
                        g1Var3.f305157i = bitmapA;
                    }
                }
                ai4.b bVarK6 = eVarD.k();
                if (bVarK6 != null) {
                    String RequestId = ae3Var.f394698f;
                    o.f(RequestId, "RequestId");
                    bVarK6.E(RequestId);
                }
            } catch (Exception unused) {
            }
        }
        return g().toString();
    }
}
