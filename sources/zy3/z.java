package zy3;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class z implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveDataUIC f448289d;

    public z(ImproveDataUIC improveDataUIC) {
        this.f448289d = improveDataUIC;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$setupLiveList$1");
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$setupLiveList$1");
        int iOrdinal = ((qb3.o) obj).f335231a.ordinal();
        if (iOrdinal == 0 || iOrdinal == 2) {
            ImproveDataUIC improveDataUIC = this.f448289d;
            int size = improveDataUIC.F3().f143239o.size();
            if (size == 0) {
                ImproveDataUIC.C3(improveDataUIC).F3(2147483645);
            } else {
                ImproveDataUIC.C3(improveDataUIC).F3(2147483646);
                if (size == 1) {
                    ImproveDataUIC.C3(improveDataUIC).Q3();
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$setupLiveList$1");
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$setupLiveList$1");
    }
}
