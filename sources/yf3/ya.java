package yf3;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.profile.ui.RecommendDeleteContactUI;
import com.tencent.mm.pluginsdk.ui.LoadingTipsView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import wf3.a;

/* loaded from: classes3.dex */
public final class ya implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecommendDeleteContactUI f436100d;

    public ya(RecommendDeleteContactUI recommendDeleteContactUI) {
        this.f436100d = recommendDeleteContactUI;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
        ArrayList arrayList;
        wf3.m mVar = (wf3.m) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendDeleteContactUI", "uiStates:" + mVar + ' ', null);
        boolean z16 = mVar instanceof wf3.k;
        RecommendDeleteContactUI recommendDeleteContactUI = this.f436100d;
        if (z16) {
            List<a> list = ((wf3.k) mVar).f391613a;
            int i16 = RecommendDeleteContactUI.B;
            recommendDeleteContactUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendDeleteContactUI", "notifyList() called with: dataList = " + list.size(), null);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (true ^ wk5.n0.K(((a) obj2).f391594a)) {
                    arrayList2.add(obj2);
                }
            }
            boolean zIsEmpty = arrayList2.isEmpty();
            mx4.b bVar = recommendDeleteContactUI.f145034t;
            boolean z17 = false;
            if (zIsEmpty) {
                View view = recommendDeleteContactUI.f145036v;
                if (view != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI", "notifyList", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI", "notifyList", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList(ph5.d0.q(list, 10));
                for (a aVar : list) {
                    mx4.a aVar2 = new mx4.a();
                    String str = aVar.f391594a;
                    kotlin.jvm.internal.o.g(str, "<set-?>");
                    aVar2.f307682d = str;
                    aVar2.f307683e = aVar.f391595b;
                    kotlin.jvm.internal.o.g(aVar.f391596c, "<set-?>");
                    arrayList5.add(aVar2);
                }
                arrayList4.addAll(arrayList5);
                bVar.f307687d = arrayList4;
                View view2 = recommendDeleteContactUI.f145036v;
                if (view2 != null) {
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList6.add(0);
                    Collections.reverse(arrayList6);
                    ie0.a.d(view2, arrayList6.toArray(), "com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI", "notifyList", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/RecommendDeleteContactUI", "notifyList", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                yw0.n nVar = recommendDeleteContactUI.f145035u;
                if (nVar != null) {
                    ((in.n0) nVar).b(bVar);
                }
            }
            boolean zO6 = recommendDeleteContactUI.O6();
            boolean z18 = !com.tencent.mm.sdk.platformtools.x8.K0(recommendDeleteContactUI.A.f391608f);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendDeleteContactUI", "notifyList() called with: isItemListNotEmpty = " + zO6 + " haveNextPage:" + z18, null);
            if (zO6 && z18) {
                z17 = true;
            }
            recommendDeleteContactUI.R6(z17);
            LoadingTipsView loadingTipsView = recommendDeleteContactUI.f145031q;
            if (loadingTipsView != null) {
                loadingTipsView.setVisibility(8);
            }
            recommendDeleteContactUI.Q6();
            List list2 = bVar.f307687d;
            if (list2 != null) {
                ArrayList arrayList7 = new ArrayList(ph5.d0.q(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList7.add(((mx4.a) it.next()).f307682d);
                }
                arrayList = new ArrayList();
                Iterator it5 = arrayList7.iterator();
                while (it5.hasNext()) {
                    Object next = it5.next();
                    if (!wk5.n0.K((String) next)) {
                        arrayList.add(next);
                    }
                }
            } else {
                arrayList = new ArrayList();
            }
            HashSet hashSet = recommendDeleteContactUI.f145032r;
            hashSet.addAll(arrayList);
            ArrayList arrayList8 = recommendDeleteContactUI.f145033s;
            arrayList8.clear();
            arrayList8.addAll(arrayList);
            Objects.toString(hashSet);
            Objects.toString(arrayList8);
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            qq1.c cVar = qq1.c.MainUI;
            ((kq1.a) vVar).qc(50112, "page_in", ph5.c1.j(new oh5.l("contacts_max_limit_sort_sessionid", recommendDeleteContactUI.N6()), new oh5.l("infrequentcontactsortpage_sessionid", recommendDeleteContactUI.f145040z), new oh5.l("infrequentcontactsortpage_recommend_user_cnt", Integer.valueOf(arrayList8.size()))), 32337);
        } else if (mVar instanceof wf3.j) {
            List list3 = ((wf3.j) mVar).f391612a;
            int i17 = RecommendDeleteContactUI.B;
            recommendDeleteContactUI.K6(list3);
        } else if (mVar instanceof wf3.l) {
            int i18 = RecommendDeleteContactUI.B;
            recommendDeleteContactUI.showLoading();
        }
        return oh5.f0.f319900a;
    }
}
