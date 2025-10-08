package yx3;

import android.content.Context;
import androidx.lifecycle.g0;
import androidx.lifecycle.j0;
import com.tencent.mm.picker.base.view.WheelView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f440270a;

    /* renamed from: b, reason: collision with root package name */
    public final j0 f440271b;

    /* renamed from: c, reason: collision with root package name */
    public final WheelView f440272c;

    /* renamed from: d, reason: collision with root package name */
    public final j0 f440273d;

    /* renamed from: e, reason: collision with root package name */
    public f f440274e;

    public h(Context context, j0 bindData, WheelView wheelView, int i16, i iVar) {
        wheelView = (i16 & 4) != 0 ? new WheelView(context) : wheelView;
        o.g(context, "context");
        o.g(bindData, "bindData");
        o.g(wheelView, "wheelView");
        this.f440270a = context;
        this.f440271b = bindData;
        this.f440272c = wheelView;
        this.f440273d = new j0();
        wheelView.setOnItemSelectedListener(new d(this));
        bindData.observeForever(new e(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final xx3.c a(yx3.h r5, int r6) {
        /*
            java.lang.String r0 = "access$getDataNode"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r5.getClass()
            java.lang.String r2 = "getDataNode"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            yx3.f r5 = r5.f440274e
            r3 = 0
            if (r5 == 0) goto L34
            java.util.List r5 = r5.a()
            if (r5 == 0) goto L34
            int r4 = r5.size()
            if (r4 <= r6) goto L22
            r4 = 1
            goto L23
        L22:
            r4 = 0
        L23:
            if (r4 == 0) goto L26
            goto L27
        L26:
            r5 = r3
        L27:
            if (r5 == 0) goto L34
            java.lang.Object r5 = r5.get(r6)
            xx3.c r5 = (xx3.c) r5
            if (r5 != 0) goto L32
            goto L34
        L32:
            r3 = r5
            goto L3c
        L34:
            java.lang.String r5 = "PickerWheelView"
            java.lang.String r6 = "onItemSelectedListener error: cannot find selectItem!"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r6, r3)
        L3c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: yx3.h.a(yx3.h, int):xx3.c");
    }

    public final g0 b() {
        SnsMethodCalculate.markStartTimeMs("getSelectedItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController");
        j0 j0Var = this.f440273d;
        SnsMethodCalculate.markEndTimeMs("getSelectedItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController");
        return j0Var;
    }

    public final WheelView c() {
        SnsMethodCalculate.markStartTimeMs("getWheelView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController");
        SnsMethodCalculate.markEndTimeMs("getWheelView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController");
        return this.f440272c;
    }
}
