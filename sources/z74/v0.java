package z74;

import android.media.AudioTrack;
import com.tencent.mm.sdk.platformtools.m2;
import f74.v4;

/* loaded from: classes14.dex */
public final class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a1 f442554d;

    public v0(a1 a1Var) {
        this.f442554d = a1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        a1 a1Var = this.f442554d;
        String str = a1Var.f442413z;
        AudioTrack audioTrack = a1Var.f442394d;
        if (audioTrack != null) {
            try {
                m2.j(str, "releaseAudioTrack", null);
                audioTrack.setPlaybackPositionUpdateListener(null);
                audioTrack.stop();
            } catch (Exception e16) {
                v4.f(str, "releaseAudioTrack stop failed: " + e16.getMessage());
            }
            try {
                audioTrack.release();
            } catch (Exception e17) {
                v4.f(str, "releaseAudioTrack stop failed: " + e17.getMessage());
            }
            a1Var.f442394d = null;
        }
    }
}
