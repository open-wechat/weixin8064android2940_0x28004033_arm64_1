package ye2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d1 extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f435123d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f435124e;

    public d1(kotlin.jvm.internal.f0 f0Var, f1 f1Var) {
        this.f435123d = f0Var;
        this.f435124e = f1Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/megavideo/topstory/flow/contract/MegaVideoViewCallback$rv$2$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            kotlin.jvm.internal.f0 f0Var = this.f435123d;
            if (f0Var.f292775d > 0) {
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                oh5.l lVar = new oh5.l("page_name", "TopStoryFinderLongVideoListPage");
                qq1.c cVar = qq1.c.MainUI;
                oh5.l lVar2 = new oh5.l("page_id", 50030);
                f1 f1Var = this.f435124e;
                ((kq1.a) vVar).Qb("page_slide_down", null, ph5.c1.j(lVar, lVar2, new oh5.l("finder_context_id", ((p0) f1Var.f435131e).f435181b), new oh5.l("comment_scene", 281), new oh5.l("finder_username", ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(f1Var.getActivity()))), 1, true);
            }
            f0Var.f292775d = 0;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/contract/MegaVideoViewCallback$rv$2$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/megavideo/topstory/flow/contract/MegaVideoViewCallback$rv$2$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        this.f435123d.f292775d += i17;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/contract/MegaVideoViewCallback$rv$2$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
