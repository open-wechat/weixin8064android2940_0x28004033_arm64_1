package zk1;

import com.tencent.mm.plugin.brandservice.ui.timeline.video.lite.VideoLiteControBar;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes14.dex */
public class a implements d4 {

    /* renamed from: d */
    public final /* synthetic */ VideoLiteControBar f445369d;

    public a(VideoLiteControBar videoLiteControBar) {
        this.f445369d = videoLiteControBar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        VideoLiteControBar videoLiteControBar = this.f445369d;
        videoLiteControBar.setVisibility(8);
        videoLiteControBar.H.d();
        return false;
    }
}
