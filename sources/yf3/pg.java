package yf3;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaEntryInfo;
import com.tencent.mm.plugin.profile.ui.WxaBindBizInfoUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class pg implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaBindBizInfoUI f435835d;

    public pg(WxaBindBizInfoUI wxaBindBizInfoUI) {
        this.f435835d = wxaBindBizInfoUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/WxaBindBizInfoUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        WxaAttributes$WxaEntryInfo wxaAttributes$WxaEntryInfo = (WxaAttributes$WxaEntryInfo) adapterView.getAdapter().getItem(i16);
        if (wxaAttributes$WxaEntryInfo == null) {
            a.h(this, "com/tencent/mm/plugin/profile/ui/WxaBindBizInfoUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", wxaAttributes$WxaEntryInfo.f73008d);
        intent.putExtra("key_start_biz_profile_from_app_brand_profile", true);
        intent.putExtra("key_use_new_contact_profile", true);
        intent.putExtra("force_get_contact", true);
        oq4.l.j(this.f435835d, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        a.h(this, "com/tencent/mm/plugin/profile/ui/WxaBindBizInfoUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
