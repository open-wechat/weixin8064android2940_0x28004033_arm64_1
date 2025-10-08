package z41;

import java.security.KeyStore;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class p extends com.tencent.mm.plugin.appbrand.jsapi.f {

    /* renamed from: g */
    public static final m f441897g = new m(null);

    /* renamed from: h */
    public static final String[] f441898h = {"ECB", "CBC", "CTR", "GCM"};

    /* renamed from: i */
    public static final String[] f441899i = {"AES"};

    /* renamed from: m */
    public static final String[] f441900m = {"RSA", "EC"};

    /* renamed from: n */
    public static KeyStore f441901n;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l env, JSONObject data, int i16) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        kotlinx.coroutines.l.d(y0.b(), p1.f293214a, null, new o(this, env, data, i16, null), 2, null);
    }

    public abstract Object C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, Continuation continuation);
}
