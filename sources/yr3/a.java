package yr3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a implements xv3.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f438992a;

    public a(View view) {
        this.f438992a = view;
    }

    @Override // xv3.e
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem$initCommonShakeLogic$1");
        View view = this.f438992a;
        if (view != null) {
            view.performClick();
        }
        SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem$initCommonShakeLogic$1");
    }
}
