package zu1;

import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f447473d;

    /* renamed from: e */
    public final /* synthetic */ boolean f447474e;

    public c(f fVar, boolean z16) {
        this.f447473d = fVar;
        this.f447474e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f447473d;
        boolean zInit = fVar.f447482c.init();
        String str = fVar.f447480a;
        StringBuilder sb6 = new StringBuilder("init encoder, outputGif: ");
        boolean z16 = this.f447474e;
        sb6.append(z16);
        sb6.append(" ret: ");
        sb6.append(zInit);
        m2.j(str, sb6.toString(), null);
        if (!zInit) {
            if (z16) {
                m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markGifInitFailed", null);
                g0.INSTANCE.B(1012L, 33L, 1L);
            } else {
                m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markWxamInitFailed", null);
                g0.INSTANCE.B(1012L, 32L, 1L);
            }
        }
        boolean z17 = x8.f182599a;
        fVar.f447483d = SystemClock.elapsedRealtime();
    }
}
