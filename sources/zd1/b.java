package zd1;

import ah0.v;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class b extends f {
    public static final int CTRL_INDEX = 1290;
    public static final String NAME = "setScreenMode";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        c0 c0Var = (c0) lVar;
        String strOptString = jSONObject != null ? jSONObject.optString("screenMode") : null;
        if (strOptString == null || strOptString.length() == 0) {
            if (c0Var != null) {
                str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
                str2 = str != null ? str : "";
                String str3 = z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 101);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                c0Var.a(i16, u(str2, jSONObject2));
                return;
            }
            return;
        }
        v.V(new a(c0Var, o.b(strOptString, "fullScreen") ? com.tencent.mm.plugin.appbrand.widget.c0.f85812f : com.tencent.mm.plugin.appbrand.widget.c0.f85810d));
        if (c0Var != null) {
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str4 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i16, u(str2, jSONObject3));
        }
    }
}
