package zy3;

import com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.u0;
import com.tencent.mm.plugin.sns.ui.improve.component.y1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import oh5.f0;

/* loaded from: classes4.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveDataUIC f448248d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ImproveDataUIC improveDataUIC) {
        super(1);
        this.f448248d = improveDataUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$changeToUnreadData$3");
        List it = (List) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$changeToUnreadData$3");
        kotlin.jvm.internal.o.g(it, "it");
        ImproveMainUIC improveMainUICC3 = ImproveDataUIC.C3(this.f448248d);
        improveMainUICC3.getClass();
        SnsMethodCalculate.markStartTimeMs("forceSmoothToPositionWithOffset", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        y1 y1VarI3 = improveMainUICC3.I3();
        y1VarI3.getClass();
        SnsMethodCalculate.markStartTimeMs("setOnUpdateCallback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsRecyclerAdapter");
        y1VarI3.I = null;
        SnsMethodCalculate.markEndTimeMs("setOnUpdateCallback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsRecyclerAdapter");
        improveMainUICC3.getRecycleView().post(new u0(improveMainUICC3));
        SnsMethodCalculate.markEndTimeMs("forceSmoothToPositionWithOffset", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$changeToUnreadData$3");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$changeToUnreadData$3");
        return f0Var;
    }
}
