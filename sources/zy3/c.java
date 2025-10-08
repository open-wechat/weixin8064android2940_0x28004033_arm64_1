package zy3;

import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class c implements kt4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c f448240d = new c();

    @Override // at4.a
    public void onChanged(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$Companion$1");
        kt4.c it = (kt4.c) obj;
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$Companion$1");
        kotlin.jvm.internal.o.g(it, "it");
        d dVar = ImproveDataUIC.f158985r;
        SnsMethodCalculate.markStartTimeMs("access$getEnableUpdateResumeDate$cp", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        boolean z16 = ImproveDataUIC.f158989v;
        SnsMethodCalculate.markEndTimeMs("access$getEnableUpdateResumeDate$cp", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        if (z16) {
            d dVar2 = ImproveDataUIC.f158985r;
            SnsMethodCalculate.markStartTimeMs("access$updateResumeData", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$Companion");
            dVar2.a(it);
            SnsMethodCalculate.markEndTimeMs("access$updateResumeData", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$Companion$1");
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$Companion$1");
    }
}
