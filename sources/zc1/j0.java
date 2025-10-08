package zc1;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes8.dex */
public final class j0 extends q3 {
    public final boolean b(Runnable runnable, long j16) {
        return super.postDelayed(runnable, j16);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3, xd5.a
    public Looper getLooper() {
        throw new UnsupportedOperationException();
    }
}
