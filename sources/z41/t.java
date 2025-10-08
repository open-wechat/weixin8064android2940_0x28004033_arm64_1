package z41;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.text.TextUtils;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKeyFactory;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;
import wk5.n0;

/* loaded from: classes8.dex */
public final class t extends p {
    public static final int CTRL_INDEX = 1282;
    public static final String NAME = "cryptoGenerateKey";

    @Override // z41.p
    public Object C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, Continuation continuation) throws JSONException, InvalidKeySpecException, NoSuchAlgorithmException, n, NoSuchProviderException, InvalidAlgorithmParameterException {
        ArrayList arrayList;
        String str;
        boolean z16;
        Integer[] numArr;
        if (((ArrayList) p.f441897g.d(lVar)).size() > 20) {
            throw new n(f51.i.f225978b);
        }
        String strOptString = jSONObject.optString("algorithm");
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        int iOptInt = jSONObject.optInt("keySize", 256);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("blockModes");
        if (jSONArrayOptJSONArray != null) {
            arrayList = new ArrayList();
            ys4.b bVar = new ys4.b(jSONArrayOptJSONArray);
            while (bVar.hasNext()) {
                Object next = bVar.next();
                if (next instanceof String) {
                    arrayList.add(next);
                }
            }
        } else {
            arrayList = new ArrayList();
        }
        ArrayList arrayList2 = arrayList;
        kotlin.jvm.internal.o.d(strOptString);
        if (n0.A(strOptString, "-", false, 2, null)) {
            List listB0 = n0.b0(strOptString, new String[]{"-"}, false, 0, 6, null);
            arrayList2.addAll(listB0.subList(1, listB0.size()));
            strOptString = (String) listB0.get(0);
        }
        m2.j("MicroMsg.AppBrand.JsApiCryptoGenerateKey", "genkey alg=" + strOptString + " blockModes=" + arrayList2 + " keyAlias=" + string + " keySize=" + iOptInt, null);
        StringBuilder sb6 = new StringBuilder();
        String appId = lVar.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        StringBuilder sb7 = new StringBuilder("com.tencent.mm.plugin.appbrand.jsapi.crypto.");
        sb7.append(appId);
        sb7.append(".key.");
        sb6.append(sb7.toString());
        sb6.append(string);
        String string2 = sb6.toString();
        kotlin.jvm.internal.o.d(strOptString);
        String str2 = "doPerform, isInsideSecureHardware: ";
        if (ph5.z.E(p.f441899i, strOptString)) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Iterator it5 = it;
                String str3 = (String) it.next();
                String str4 = str2;
                if (!ph5.z.E(p.f441898h, str3)) {
                    String str5 = "fail:invalid block mode " + str3;
                    str = TextUtils.isEmpty(str5) ? "fail:jsapi invalid request data" : str5;
                    String str6 = str == null ? "" : str;
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("errno", 101);
                    } catch (Exception e16) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                    }
                    String strU = u(str6, jSONObject2);
                    kotlin.jvm.internal.o.f(strU, "makeReturnJson(...)");
                    return strU;
                }
                it = it5;
                str2 = str4;
            }
            String[] strArr = (String[]) arrayList2.toArray(new String[0]);
            KeyGenerator keyGenerator = KeyGenerator.getInstance(strOptString, "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(string2, 15).setKeySize(iOptInt).setBlockModes((String[]) Arrays.copyOf(strArr, strArr.length)).setRandomizedEncryptionRequired(false).setEncryptionPaddings("NoPadding", "PKCS7Padding").build());
            KeySpec keySpec = SecretKeyFactory.getInstance(strOptString).getKeySpec(keyGenerator.generateKey(), KeyInfo.class);
            kotlin.jvm.internal.o.e(keySpec, "null cannot be cast to non-null type android.security.keystore.KeyInfo");
            boolean zIsInsideSecureHardware = ((KeyInfo) keySpec).isInsideSecureHardware();
            m2.j("MicroMsg.AppBrand.JsApiCryptoGenerateKey", str2 + zIsInsideSecureHardware, null);
            HashMap mapH = c1.h(new oh5.l("keyAlias", string), new oh5.l("inSecureHardware", Boolean.valueOf(zIsInsideSecureHardware)));
            String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
            mapH.put("errno", 0);
            String strT = t("ok", mapH);
            kotlin.jvm.internal.o.f(strT, "makeReturnJson(...)");
            return strT;
        }
        if (!ph5.z.E(p.f441900m, strOptString)) {
            String strConcat = "fail:invalid algorithm ".concat(strOptString);
            str = TextUtils.isEmpty(strConcat) ? "fail:jsapi invalid request data" : strConcat;
            String str9 = str == null ? "" : str;
            String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            String strU2 = u(str9, jSONObject3);
            kotlin.jvm.internal.o.f(strU2, "makeReturnJson(...)");
            return strU2;
        }
        if (kotlin.jvm.internal.o.b(strOptString, "EC")) {
            numArr = new Integer[]{224, 256, 384, 521};
            z16 = false;
        } else if (kotlin.jvm.internal.o.b(strOptString, "RSA")) {
            z16 = false;
            numArr = new Integer[]{512, 1024, 2048, 4096};
        } else {
            z16 = false;
            numArr = new Integer[0];
        }
        if (!ph5.z.E(numArr, Integer.valueOf(iOptInt))) {
            m2.j("MicroMsg.AppBrand.JsApiCryptoGenerateKey", "invalid keysize " + iOptInt, null);
            throw new n(-1, "fail:invalid keysize");
        }
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(strOptString, "AndroidKeyStore");
        KeyGenParameterSpec.Builder digests = new KeyGenParameterSpec.Builder(string2, 15).setKeySize(iOptInt).setRandomizedEncryptionRequired(z16).setEncryptionPaddings("NoPadding", "PKCS7Padding", "PKCS1Padding", "OAEPPadding").setSignaturePaddings("PKCS1", "PSS").setDigests("MD5", "SHA-1", "SHA-224", "SHA-256", "SHA-384", AndroidUtilsLight.DIGEST_ALGORITHM_SHA512);
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 28) {
            digests.setIsStrongBoxBacked(false);
        }
        if (i16 >= 31) {
            digests.setMaxUsageCount(-1);
        }
        keyPairGenerator.initialize(digests.build());
        KeyPair keyPairGenKeyPair = keyPairGenerator.genKeyPair();
        KeySpec keySpec2 = KeyFactory.getInstance(strOptString).getKeySpec(keyPairGenKeyPair.getPrivate(), KeyInfo.class);
        kotlin.jvm.internal.o.e(keySpec2, "null cannot be cast to non-null type android.security.keystore.KeyInfo");
        boolean zIsInsideSecureHardware2 = ((KeyInfo) keySpec2).isInsideSecureHardware();
        m2.j("MicroMsg.AppBrand.JsApiCryptoGenerateKey", "doPerform, isInsideSecureHardware: " + zIsInsideSecureHardware2, null);
        String strW = w(lVar, f51.f.f225946a, c1.h(new oh5.l("publicKey", ByteBuffer.wrap(keyPairGenKeyPair.getPublic().getEncoded())), new oh5.l("keyAlias", string), new oh5.l("inSecureHardware", Boolean.valueOf(zIsInsideSecureHardware2))));
        kotlin.jvm.internal.o.f(strW, "makeReturnJsonWithNativeBuffer(...)");
        return strW;
    }
}
