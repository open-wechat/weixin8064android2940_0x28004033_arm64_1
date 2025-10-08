package zb1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.share.widget.WxaShareMessagePage;
import java.util.ArrayList;
import vt0.m0;

/* loaded from: classes14.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WxaShareMessagePage f443344d;

    public a(WxaShareMessagePage wxaShareMessagePage) {
        this.f443344d = wxaShareMessagePage;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/share/widget/WxaShareMessagePage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m0 m0Var = this.f443344d.f83666q;
        if (m0Var != null) {
            m0Var.b();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/share/widget/WxaShareMessagePage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
