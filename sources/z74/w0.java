package z74;

import android.media.AudioTrack;
import f74.v4;

/* loaded from: classes14.dex */
public final class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f442556d;

    public w0(a1 a1Var) {
        this.f442556d = a1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        a1 a1Var = this.f442556d;
        AudioTrack audioTrack = a1Var.f442394d;
        if (audioTrack != null) {
            r0 r0Var = a1Var.f442410w;
            r0 r0Var2 = r0.f442533f;
            if (r0Var != r0Var2) {
                try {
                    audioTrack.play();
                    a1Var.o0(r0Var2);
                } catch (IllegalStateException e16) {
                    v4.f(a1Var.f442413z, "AudioTrack resume error: " + e16.getMessage());
                }
            }
        }
    }
}
