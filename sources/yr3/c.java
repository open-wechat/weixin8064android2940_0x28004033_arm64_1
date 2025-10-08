package yr3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import n04.w;

/* loaded from: classes4.dex */
public final class c implements w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f438994a;

    public c(d dVar) {
        this.f438994a = dVar;
    }

    @Override // n04.w
    public final void l(String str) {
        TimeLineObject timeLine;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem$playOnlineVideo$1");
        if (!x8.K0(str)) {
            SnsMethodCalculate.markStartTimeMs("access$getMSnsInfo$p", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
            d dVar = this.f438994a;
            SnsInfo snsInfo = dVar.E;
            SnsMethodCalculate.markEndTimeMs("access$getMSnsInfo$p", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
            if (o.b(str, (snsInfo == null || (timeLine = snsInfo.getTimeLine()) == null) ? null : timeLine.Id)) {
                SnsMethodCalculate.markStartTimeMs("access$showPauseIcon", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                dVar.k();
                SnsMethodCalculate.markEndTimeMs("access$showPauseIcon", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem$playOnlineVideo$1");
    }
}
