package zu1;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f447478d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f447479e;

    public e(f fVar, di5.a aVar) {
        this.f447478d = fVar;
        this.f447479e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        f fVar = this.f447478d;
        boolean zB = fVar.f447482c.b();
        m2.j(fVar.f447480a, "finishEncode used " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + ", ret:" + zB + ", totally used " + (SystemClock.elapsedRealtime() - fVar.f447483d) + "ms", null);
        fVar.f447481b.quit();
        di5.a aVar = this.f447479e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
