package yf3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.RecommendDeleteContactUI;
import ie0.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class gb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecommendDeleteContactUI f435568d;

    public gb(RecommendDeleteContactUI recommendDeleteContactUI) {
        this.f435568d = recommendDeleteContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array = arrayList2.toArray();
        arrayList2.clear();
        a.b("com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RecommendDeleteContactUI.B;
        RecommendDeleteContactUI recommendDeleteContactUI = this.f435568d;
        recommendDeleteContactUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendDeleteContactUI", "showDeleteTipsBottomSheet() called", null);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) recommendDeleteContactUI.getContext(), 1, true);
        i1Var.f198461i = new jb(recommendDeleteContactUI, 1);
        i1Var.q(recommendDeleteContactUI.getContext().getResources().getString(R.string.mf_), 17, 0);
        i1Var.f198469q = new kb(1, recommendDeleteContactUI);
        i1Var.u();
        List list = recommendDeleteContactUI.f145034t.f307687d;
        if (list != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                if (((mx4.a) obj).f307684f) {
                    arrayList3.add(obj);
                }
            }
            arrayList = new ArrayList(ph5.d0.q(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList.add(((mx4.a) it.next()).f307682d);
            }
        } else {
            arrayList = new ArrayList();
        }
        ArrayList arrayList4 = arrayList;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("infrequentcontactsortpage_delete_button", "view_clk", ph5.c1.j(new oh5.l("contacts_max_limit_sort_sessionid", recommendDeleteContactUI.N6()), new oh5.l("infrequentcontactsortpage_sessionid", recommendDeleteContactUI.f145040z), new oh5.l("infrequentcontactsortpage_recommend_user_cnt", Integer.valueOf(recommendDeleteContactUI.f145033s.size())), new oh5.l("delete_user_cnt", Integer.valueOf(arrayList4.size())), new oh5.l("delete_user_list", ph5.n0.e0(arrayList4, "#", null, null, 0, null, null, 62, null))), 32337);
        a.h(this, "com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
