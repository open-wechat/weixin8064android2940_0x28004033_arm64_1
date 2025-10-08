package yh0;

import android.os.Bundle;
import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f436866d;

    public f(h hVar) {
        this.f436866d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f436866d;
        if (hVar.I != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("fromCustomRender", true);
            hVar.I.onPlayEvent(TXLiveConstants.PLAY_EVT_RENDER_FIRST_FRAME_ON_VIEW, bundle);
        }
    }
}
