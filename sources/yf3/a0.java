package yf3;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaEntryInfo;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.profile.ui.BizBindWxaInfoUI;
import com.tencent.rtmp.TXLiveConstants;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class a0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizBindWxaInfoUI f435363d;

    public a0(BizBindWxaInfoUI bizBindWxaInfoUI) {
        this.f435363d = bizBindWxaInfoUI;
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
        a.b("com/tencent/mm/plugin/profile/ui/BizBindWxaInfoUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        WxaAttributes$WxaEntryInfo wxaAttributes$WxaEntryInfo = (WxaAttributes$WxaEntryInfo) adapterView.getAdapter().getItem(i16);
        if (wxaAttributes$WxaEntryInfo == null) {
            a.h(this, "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = TXLiveConstants.PUSH_EVT_ROOM_USERLIST;
        appBrandStatObject.f82714g = this.f435363d.f144906f;
        com.tencent.mm.plugin.appbrand.service.b5 b5Var = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class);
        BizBindWxaInfoUI bizBindWxaInfoUI = this.f435363d;
        ((com.tencent.mm.plugin.appbrand.launching.oc) b5Var).Ba(bizBindWxaInfoUI, wxaAttributes$WxaEntryInfo.f73008d, null, 0, 0, null, appBrandStatObject, bizBindWxaInfoUI.f144907g);
        a.h(this, "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
