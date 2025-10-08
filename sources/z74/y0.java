package z74;

import android.media.AudioTrack;
import com.tencent.mm.sdk.platformtools.m2;
import f74.v4;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f442562d;

    public y0(a1 a1Var) {
        this.f442562d = a1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        a1 a1Var = this.f442562d;
        if (a1Var.f442394d != null) {
            try {
                if (a1Var.f442403p == null && ((ArrayList) a1Var.f442395e).isEmpty()) {
                    int i16 = a1Var.f442407t;
                    byte[] bArr = new byte[i16];
                    for (int i17 = 0; i17 < i16; i17++) {
                        bArr[i17] = 0;
                    }
                    AudioTrack audioTrack = a1Var.f442394d;
                    kotlin.jvm.internal.o.d(audioTrack);
                    int iWrite = audioTrack.write(bArr, 0, i16, 1);
                    if (iWrite < 0) {
                        m2.j(a1Var.f442413z, "AudioTrack write silence failed: " + iWrite, null);
                    }
                }
                AudioTrack audioTrack2 = a1Var.f442394d;
                if (audioTrack2 != null) {
                    audioTrack2.play();
                }
                m2.j(a1Var.f442413z, "AudioTrack started playing", null);
                a1Var.o0(r0.f442533f);
                a1Var.A = true;
            } catch (IllegalStateException e16) {
                v4.f(a1Var.f442413z, "AudioTrack play error: " + e16.getMessage());
            } catch (Exception e17) {
                m2.j(a1Var.f442413z, "AudioTrack play failed: Exception", e17);
            }
        }
    }
}
