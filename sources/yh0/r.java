package yh0;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.rtmp.ui.TXCloudVideoView;

/* loaded from: classes13.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final d0 f436906d;

    /* renamed from: e */
    public final ITXLivePlayListener f436907e;

    /* renamed from: f */
    public final TXCloudVideoView f436908f;

    /* renamed from: g */
    public final /* synthetic */ s f436909g;

    public r(s sVar, d0 d0Var, ITXLivePlayListener iTXLivePlayListener, TXCloudVideoView tXCloudVideoView) {
        this.f436909g = sVar;
        this.f436906d = d0Var;
        this.f436907e = iTXLivePlayListener;
        this.f436908f = tXCloudVideoView;
        if (sVar.f436928x != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("fromCustomRender", true);
            sVar.f436928x.onPlayEvent(999999, bundle);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        TXCloudVideoView tXCloudVideoView;
        c0 c0Var;
        String str = this.f436909g.f436911d;
        StringBuilder sb6 = new StringBuilder("mIsSetPlayerViewFirstRenderView callback ");
        d0 d0Var = this.f436906d;
        sb6.append(d0Var);
        m2.j(str, sb6.toString(), null);
        ITXLivePlayListener iTXLivePlayListener = this.f436907e;
        if (iTXLivePlayListener != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("fromCustomRender", true);
            iTXLivePlayListener.onPlayEvent(TXLiveConstants.PLAY_EVT_RENDER_FIRST_FRAME_ON_VIEW, bundle);
        }
        if (d0Var == null || (tXCloudVideoView = this.f436908f) == null) {
            return;
        }
        int iHashCode = tXCloudVideoView.hashCode();
        int i16 = d0Var.f436864b;
        if (iHashCode == i16 && (c0Var = d0Var.f436863a) != null) {
            ((xh0.m) c0Var).f423663a.invoke();
            return;
        }
        m2.j("ViewChangeFunction", "newViewCode: " + iHashCode + " bindViewCode = " + i16, null);
    }
}
