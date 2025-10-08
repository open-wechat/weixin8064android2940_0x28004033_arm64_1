package yx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes7.dex */
public final class g implements qy0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f440269a;

    public g(f fVar) {
        this.f440269a = fVar;
    }

    @Override // qy0.b
    public String a(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemToDisplay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$setAdapter$1");
        if (i16 < 0) {
            SnsMethodCalculate.markEndTimeMs("getItemToDisplay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$setAdapter$1");
            return "";
        }
        List listA = this.f440269a.a();
        if (listA.size() <= i16) {
            SnsMethodCalculate.markEndTimeMs("getItemToDisplay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$setAdapter$1");
            return "";
        }
        xx3.c cVar = (xx3.c) listA.get(i16);
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getLabel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickDataNode");
        SnsMethodCalculate.markEndTimeMs("getLabel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickDataNode");
        SnsMethodCalculate.markEndTimeMs("getItemToDisplay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$setAdapter$1");
        return cVar.f428228b;
    }

    @Override // qy0.b
    public Object getItem(int i16) {
        xx3.c cVar;
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$setAdapter$1");
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$setAdapter$1");
        f fVar = this.f440269a;
        if (fVar.a().size() > i16) {
            cVar = (xx3.c) fVar.a().get(i16);
            SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$setAdapter$1");
        } else {
            SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$setAdapter$1");
            cVar = null;
        }
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$setAdapter$1");
        return cVar;
    }

    @Override // qy0.b
    public int getItemsCount() {
        SnsMethodCalculate.markStartTimeMs("getItemsCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$setAdapter$1");
        int size = this.f440269a.a().size();
        SnsMethodCalculate.markEndTimeMs("getItemsCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$setAdapter$1");
        return size;
    }
}
