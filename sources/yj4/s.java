package yj4;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes9.dex */
public final class s {

    /* renamed from: a */
    public String f437430a;

    /* renamed from: b */
    public String f437431b;

    /* renamed from: c */
    public String f437432c;

    /* renamed from: d */
    public int f437433d;

    /* renamed from: e */
    public int f437434e;

    /* renamed from: f */
    public long f437435f;

    /* renamed from: g */
    public int f437436g;

    /* renamed from: h */
    public JSONObject f437437h;

    public s() {
        j1.i();
        String str = (String) j1.u().d().m(y2.USERINFO_WEBVIEW_BAG_INFO_STRING_SYNC, null);
        m2.j("MicroMsg.WebViewBagMgr", "BagInfo#load %s", str);
        if (x8.K0(str)) {
            this.f437430a = null;
            this.f437431b = null;
            this.f437432c = null;
            this.f437434e = (is4.a.B(a3.f181960a) - e.f437410d) - e.f437411e;
            this.f437433d = e.f437409c + a3.f181960a.getResources().getDimensionPixelSize(R.dimen.aeh);
            this.f437437h = new JSONObject();
            m2.j("MicroMsg.WebViewBagMgr", "BAG_INIT_X:%d BAG_INIT_Y:%d", Integer.valueOf(this.f437434e), Integer.valueOf(this.f437433d));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f437431b = jSONObject.getString("url");
            this.f437430a = jSONObject.optString(d4.COL_ID, z2.a(String.format("bagId#%d#%s", Long.valueOf(System.currentTimeMillis()), this.f437431b)));
            this.f437432c = jSONObject.getString("icon");
            this.f437433d = jSONObject.getInt("pos_y");
            this.f437434e = jSONObject.getInt("pos_x");
            this.f437435f = jSONObject.getLong("last_active_time");
            this.f437437h = jSONObject.getJSONObject("extras");
            this.f437436g = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        } catch (JSONException e16) {
            m2.e("MicroMsg.WebViewBagMgr", "BagInfo#load exp:%s", e16);
        }
    }

    public void a() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f437430a;
            boolean z16 = x8.f182599a;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put(d4.COL_ID, str);
            String str3 = this.f437431b;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("url", str3);
            String str4 = this.f437432c;
            if (str4 != null) {
                str2 = str4;
            }
            jSONObject.put("icon", str2);
            jSONObject.put("pos_y", this.f437433d);
            jSONObject.put("pos_x", this.f437434e);
            jSONObject.put("last_active_time", this.f437435f);
            jSONObject.put("extras", this.f437437h);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f437436g);
            String string = jSONObject.toString();
            j1.i();
            j1.u().d().x(y2.USERINFO_WEBVIEW_BAG_INFO_STRING_SYNC, string);
        } catch (JSONException e16) {
            m2.e("MicroMsg.WebViewBagMgr", "BagInfo#save exp:%s", e16);
        }
    }
}
