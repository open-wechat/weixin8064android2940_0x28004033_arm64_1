package z41;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f441892d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f441893e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f441894f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONObject f441895g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f441896h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, Continuation continuation) {
        super(2, continuation);
        this.f441893e = pVar;
        this.f441894f = lVar;
        this.f441895g = jSONObject;
        this.f441896h = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f441893e, this.f441894f, this.f441895g, this.f441896h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        String str;
        String str2;
        String str3;
        Object objC;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f441892d;
        int i17 = this.f441896h;
        p pVar = this.f441893e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f441894f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                JSONObject jSONObject = this.f441895g;
                this.f441892d = 1;
                objC = pVar.C(lVar, jSONObject, this);
                if (objC == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objC = obj;
            }
            lVar.a(i17, (String) objC);
        } catch (IllegalArgumentException unused) {
            pVar.getClass();
            str3 = TextUtils.isEmpty("fail:invalid argument") ? "fail:jsapi invalid request data" : "fail:invalid argument";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i17, pVar.u(str3, jSONObject2));
        } catch (InvalidKeyException e17) {
            m2.n("MicroMsg.AppBrand.JsApiCryptoBase", e17, "invalid key", new Object[0]);
            pVar.getClass();
            str3 = TextUtils.isEmpty("fail:invalid key") ? "fail:jsapi invalid request data" : "fail:invalid key";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            lVar.a(i17, pVar.u(str3, jSONObject3));
        } catch (KeyStoreException e19) {
            m2.n("MicroMsg.AppBrand.JsApiCryptoBase", e19, "KeyStore.getInstance fail", new Object[0]);
            pVar.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 4);
            } catch (Exception e26) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
            }
            lVar.a(i17, pVar.u(str2, jSONObject4));
        } catch (NoSuchAlgorithmException e27) {
            m2.n("MicroMsg.AppBrand.JsApiCryptoBase", e27, "no algorithm", new Object[0]);
            pVar.getClass();
            str3 = TextUtils.isEmpty("fail:no such algorithm") ? "fail:jsapi invalid request data" : "fail:no such algorithm";
            String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject5 = new JSONObject();
            try {
                jSONObject5.put("errno", 101);
            } catch (Exception e28) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e28);
            }
            lVar.a(i17, pVar.u(str3, jSONObject5));
        } catch (CertificateException e29) {
            m2.n("MicroMsg.AppBrand.JsApiCryptoBase", e29, "CertificateFactory.getInstance fail", new Object[0]);
            pVar.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject6 = new JSONObject();
            try {
                jSONObject6.put("errno", 4);
            } catch (Exception e36) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e36);
            }
            lVar.a(i17, pVar.u(str2, jSONObject6));
        } catch (n e37) {
            lVar.a(i17, pVar.q(null, e37.f441891d, null));
        } catch (Throwable th6) {
            m2.n("MicroMsg.AppBrand.JsApiCryptoBase", th6, "jsapicrypto fail", new Object[0]);
            pVar.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject7 = new JSONObject();
            try {
                jSONObject7.put("errno", 4);
            } catch (Exception e38) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e38);
            }
            lVar.a(i17, pVar.u(str2, jSONObject7));
        }
        return f0.f319900a;
    }
}
