package yf3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.RecommendDeleteContactUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mx4.a;

/* loaded from: classes3.dex */
public final class kb implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecommendDeleteContactUI f435701d;

    public kb(int i16, RecommendDeleteContactUI recommendDeleteContactUI) {
        this.f435701d = recommendDeleteContactUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (menuItem.getItemId() == 1) {
            RecommendDeleteContactUI recommendDeleteContactUI = this.f435701d;
            List list = recommendDeleteContactUI.f145034t.f307687d;
            if (list != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : list) {
                    if (((a) obj).f307684f) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = new ArrayList(ph5.d0.q(arrayList3, 10));
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    arrayList.add(((a) it.next()).f307682d);
                }
            } else {
                arrayList = new ArrayList();
            }
            ArrayList arrayList4 = arrayList;
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("infrequentcontactsortpage_delete_ack", "view_clk", ph5.c1.j(new oh5.l("contacts_max_limit_sort_sessionid", recommendDeleteContactUI.N6()), new oh5.l("infrequentcontactsortpage_sessionid", recommendDeleteContactUI.f145040z), new oh5.l("infrequentcontactsortpage_recommend_user_cnt", Integer.valueOf(recommendDeleteContactUI.f145033s.size())), new oh5.l("delete_user_cnt", Integer.valueOf(arrayList4.size())), new oh5.l("delete_user_list", ph5.n0.e0(arrayList4, "#", null, null, 0, null, null, 62, null))), 32337);
            wf3.f fVar = recommendDeleteContactUI.A;
            List list2 = recommendDeleteContactUI.f145034t.f307687d;
            if (list2 != null) {
                ArrayList arrayList5 = new ArrayList();
                for (Object obj2 : list2) {
                    if (((a) obj2).f307684f) {
                        arrayList5.add(obj2);
                    }
                }
                arrayList2 = new ArrayList(ph5.d0.q(arrayList5, 10));
                Iterator it5 = arrayList5.iterator();
                while (it5.hasNext()) {
                    arrayList2.add(((a) it5.next()).f307682d);
                }
            } else {
                arrayList2 = null;
            }
            fVar.B3(new wf3.g(arrayList2));
        }
    }
}
