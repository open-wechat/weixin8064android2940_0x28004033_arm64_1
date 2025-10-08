package yx3;

import androidx.lifecycle.j0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes7.dex */
public final class d implements ry0.b {

    /* renamed from: a */
    public final /* synthetic */ h f440263a;

    public d(h hVar) {
        this.f440263a = hVar;
    }

    @Override // ry0.b
    public final void onItemSelected(int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemSelected", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$1");
        SnsMethodCalculate.markStartTimeMs("access$get_selectedItem$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController");
        h hVar = this.f440263a;
        j0 j0Var = hVar.f440273d;
        SnsMethodCalculate.markEndTimeMs("access$get_selectedItem$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController");
        j0Var.setValue(h.a(hVar, i16));
        SnsMethodCalculate.markEndTimeMs("onItemSelected", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$1");
    }
}
