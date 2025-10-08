package yf3;

import android.view.View;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.profile.ui.BizBindWxaInfoPreference;
import com.tencent.rtmp.TXLiveConstants;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizBindWxaInfoPreference f436061d;

    public x(BizBindWxaInfoPreference bizBindWxaInfoPreference) {
        this.f436061d = bizBindWxaInfoPreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/BizBindWxaInfoPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        if (tag == null || !(tag instanceof String)) {
            a.h(this, "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = TXLiveConstants.PUSH_EVT_ROOM_USERLIST;
        BizBindWxaInfoPreference bizBindWxaInfoPreference = this.f436061d;
        appBrandStatObject.f82714g = bizBindWxaInfoPreference.N.field_username;
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ba(bizBindWxaInfoPreference.f186180d, (String) tag, null, 0, 0, null, appBrandStatObject, bizBindWxaInfoPreference.N.field_appId);
        a.h(this, "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
