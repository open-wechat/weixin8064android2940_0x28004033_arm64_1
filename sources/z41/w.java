package z41;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.UnrecoverableEntryException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;
import wk5.n0;

/* loaded from: classes8.dex */
public final class w extends p {
    public static final int CTRL_INDEX = 1285;
    public static final String NAME = "cryptoOpen";

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0223  */
    @Override // z41.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object C(com.tencent.mm.plugin.appbrand.jsapi.l r24, org.json.JSONObject r25, kotlin.coroutines.Continuation r26) throws org.json.JSONException, javax.crypto.NoSuchPaddingException, java.security.spec.InvalidKeySpecException, java.security.NoSuchAlgorithmException, z41.n, java.security.InvalidKeyException, java.security.KeyStoreException, java.security.UnrecoverableEntryException, java.security.InvalidAlgorithmParameterException {
        /*
            Method dump skipped, instructions count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z41.w.C(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String D(String str) {
        return !n0.A(str, "-", false, 2, null) ? "" : (String) n0.b0(str, new String[]{"-"}, false, 0, 6, null).get(1);
    }

    public final g E(com.tencent.mm.plugin.appbrand.jsapi.l env, int i16, JSONObject jSONObject, Map map) throws NoSuchPaddingException, InvalidKeySpecException, NoSuchAlgorithmException, n, InvalidKeyException, KeyStoreException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        String str;
        Key keyF;
        Key keyG;
        IvParameterSpec ivParameterSpec;
        AlgorithmParameterSpec gCMParameterSpec;
        byte[] bArrA;
        String strOptString = jSONObject.optString("algorithm");
        String strOptString2 = jSONObject.optString("keyAlias");
        Object objOpt = jSONObject.opt("key");
        Object objOpt2 = jSONObject.opt("publicKey");
        Object objOpt3 = jSONObject.opt("iv");
        int iOptInt = jSONObject.optInt("tagLength");
        kotlin.jvm.internal.o.d(strOptString2);
        boolean z16 = strOptString2.length() > 0;
        m mVar = p.f441897g;
        f51.d dVar = f51.f.f225952g;
        if (z16) {
            KeyStore.Entry entryC = mVar.c(env, strOptString2);
            if (entryC instanceof KeyStore.SecretKeyEntry) {
                keyG = ((KeyStore.SecretKeyEntry) entryC).getSecretKey();
            } else {
                if (!(entryC instanceof KeyStore.PrivateKeyEntry)) {
                    throw new n(dVar, "fail:invalid keyAlias");
                }
                keyG = ((KeyStore.PrivateKeyEntry) entryC).getPrivateKey();
            }
            str = strOptString2;
        } else {
            boolean z17 = objOpt2 != null;
            String[] strArr = p.f441900m;
            str = strOptString2;
            String[] strArr2 = p.f441899i;
            if (!z17) {
                if (!(objOpt != null)) {
                    throw new n(dVar, "fail:missing keyAlias or privateKey");
                }
                if (ph5.z.E(strArr2, strOptString)) {
                    kotlin.jvm.internal.o.d(strOptString);
                    if (objOpt instanceof ByteBuffer) {
                        keyF = new SecretKeySpec(zc1.h.a((ByteBuffer) objOpt), strOptString);
                    } else {
                        if (!(objOpt instanceof String)) {
                            throw new IllegalArgumentException();
                        }
                        try {
                            keyF = new SecretKeySpec(Base64.decode((String) objOpt, 0), strOptString);
                        } catch (IllegalArgumentException unused) {
                            throw new n(-1, "fail:invalid key");
                        }
                    }
                } else {
                    if (!ph5.z.E(strArr, strOptString)) {
                        throw new n(dVar, "fail:invalid algorithm");
                    }
                    kotlin.jvm.internal.o.d(strOptString);
                    keyF = mVar.f(strOptString, objOpt);
                }
                keyG = keyF;
            } else {
                if (ph5.z.E(strArr2, strOptString)) {
                    throw new n(dVar, "fail:symmetric algorithm does not support publicKey");
                }
                if (!ph5.z.E(strArr, strOptString)) {
                    throw new n(dVar, "fail:invalid algorithm");
                }
                kotlin.jvm.internal.o.d(strOptString);
                keyG = mVar.g(strOptString, objOpt2);
            }
        }
        try {
            kotlin.jvm.internal.o.d(strOptString);
            Cipher cipher = Cipher.getInstance(F(strOptString));
            if (ph5.z.E(new String[]{"CBC", "GCM"}, D(strOptString))) {
                if (objOpt3 instanceof ByteBuffer) {
                    bArrA = zc1.h.a((ByteBuffer) objOpt3);
                } else {
                    if (objOpt3 != null) {
                        throw new n(dVar, "fail:invalid iv");
                    }
                    SecureRandom secureRandom = new SecureRandom();
                    String strD = D(strOptString);
                    byte[] bArr = new byte[kotlin.jvm.internal.o.b(strD, "CBC") ? 16 : kotlin.jvm.internal.o.b(strD, "GCM") ? 12 : 0];
                    secureRandom.nextBytes(bArr);
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    kotlin.jvm.internal.o.f(byteBufferWrap, "wrap(...)");
                    map.put("iv", byteBufferWrap);
                    bArrA = bArr;
                }
                kotlin.jvm.internal.o.d(bArrA);
                String strD2 = D(strOptString);
                if (kotlin.jvm.internal.o.b(strD2, "CBC")) {
                    ivParameterSpec = new IvParameterSpec(bArrA);
                    gCMParameterSpec = ivParameterSpec;
                } else {
                    if (kotlin.jvm.internal.o.b(strD2, "GCM")) {
                        if (iOptInt < 0) {
                            throw new n(dVar, "fail:invalid tagLength");
                        }
                        gCMParameterSpec = new GCMParameterSpec(iOptInt, bArrA);
                    }
                    ivParameterSpec = null;
                    gCMParameterSpec = ivParameterSpec;
                }
            } else {
                ivParameterSpec = null;
                gCMParameterSpec = ivParameterSpec;
            }
            try {
                cipher.init(i16, keyG, gCMParameterSpec);
                return new c(cipher);
            } catch (InvalidAlgorithmParameterException e16) {
                m2.n("MicroMsg.AppBrand.JsApiCryptoOpen", e16, "invalid spec " + gCMParameterSpec, new Object[0]);
                throw new n(dVar, "fail:invalid iv/tagLength");
            } catch (InvalidKeyException e17) {
                StringBuilder sb6 = new StringBuilder("invalid key ");
                kotlin.jvm.internal.o.g(env, "env");
                StringBuilder sb7 = new StringBuilder();
                String appId = env.getAppId();
                kotlin.jvm.internal.o.f(appId, "getAppId(...)");
                sb7.append("com.tencent.mm.plugin.appbrand.jsapi.crypto." + appId + ".key.");
                sb7.append(str);
                sb6.append(sb7.toString());
                m2.n("MicroMsg.AppBrand.JsApiCryptoOpen", e17, sb6.toString(), new Object[0]);
                throw new n(dVar, "fail:invalid key");
            }
        } catch (NoSuchAlgorithmException e18) {
            m2.n("MicroMsg.AppBrand.JsApiCryptoOpen", e18, "NoSuchAlgorithm", new Object[0]);
            throw new n(dVar, "fail:no such algorithm");
        }
    }

    public final String F(String str) throws NoSuchAlgorithmException {
        if (!n0.A(str, "-", false, 2, null)) {
            return str;
        }
        List listB0 = n0.b0(str, new String[]{"-"}, false, 0, 6, null);
        if (listB0.size() != 2) {
            throw new NoSuchAlgorithmException("invalid algorithm");
        }
        if (ph5.z.E(p.f441899i, listB0.get(0)) && ph5.z.E(p.f441898h, listB0.get(1))) {
            return ((String) listB0.get(0)) + '/' + ((String) listB0.get(1)) + '/' + ((kotlin.jvm.internal.o.b(listB0.get(0), "AES") && kotlin.jvm.internal.o.b(listB0.get(1), "GCM")) ? "NoPadding" : "PKCS7Padding");
        }
        if (!kotlin.jvm.internal.o.b(listB0.get(0), "RSA")) {
            throw new NoSuchAlgorithmException("invalid algorithm");
        }
        return ((String) listB0.get(0)) + '/' + ((String) listB0.get(1)) + "/NoPadding";
    }
}
