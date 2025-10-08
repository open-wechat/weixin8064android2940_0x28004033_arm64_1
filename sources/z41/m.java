package z41;

import java.nio.ByteBuffer;
import java.security.KeyFactory;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableEntryException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import ph5.d0;
import ph5.n0;
import wk5.i0;

/* loaded from: classes8.dex */
public final class m {
    public m(kotlin.jvm.internal.i iVar) {
    }

    public final synchronized KeyStore a() {
        KeyStore keyStore = p.f441901n;
        if (keyStore != null) {
            kotlin.jvm.internal.o.d(keyStore);
            return keyStore;
        }
        KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
        keyStore2.load(null);
        p.f441901n = keyStore2;
        return keyStore2;
    }

    public final String b(com.tencent.mm.plugin.appbrand.jsapi.l env, String wxaKeyAlias) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(wxaKeyAlias, "wxaKeyAlias");
        StringBuilder sb6 = new StringBuilder();
        String appId = env.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        sb6.append("com.tencent.mm.plugin.appbrand.jsapi.crypto." + appId + ".key.");
        sb6.append(wxaKeyAlias);
        return sb6.toString();
    }

    public final KeyStore.Entry c(com.tencent.mm.plugin.appbrand.jsapi.l env, String keyAlias) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(keyAlias, "keyAlias");
        KeyStore.Entry entry = a().getEntry(b(env, keyAlias), null);
        kotlin.jvm.internal.o.f(entry, "getEntry(...)");
        return entry;
    }

    public final List d(com.tencent.mm.plugin.appbrand.jsapi.l env) throws KeyStoreException {
        String strSubstring;
        kotlin.jvm.internal.o.g(env, "env");
        KeyStore keyStoreA = a();
        String appId = env.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        String str = "com.tencent.mm.plugin.appbrand.jsapi.crypto." + appId + ".key.";
        Enumeration<String> enumerationAliases = keyStoreA.aliases();
        kotlin.jvm.internal.o.f(enumerationAliases, "aliases(...)");
        ArrayList<String> list = Collections.list(enumerationAliases);
        kotlin.jvm.internal.o.f(list, "list(...)");
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        for (String str2 : list) {
            kotlin.jvm.internal.o.d(str2);
            if (i0.w(str2, str, false)) {
                strSubstring = str2.substring(str.length());
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            } else {
                strSubstring = null;
            }
            arrayList.add(strSubstring);
        }
        return n0.T(arrayList);
    }

    public final KeyStore.PrivateKeyEntry e(com.tencent.mm.plugin.appbrand.jsapi.l env, String keyAlias) throws NoSuchAlgorithmException, n, KeyStoreException, UnrecoverableEntryException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(keyAlias, "keyAlias");
        KeyStore.Entry entryC = c(env, keyAlias);
        if (entryC instanceof KeyStore.PrivateKeyEntry) {
            return (KeyStore.PrivateKeyEntry) entryC;
        }
        throw new n(-1, "fail:keyalias not mapped to private key");
    }

    public final PrivateKey f(String algorithm, Object obj) throws InvalidKeySpecException, NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(algorithm, "algorithm");
        KeyFactory keyFactory = KeyFactory.getInstance(algorithm);
        if (obj instanceof ByteBuffer) {
            PrivateKey privateKeyGeneratePrivate = keyFactory.generatePrivate(new X509EncodedKeySpec(zc1.h.a((ByteBuffer) obj)));
            kotlin.jvm.internal.o.d(privateKeyGeneratePrivate);
            return privateKeyGeneratePrivate;
        }
        if (!(obj instanceof String)) {
            throw new IllegalArgumentException();
        }
        byte[] bytes = ((String) obj).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        PrivateKey privateKeyGeneratePrivate2 = keyFactory.generatePrivate(new X509EncodedKeySpec(bytes));
        kotlin.jvm.internal.o.d(privateKeyGeneratePrivate2);
        return privateKeyGeneratePrivate2;
    }

    public final PublicKey g(String algorithm, Object obj) throws InvalidKeySpecException, NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(algorithm, "algorithm");
        KeyFactory keyFactory = KeyFactory.getInstance(algorithm);
        if (obj instanceof ByteBuffer) {
            PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(zc1.h.a((ByteBuffer) obj)));
            kotlin.jvm.internal.o.d(publicKeyGeneratePublic);
            return publicKeyGeneratePublic;
        }
        if (!(obj instanceof String)) {
            throw new IllegalArgumentException();
        }
        byte[] bytes = ((String) obj).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        PublicKey publicKeyGeneratePublic2 = keyFactory.generatePublic(new X509EncodedKeySpec(bytes));
        kotlin.jvm.internal.o.d(publicKeyGeneratePublic2);
        return publicKeyGeneratePublic2;
    }
}
