package zu1;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f447475d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f447476e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f447477f;

    public d(f fVar, byte[] bArr, long j16) {
        this.f447475d = fVar;
        this.f447476e = bArr;
        this.f447477f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        f fVar = this.f447475d;
        boolean zA = fVar.f447482c.a(this.f447476e, this.f447477f);
        m2.j(fVar.f447480a, "encodeRgbaFrame used " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + ", ret:" + zA, null);
    }
}
