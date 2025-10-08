package zx;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlinx.coroutines.h2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ox.a2;
import ox.y1;
import wq4.sv5;

/* loaded from: classes.dex */
public final class t0 implements n {
    @Override // zx.n
    public e a() {
        e eVar = f.f447813a;
        return f.f447821i;
    }

    @Override // zx.n
    public boolean b() {
        return true;
    }

    @Override // zx.n
    public void c(int i16, Context context, JSONObject data, y1 callback, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            callback.a();
            return;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("type", 1);
        if (iOptInt == 3) {
            String strOptString = jSONObjectOptJSONObject.optString("url");
            String strOptString2 = jSONObjectOptJSONObject.optString("thumbUrl");
            String strOptString3 = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            Intent intent = new Intent();
            intent.putExtra("Ksnsupload_link", strOptString);
            intent.putExtra("Ksnsupload_type", 1);
            intent.putExtra("Ksnsupload_title", strOptString3);
            kotlin.jvm.internal.o.d(strOptString2);
            if (wk5.i0.w(strOptString2, "http://", false) || wk5.i0.w(strOptString2, "https://", false)) {
                intent.putExtra("Ksnsupload_imgurl", strOptString2);
            }
            intent.putExtra("KSnsUploadDisableLinkClick", true);
            intent.putExtra("need_result", true);
            if (context instanceof Activity) {
                ue.h.a(context).f(new bz.l(8229, callback));
                oq4.l.v(context, ".plugin.sns.ui.SnsUploadUI", intent, 8229);
                return;
            } else {
                oq4.l.u(context, ".plugin.sns.ui.SnsUploadUI", intent, null);
                callback.c(null);
                return;
            }
        }
        if (iOptInt != 4) {
            Context context2 = context == null ? a3.f181960a : context;
            kotlinx.coroutines.l.d(context2 instanceof androidx.lifecycle.y ? new LifecycleScope("MicroMsg.ShareTimelineEcsActionHandler", (androidx.lifecycle.y) context2, 0, 4, null) : h2.f293122d, null, null, new s0(jSONObjectOptJSONObject, r3.g(context2, context2.getString(R.string.f46576zq), false, 0, null), this, context, callback, jSONObject, null), 3, null);
            return;
        }
        String strOptString4 = jSONObjectOptJSONObject.optString("url");
        String strOptString5 = jSONObjectOptJSONObject.optString("thumbUrl");
        String strOptString6 = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString7 = jSONObjectOptJSONObject.optString("ecsJumpInfoBase64");
        sv5 sv5Var = new sv5();
        sv5Var.f410237d = strOptString7;
        Intent intent2 = new Intent();
        intent2.putExtra("sns_ecs_info", sv5Var.toByteArray());
        intent2.putExtra("Ksnsupload_link", strOptString4);
        intent2.putExtra("Ksnsupload_type", 46);
        intent2.putExtra("Ksnsupload_title", strOptString6);
        kotlin.jvm.internal.o.d(strOptString5);
        if (wk5.i0.w(strOptString5, "http://", false) || wk5.i0.w(strOptString5, "https://", false)) {
            intent2.putExtra("Ksnsupload_imgurl", strOptString5);
        }
        intent2.putExtra("KSnsUploadDisableLinkClick", true);
        intent2.putExtra("need_result", true);
        if (context instanceof Activity) {
            ue.h.a(context).f(new bz.l(8229, callback));
            oq4.l.v(context, ".plugin.sns.ui.SnsUploadUI", intent2, 8229);
        } else {
            oq4.l.u(context, ".plugin.sns.ui.SnsUploadUI", intent2, null);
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
        String strOptString = jSONObjectOptJSONObject.optString("imgPath");
        if (!x8.K0(strOptString)) {
            kotlin.jvm.internal.o.d(strOptString);
            String strA = ((com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.l) envHandler).a(strOptString);
            m2.j("MicroMsg.ShareTimelineEcsActionHandler", "EcsActionHandler_shareTimeline imgPath:" + strOptString + ", imgLocalPath:" + strA, null);
            jSONObject.put("imgLocalPath", strA);
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("imgPathList");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            JSONArray jSONArray = new JSONArray();
            int length = jSONArrayOptJSONArray.length();
            for (int i17 = 0; i17 < length; i17++) {
                String strOptString2 = jSONArrayOptJSONArray.optString(i17);
                kotlin.jvm.internal.o.d(strOptString2);
                jSONArray.put(((com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.l) envHandler).a(strOptString2));
            }
            jSONObject.put("imgLocalPathList", jSONArray);
        }
        String strOptString3 = jSONObjectOptJSONObject.optString("videoPath");
        if (!x8.K0(strOptString3)) {
            kotlin.jvm.internal.o.d(strOptString3);
            String strA2 = ((com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.l) envHandler).a(strOptString3);
            m2.j("MicroMsg.ShareTimelineEcsActionHandler", "EcsActionHandler_shareTimeline videoPath:" + strOptString3 + ", videoLocalPath:" + strA2, null);
            jSONObject.put("videoLocalPath", strA2);
        }
        String strOptString4 = jSONObjectOptJSONObject.optString("videoThumbPath");
        if (!x8.K0(strOptString4)) {
            kotlin.jvm.internal.o.d(strOptString4);
            String strA3 = ((com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.l) envHandler).a(strOptString4);
            m2.j("MicroMsg.ShareTimelineEcsActionHandler", "EcsActionHandler_shareTimeline videoThumbPath:" + strOptString4 + ", imgLocalPath:" + strA3, null);
            jSONObject.put("videoThumbLocalPath", strA3);
        }
        return jSONObject;
    }

    @Override // zx.n
    public boolean e() {
        return true;
    }
}
