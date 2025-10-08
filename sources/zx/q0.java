package zx;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ox.a2;
import ox.y1;

/* loaded from: classes.dex */
public final class q0 implements n {
    @Override // zx.n
    public e a() {
        e eVar = f.f447813a;
        return f.f447826n;
    }

    @Override // zx.n
    public boolean b() {
        return true;
    }

    @Override // zx.n
    public void c(int i16, Context context, JSONObject data, y1 callback, JSONObject jSONObject) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            callback.a();
            return;
        }
        if (context == null) {
            context = a3.f181960a;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("mediaInfoList");
        JSONObject jSONObjectOptJSONObject2 = jSONObject != null ? jSONObject.optJSONObject("imgLocalPathInfoMap") : null;
        String strOptString = jSONObjectOptJSONObject.optString("entranceGMsgID");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray();
        if (jSONObjectOptJSONObject2 != null && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i17 = 0; i17 < length; i17++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i17);
                String strOptString2 = jSONObjectOptJSONObject2.optString(jSONObject2.optString("imgPath"));
                if (!x8.K0(strOptString2)) {
                    arrayList.add(strOptString2);
                }
                jSONObject2.put("localPath", strOptString2);
                jSONArray.put(jSONObject2);
            }
        }
        Intent intent = new Intent();
        intent.putExtra("sns_kemdia_path_list", arrayList);
        intent.putExtra("need_result", true);
        intent.putExtra("sns_ecs_share_media_info_json_array", jSONArray.toString());
        intent.putExtra("sns_ecs_entrance_gmsg_id", strOptString);
        intent.putExtra("sns_upload_is_show_dialog", true);
        if (context instanceof Activity) {
            ue.h.a(context).f(new bz.l(8230, callback));
            oq4.l.v(context, ".plugin.sns.ui.SnsUploadUI", intent, 8230);
        } else {
            oq4.l.u(context, ".plugin.sns.ui.SnsUploadUI", intent, null);
            callback.c(null);
        }
    }

    @Override // zx.n
    public JSONObject d(int i16, Context context, JSONObject data, a2 envHandler) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(envHandler, "envHandler");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("mediaInfoList");
        JSONObject jSONObject2 = new JSONObject();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i17 = 0; i17 < length; i17++) {
                String strOptString = jSONArrayOptJSONArray.getJSONObject(i17).optString("imgPath");
                if (!x8.K0(strOptString)) {
                    kotlin.jvm.internal.o.d(strOptString);
                    jSONObject2.put(strOptString, ((com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.l) envHandler).a(strOptString));
                }
            }
            jSONObject.put("imgLocalPathInfoMap", jSONObject2);
        }
        return jSONObject;
    }

    @Override // zx.n
    public boolean e() {
        return true;
    }
}
