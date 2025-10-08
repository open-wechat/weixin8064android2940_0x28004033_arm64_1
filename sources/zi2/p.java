package zi2;

import android.os.SystemClock;
import ap.k0;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;
import wq4.al2;

/* loaded from: classes2.dex */
public final class p implements g {

    /* renamed from: f, reason: collision with root package name */
    public static int f445056f = 180000;

    /* renamed from: d, reason: collision with root package name */
    public long f445057d = SystemClock.uptimeMillis();

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f445058e = new AtomicBoolean(false);

    @Override // zi2.g
    public void B() {
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119276w7).getValue()).p()).intValue() == 0) {
            m2.s("PreloadGlobalInfoCGIFetcher", "fetch return for disable", null);
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.f445057d;
        if (jUptimeMillis < f445056f) {
            m2.s("PreloadGlobalInfoCGIFetcher", "fetch return for invalid interval:" + jUptimeMillis + " < " + f445056f, null);
            return;
        }
        AtomicBoolean atomicBoolean = this.f445058e;
        if (atomicBoolean.get()) {
            m2.s("PreloadGlobalInfoCGIFetcher", "fetch return for isRequesting", null);
            return;
        }
        m2.j("PreloadGlobalInfoCGIFetcher", "fetch start", null);
        bv4.m mVarC = n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        new zo.n0(new al2()).j().i(new k0(new n(this), new o(this)));
        atomicBoolean.set(true);
    }

    @Override // zi2.g
    public void l() {
        this.f445057d = SystemClock.uptimeMillis();
    }
}
