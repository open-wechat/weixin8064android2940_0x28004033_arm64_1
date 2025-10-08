package zl2;

import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.finder.redpacket.FinderRedPacketScaleLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import wq4.yt5;

/* loaded from: classes2.dex */
public final class b0 extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f446048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderRedPacketScaleLayoutManager f446049e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Button f446050f;

    public b0(f0 f0Var, FinderRedPacketScaleLayoutManager finderRedPacketScaleLayoutManager, Button button) {
        this.f446048d = f0Var;
        this.f446049e = finderRedPacketScaleLayoutManager;
        this.f446050f = button;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uic/FinderPostRedPackCoverUIC$showRedPackCoverDialog$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            FinderRedPacketScaleLayoutManager finderRedPacketScaleLayoutManager = this.f446049e;
            f0 f0Var = this.f446048d;
            int iB3 = f0.B3(f0Var, finderRedPacketScaleLayoutManager);
            if (iB3 >= 0 && iB3 < f0Var.f446067e.size()) {
                Object obj = f0Var.f446067e.get(iB3);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                this.f446050f.setEnabled(((yt5) obj).getInteger(2) > 0);
            }
            WxRecyclerAdapter wxRecyclerAdapter = f0Var.f446071i;
            if (wxRecyclerAdapter != null) {
                int i17 = 0;
                for (Object obj2 : wxRecyclerAdapter.getData()) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    ((wj2.a) obj2).f392505e = iB3 == i17;
                    i17 = i18;
                }
                wxRecyclerAdapter.notifyDataSetChanged();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uic/FinderPostRedPackCoverUIC$showRedPackCoverDialog$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uic/FinderPostRedPackCoverUIC$showRedPackCoverDialog$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uic/FinderPostRedPackCoverUIC$showRedPackCoverDialog$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
