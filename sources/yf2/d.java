package yf2;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class d extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f435358d;

    public d(e eVar) {
        this.f435358d = eVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        int iW;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/base/NearbyRVPositionHelper$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        o.g(recyclerView, "recyclerView");
        e eVar = this.f435358d;
        eVar.getClass();
        if (i16 != 0) {
            m2.j("NearbyRVPositionHelper", "handleOnScrollStateChanged return for newState:" + i16, null);
        } else {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager");
            FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = (FinderStaggeredGridLayoutManager) layoutManager;
            int i17 = eVar.f435359a;
            finderStaggeredGridLayoutManager.u(new int[i17]);
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            if (layoutManager2 instanceof StaggeredGridLayoutManager) {
                int[] iArr = new int[i17];
                ((StaggeredGridLayoutManager) layoutManager2).u(iArr);
                iW = iArr[0];
            } else {
                iW = layoutManager2 instanceof LinearLayoutManager ? ((LinearLayoutManager) layoutManager2).w() : 0;
            }
            eVar.f435360b = iW;
            View viewFindViewByPosition = finderStaggeredGridLayoutManager.findViewByPosition(iW);
            eVar.f435361c = viewFindViewByPosition != null ? viewFindViewByPosition.getTop() : 0;
            m2.j("NearbyRVPositionHelper", "computeRecyclerViewPosAndOffset position:" + eVar.f435360b + " offset:" + eVar.f435361c, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/base/NearbyRVPositionHelper$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/base/NearbyRVPositionHelper$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/base/NearbyRVPositionHelper$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
