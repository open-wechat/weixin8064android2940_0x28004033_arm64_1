package z41;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.KeyStore;
import java.security.KeyStoreException;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class z extends p {
    public static final int CTRL_INDEX = 1287;
    public static final String NAME = "cryptoRemoveKey";

    @Override // z41.p
    public Object C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, Continuation continuation) throws JSONException, KeyStoreException {
        String strOptString = jSONObject.optString("keyAlias");
        m2.j("MicroMsg.AppBrand.JsApiCryptoRemoveKey", "keyAlias=" + strOptString, null);
        if (x8.K0(strOptString)) {
            String str = TextUtils.isEmpty("fail:missing keyAlias") ? "fail:jsapi invalid request data" : "fail:missing keyAlias";
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            String strU = u(str, jSONObject2);
            kotlin.jvm.internal.o.f(strU, "makeReturnJson(...)");
            return strU;
        }
        m mVar = p.f441897g;
        KeyStore keyStoreA = mVar.a();
        try {
            kotlin.jvm.internal.o.d(strOptString);
            keyStoreA.deleteEntry(mVar.b(lVar, strOptString));
            String str3 = TextUtils.isEmpty(null) ? "ok" : null;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            String strU2 = u(str3, jSONObject3);
            kotlin.jvm.internal.o.d(strU2);
            return strU2;
        } catch (KeyStoreException unused) {
            String str5 = TextUtils.isEmpty("fail:remove key fail") ? "fail:internal error" : "fail:remove key fail";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 4);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            String strU3 = u(str5, jSONObject4);
            kotlin.jvm.internal.o.d(strU3);
            return strU3;
        }
    }
}
