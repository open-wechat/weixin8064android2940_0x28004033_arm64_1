package z41;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.KeyAgreement;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes8.dex */
public final class s extends p {
    public static final int CTRL_INDEX = 1283;
    public static final String NAME = "cryptoExchangeKey";

    @Override // z41.p
    public Object C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, Continuation continuation) throws IllegalStateException, JSONException, InvalidKeySpecException, NoSuchAlgorithmException, n, InvalidKeyException, NoSuchProviderException {
        PrivateKey privateKeyF;
        String strOptString = jSONObject.optString("algorithm");
        String strOptString2 = jSONObject.optString("keyAlias");
        Object objOpt = jSONObject.opt("privateKey");
        Object objOpt2 = jSONObject.opt("publicKey");
        String str = kotlin.jvm.internal.o.b(strOptString, "ECDH") ? "EC" : strOptString;
        m mVar = p.f441897g;
        kotlin.jvm.internal.o.d(str);
        PublicKey publicKeyG = mVar.g(str, objOpt2);
        kotlin.jvm.internal.o.d(strOptString2);
        if (strOptString2.length() > 0) {
            privateKeyF = mVar.e(lVar, strOptString2).getPrivateKey();
        } else {
            if (!(objOpt != null)) {
                String str2 = TextUtils.isEmpty("fail:missing keyAlias or privateKey") ? "fail:jsapi invalid request data" : "fail:missing keyAlias or privateKey";
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 101);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                String strU = u(str2, jSONObject2);
                kotlin.jvm.internal.o.f(strU, "makeReturnJson(...)");
                return strU;
            }
            privateKeyF = mVar.f(str, objOpt);
        }
        KeyAgreement keyAgreement = KeyAgreement.getInstance(strOptString, "AndroidKeyStore");
        try {
            keyAgreement.init(privateKeyF);
            keyAgreement.doPhase(publicKeyG, true);
            String strW = w(lVar, f51.f.f225946a, c1.h(new oh5.l("key", keyAgreement.generateSecret())));
            kotlin.jvm.internal.o.f(strW, "makeReturnJsonWithNativeBuffer(...)");
            return strW;
        } catch (InvalidKeyException e17) {
            m2.s("MicroMsg.AppBrand.JsApiCryptoExchangeKey", "keyAgreement.init fail " + e17.getMessage(), null);
            throw new n(f51.f.f225951f, "fail:ecdh not supported");
        }
    }
}
