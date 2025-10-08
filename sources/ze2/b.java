package ze2;

import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import we2.u0;
import xm2.ia;
import xm2.o9;

/* loaded from: classes2.dex */
public final class b implements ia {

    /* renamed from: d */
    public final /* synthetic */ FinderVideoLayout f444409d;

    public b(FinderVideoLayout finderVideoLayout) {
        this.f444409d = finderVideoLayout;
    }

    @Override // xm2.ia
    public void g(boolean z16) {
        boolean z17 = u0.f391426a.h() || z16;
        FinderVideoLayout finderVideoLayout = this.f444409d;
        if (finderVideoLayout.isMute != z17) {
            finderVideoLayout.setMute(z17);
            o9 videoView = finderVideoLayout.getVideoView();
            if (videoView != null) {
                videoView.setMute(z17);
            }
        }
    }
}
