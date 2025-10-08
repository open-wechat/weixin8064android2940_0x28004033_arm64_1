package yx3;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class b implements k0 {

    /* renamed from: d */
    public final /* synthetic */ c f440257d;

    public b(c cVar) {
        this.f440257d = cVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.MultiPickerWheelViewController$initCallbacks$1$1");
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.MultiPickerWheelViewController$initCallbacks$1$1");
        SnsMethodCalculate.markStartTimeMs("access$getCallbacks$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.MultiPickerWheelViewController");
        c cVar = this.f440257d;
        List list = cVar.f440262e;
        SnsMethodCalculate.markEndTimeMs("access$getCallbacks$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.MultiPickerWheelViewController");
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((l) it.next()).invoke(cVar.a());
        }
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.MultiPickerWheelViewController$initCallbacks$1$1");
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.MultiPickerWheelViewController$initCallbacks$1$1");
    }
}
