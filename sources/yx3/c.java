package yx3;

import android.content.Context;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class c implements xx3.b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f440258a;

    /* renamed from: b, reason: collision with root package name */
    public final xx3.a f440259b;

    /* renamed from: c, reason: collision with root package name */
    public final LinearLayout f440260c;

    /* renamed from: d, reason: collision with root package name */
    public final List f440261d;

    /* renamed from: e, reason: collision with root package name */
    public final List f440262e;

    /* JADX WARN: Removed duplicated region for block: B:29:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c(android.content.Context r26, xx3.a r27) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yx3.c.<init>(android.content.Context, xx3.a):void");
    }

    public List a() {
        String strB;
        SnsMethodCalculate.markStartTimeMs("getSelectedItems", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.MultiPickerWheelViewController");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f440261d).iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            hVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getCurrentPickItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController");
            xx3.c cVar = (xx3.c) hVar.b().getValue();
            String str = "";
            if (cVar == null || (strB = cVar.b()) == null) {
                strB = "";
            }
            xx3.c cVar2 = (xx3.c) hVar.b().getValue();
            if (cVar2 != null) {
                SnsMethodCalculate.markStartTimeMs("getLabel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickDataNode");
                SnsMethodCalculate.markEndTimeMs("getLabel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.PickDataNode");
                String str2 = cVar2.f428228b;
                if (str2 != null) {
                    str = str2;
                }
            }
            xx3.d dVar = new xx3.d(strB, str);
            SnsMethodCalculate.markEndTimeMs("getCurrentPickItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.PickerWheelViewController");
            arrayList.add(dVar);
        }
        SnsMethodCalculate.markEndTimeMs("getSelectedItems", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.wheelpickerview.view.MultiPickerWheelViewController");
        return arrayList;
    }
}
