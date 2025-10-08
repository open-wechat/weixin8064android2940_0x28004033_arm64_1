package z90;

import android.content.Context;
import bv4.w;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import pk0.f0;

@cv4.b
/* loaded from: classes8.dex */
public final class n extends w implements aa0.r {

    /* renamed from: d, reason: collision with root package name */
    public g34.e f442872d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicInteger f442873e = new AtomicInteger(0);

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f442874f = new HashMap();

    public synchronized void aa() {
        m2.j("MicroMsg.MagicGameLoadingFeatureService", "[gameload] forceStop", null);
        g34.e eVar = this.f442872d;
        if (eVar != null) {
            f0 f0Var = eVar.f235862z;
            if (f0Var != null) {
                eVar.c0(f0Var.f327876e);
            }
            eVar.f235862z = null;
        }
        g34.e eVar2 = this.f442872d;
        if (eVar2 != null) {
            eVar2.I();
        }
        synchronized (this.f442874f) {
            this.f442874f.clear();
        }
        this.f442872d = null;
    }

    public void da(String key, String appId, String value) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(value, "value");
        m2.j("MicroMsg.MagicGameLoadingFeatureService", "[gameload] sendEvent key:" + key + ",appId:" + appId, null);
        lf0.g gVar = new lf0.g();
        gVar.h("appId", appId);
        gVar.h(ConstantsKinda.INTENT_LITEAPP_EXTRA_DATA, value);
        g34.e eVar = this.f442872d;
        if (eVar != null) {
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            eVar.d0(key, string);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        aa();
    }
}
