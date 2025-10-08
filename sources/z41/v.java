package z41;

import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.o;
import oh5.f0;
import z41.h;
import z41.i;

/* loaded from: classes8.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f441908d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f441909e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        super(0);
        this.f441908d = lVar;
        this.f441909e = str;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.lifecycle.o lifecycle;
        androidx.lifecycle.y lifecycleOwner = this.f441908d.getLifecycleOwner();
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            final String str = this.f441909e;
            lifecycle.a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.appbrand.jsapi.crypto.JsApiCryptoOpen$invoke$manager$1$1$1
                @l0(m.ON_DESTROY)
                public final void onDestroyed() {
                    h hVar = i.f441881b;
                    String appId = str;
                    o.f(appId, "$appId");
                    ReentrantLock reentrantLock = i.f441882c;
                    reentrantLock.lock();
                    try {
                    } finally {
                        reentrantLock.unlock();
                    }
                }
            });
        }
        return f0.f319900a;
    }
}
