package zk1;

import com.tencent.mm.plugin.brandservice.ui.timeline.video.lite.VideoLiteControBar;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes14.dex */
public class b implements d4 {

    /* renamed from: d */
    public final /* synthetic */ VideoLiteControBar f445370d;

    public b(VideoLiteControBar videoLiteControBar) {
        this.f445370d = videoLiteControBar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16 = VideoLiteControBar.U;
        return this.f445370d.k();
    }
}
