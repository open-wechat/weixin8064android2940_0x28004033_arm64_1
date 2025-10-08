package z74;

import android.media.AudioTrack;
import f74.v4;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f442564d;

    public z0(a1 a1Var) {
        this.f442564d = a1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1 a1Var = this.f442564d;
        if (a1Var.f442394d == null) {
            return;
        }
        try {
            if (a1Var.f442403p == null) {
                a1Var.f442403p = a1.g0(a1Var);
                a1Var.f442404q = 0;
            }
            byte[] bArr = a1Var.f442403p;
            if (bArr != null) {
                if ((!(bArr.length == 0)) && !a1Var.f442401n) {
                    int i16 = a1Var.f442407t / 3;
                    int length = bArr.length;
                    int i17 = a1Var.f442404q;
                    int i18 = length - i17;
                    if (i18 > i16) {
                        AudioTrack audioTrack = a1Var.f442394d;
                        iWrite = audioTrack != null ? audioTrack.write(bArr, i17, i16, 1) : -1;
                        if (iWrite > 0) {
                            a1Var.f442404q += iWrite;
                            return;
                        }
                        return;
                    }
                    if (i18 > 0) {
                        AudioTrack audioTrack2 = a1Var.f442394d;
                        if (audioTrack2 != null) {
                            iWrite = audioTrack2.write(bArr, i17, i18, 1);
                        }
                    } else {
                        iWrite = 0;
                    }
                    if (iWrite >= 0) {
                        a1Var.f442404q = 0;
                        a1Var.f442403p = null;
                    }
                    if (a1Var.f442402o) {
                        return;
                    }
                    ((rd5.t0) rd5.t0.f344539d).h(new z0(a1Var), a1Var.f442413z);
                    return;
                }
            }
            if (a1Var.f442402o || !((ArrayList) a1Var.f442395e).isEmpty() || a1Var.f442401n) {
                return;
            }
            a1Var.o0(r0.f442535h);
        } catch (Exception e16) {
            v4.f(a1Var.f442413z, "AudioTrack write exception: " + e16.getMessage());
        }
    }
}
