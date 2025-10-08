package zh3;

import android.media.MediaFormat;
import android.os.SystemClock;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import om0.b1;

/* loaded from: classes13.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a0 f444906d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(a0 a0Var) {
        super(0);
        this.f444906d = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("runAudioMix, mixType:");
        a0 a0Var = this.f444906d;
        int i16 = a0Var.f444821c;
        sb6.append(i16);
        String string = sb6.toString();
        String str = a0Var.f444831m;
        m2.j(str, string, null);
        if (i16 == 1) {
            b1.d(a0Var.f444839u, null, 0L, 0L, 6, null);
            a0Var.g(false);
        } else if (ph5.c0.i(2, 3).contains(Integer.valueOf(i16))) {
            try {
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                gm0.d0 d0Var = new gm0.d0(i16, a0Var.f444827i, 1, new y(a0Var));
                a0Var.f444838t = d0Var;
                km0.a aVar = a0Var.f444840v;
                b1 b1Var = a0Var.f444839u;
                d0Var.j(null, aVar, b1Var.f320679a, b1Var.f320680b);
                km0.a aVar2 = a0Var.f444840v;
                MediaFormat mediaFormat = aVar2 != null ? aVar2.f291471f : null;
                kotlin.jvm.internal.o.d(mediaFormat);
                if (!mediaFormat.containsKey(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE)) {
                    mediaFormat.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, a0Var.f444826h);
                }
                mediaFormat.setInteger("channel-count", 1);
                gm0.d0 d0Var2 = a0Var.f444838t;
                if (d0Var2 != null) {
                    d0Var2.k(mediaFormat);
                }
                gm0.d0 d0Var3 = a0Var.f444838t;
                if (d0Var3 != null) {
                    d0Var3.m(new z(a0Var, jElapsedRealtime));
                }
            } catch (Exception e16) {
                m2.n(str, e16, "mix audio error: " + e16.getMessage(), new Object[0]);
                a0Var.g(false);
            }
        } else if (i16 == 0) {
            a0Var.g(false);
        }
        return oh5.f0.f319900a;
    }
}
