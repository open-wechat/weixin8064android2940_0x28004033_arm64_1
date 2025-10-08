package yc4;

import android.media.MediaCodecList;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class u implements Runnable {
    public u(v vVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.SubCoreVoip", "makeCameraCache getCodecCountCache", null);
        tn.q qVar = tn.q.f365960a;
        try {
            m2.j("MicroMsg.PluginCamera", "initCodecCount start", null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            MediaCodecList.getCodecCount();
            m2.j("MicroMsg.PluginCamera", "initCodecCount end, duration : " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        } catch (Exception unused) {
            m2.e("MicroMsg.PluginCamera", "initCodecCount error", null);
        }
        tn.q.f365960a.e();
    }
}
