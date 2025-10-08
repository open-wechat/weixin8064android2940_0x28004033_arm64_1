package yx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final xx3.c f440265a;

    /* renamed from: b, reason: collision with root package name */
    public final List f440266b;

    /* renamed from: c, reason: collision with root package name */
    public final int f440267c;

    /* renamed from: d, reason: collision with root package name */
    public final int f440268d;

    public f(xx3.c cVar, List items, int i16, int i17, int i18, i iVar) {
        i16 = (i18 & 4) != 0 ? -1 : i16;
        i17 = (i18 & 8) != 0 ? 1 : i17;
        o.g(items, "items");
        this.f440265a = cVar;
        this.f440266b = items;
        this.f440267c = i16;
        this.f440268d = i17;
    }

    public final List a() {
        SnsMethodCalculate.markStartTimeMs("getItems", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$PickerData");
        SnsMethodCalculate.markEndTimeMs("getItems", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController$PickerData");
        return this.f440266b;
    }
}
