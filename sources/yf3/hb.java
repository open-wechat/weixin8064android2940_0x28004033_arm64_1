package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.RecommendDeleteContactUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class hb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecommendDeleteContactUI f435623d;

    public hb(RecommendDeleteContactUI recommendDeleteContactUI) {
        this.f435623d = recommendDeleteContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RecommendDeleteContactUI recommendDeleteContactUI = this.f435623d;
        if (!recommendDeleteContactUI.f145030p) {
            a.h(this, "com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        recommendDeleteContactUI.L6();
        recommendDeleteContactUI.P6(false);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("infrequentcontactsortpage_refresh_button", "view_clk", ph5.b1.d(new oh5.l("contacts_max_limit_sort_sessionid", recommendDeleteContactUI.N6())), 32337);
        a.h(this, "com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
