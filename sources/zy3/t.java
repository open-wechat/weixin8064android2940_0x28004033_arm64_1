package zy3;

import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class t implements kt4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveDataUIC f448275d;

    public t(ImproveDataUIC improveDataUIC) {
        this.f448275d = improveDataUIC;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$observeDBChangeEvent$1");
        kt4.c event = (kt4.c) obj;
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$observeDBChangeEvent$1");
        kotlin.jvm.internal.o.g(event, "event");
        SnsMethodCalculate.markStartTimeMs("access$handleDBEvent", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        this.f448275d.I3(event);
        SnsMethodCalculate.markEndTimeMs("access$handleDBEvent", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$observeDBChangeEvent$1");
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$observeDBChangeEvent$1");
    }
}
