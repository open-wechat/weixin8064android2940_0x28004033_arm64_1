package ym2;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.t2;
import c75.s0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import sf2.f1;

/* loaded from: classes2.dex */
public final class e extends t2 {

    /* renamed from: d */
    public final /* synthetic */ RecyclerView f437793d;

    /* renamed from: e */
    public final /* synthetic */ n f437794e;

    public e(RecyclerView recyclerView, n nVar) {
        this.f437793d = recyclerView;
        this.f437794e = nVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/autoplay/FinderFeedSelectorAdapter$bindPrepareFeedListener$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView recyclerView2 = this.f437793d;
        RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int iW = linearLayoutManager != null ? linearLayoutManager.w() : -1;
        if (i16 == 0) {
            n nVar = this.f437794e;
            if (((Boolean) ((oh5.n) nVar.f437822l).getValue()).booleanValue() && !((Boolean) ((oh5.n) nVar.f437823m).getValue()).booleanValue()) {
                int iA = n.f437809s.a(iW, nVar.f437818h);
                h3 h3VarP0 = recyclerView2.p0(iA, false);
                s0 s0Var = h3VarP0 instanceof s0 ? (s0) h3VarP0 : null;
                if ((s0Var != null ? s0Var.f20435i : null) instanceof f1) {
                    m2.j(nVar.f437811a, "onScrollStateChanged: pre render live feed, curPos=" + iW + ", nextPos=" + iA, null);
                    nVar.c("NextLiveIdle", iW, true);
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/video/autoplay/FinderFeedSelectorAdapter$bindPrepareFeedListener$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
                    return;
                }
            }
            nVar.c("ScrollIdle", iW, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/autoplay/FinderFeedSelectorAdapter$bindPrepareFeedListener$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/autoplay/FinderFeedSelectorAdapter$bindPrepareFeedListener$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/autoplay/FinderFeedSelectorAdapter$bindPrepareFeedListener$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
