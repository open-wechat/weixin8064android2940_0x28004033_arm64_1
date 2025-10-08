package ys3;

import com.tencent.mm.autogen.events.SnsAdVideoBonusSceneEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import nx3.b;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a */
    public volatile boolean f439219a;

    public a(b bVar) {
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("sendMessage", "com.tencent.mm.plugin.sns.ad.landingpage.helper.video.VideoCompletionMessageHelper");
        if (this.f439219a) {
            new SnsAdVideoBonusSceneEvent().e();
        }
        this.f439219a = false;
        SnsMethodCalculate.markEndTimeMs("sendMessage", "com.tencent.mm.plugin.sns.ad.landingpage.helper.video.VideoCompletionMessageHelper");
    }
}
