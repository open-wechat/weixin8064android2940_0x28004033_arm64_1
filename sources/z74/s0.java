package z74;

import android.media.AudioTrack;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f442547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f442548e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f442549f;

    public s0(a1 a1Var, byte[] bArr, boolean z16) {
        this.f442547d = a1Var;
        this.f442548e = bArr;
        this.f442549f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArr = this.f442548e;
        a1 a1Var = this.f442547d;
        a1Var.f442396f.lock();
        try {
            String str = a1Var.f442413z;
            StringBuilder sb6 = new StringBuilder("playbackHeadPosition: ");
            AudioTrack audioTrack = a1Var.f442394d;
            sb6.append(audioTrack != null ? Integer.valueOf(audioTrack.getPlaybackHeadPosition()) : null);
            m2.j(str, sb6.toString(), null);
            boolean z16 = !(bArr.length == 0);
            boolean z17 = this.f442549f;
            if (z16) {
                ((ArrayList) a1Var.f442395e).add(bArr);
                m2.j(a1Var.f442413z, "enqueueBuffer " + bArr.length + ' ' + z17, null);
            }
            a1Var.f442402o = z17;
            if (z17) {
                int length = a1Var.f442406s + bArr.length;
                a1Var.f442406s = length;
                if (length > a1Var.f442405r) {
                    a1Var.f442397g.signalAll();
                    a1Var.f442406s = 0;
                }
            } else {
                a1Var.f442397g.signalAll();
                a1Var.f442406s = 0;
            }
            a1Var.f442396f.unlock();
        } catch (Throwable th6) {
            a1Var.f442396f.unlock();
            throw th6;
        }
    }
}
