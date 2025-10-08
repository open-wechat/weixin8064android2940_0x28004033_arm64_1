package yx3;

import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import ph5.p0;

/* loaded from: classes7.dex */
public final class a implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f440256d;

    public a(j0 j0Var) {
        this.f440256d = j0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.MultiPickerWheelViewController$createBindLiveData$1");
        xx3.c cVar = (xx3.c) obj;
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.MultiPickerWheelViewController$createBindLiveData$1");
        List listA = cVar != null ? cVar.a() : null;
        if (listA == null) {
            listA = p0.f327427d;
        }
        this.f440256d.setValue(new f(cVar, listA, 0, 0, 12, null));
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.MultiPickerWheelViewController$createBindLiveData$1");
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.MultiPickerWheelViewController$createBindLiveData$1");
    }
}
