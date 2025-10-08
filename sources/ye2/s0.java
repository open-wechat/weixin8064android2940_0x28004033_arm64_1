package ye2;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.ph;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMProcessBar;
import java.util.ArrayList;
import java.util.Collections;
import s65.q3;

/* loaded from: classes2.dex */
public final class s0 extends ph {

    /* renamed from: e */
    public boolean f435211e;

    /* renamed from: f */
    public final /* synthetic */ f1 f435212f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(f1 f1Var, FinderRefreshLayout finderRefreshLayout) {
        super(finderRefreshLayout);
        this.f435212f = f1Var;
        kotlin.jvm.internal.o.d(finderRefreshLayout);
        this.f435211e = true;
    }

    @Override // com.tencent.mm.plugin.finder.view.ph
    public void b() {
        f1 f1Var = this.f435212f;
        int iE = ((p0) f1Var.f435131e).e();
        m2.j("Finder.MegaVideoViewCallback", "updateState data size = " + iE, null);
        oh5.g gVar = f1Var.f435136m;
        if (iE <= 0) {
            View view = (View) ((oh5.n) gVar).getValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/megavideo/topstory/flow/contract/MegaVideoViewCallback$getIViewCallback$1", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/contract/MegaVideoViewCallback$getIViewCallback$1", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = (View) ((oh5.n) gVar).getValue();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/megavideo/topstory/flow/contract/MegaVideoViewCallback$getIViewCallback$1", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/contract/MegaVideoViewCallback$getIViewCallback$1", "updateState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        f1Var.e().setVisibility(8);
    }

    @Override // com.tencent.mm.plugin.finder.view.ph, s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        RecyclerView recyclerView;
        super.onItemRangeChanged(i16, i17);
        if (!this.f435211e || i17 <= 0) {
            return;
        }
        this.f435211e = false;
        f1 f1Var = this.f435212f;
        Activity context = f1Var.f435130d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(jz.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        h42.n nVarM3 = ((jz) c1VarA).M3(-1);
        if (nVarM3 == null || (recyclerView = f1Var.f().getRecyclerView()) == null) {
            return;
        }
        new h42.h(nVarM3).onScrollStateChanged(recyclerView, 5);
        m2.j("Finder.MegaVideoViewCallback", "first item change,positionStart=" + i16 + ",itemCount=" + i17, null);
    }

    @Override // com.tencent.mm.plugin.finder.view.ph, s65.p1
    public void onPreFinishLoadMore(q3 reason) {
        View view;
        kotlin.jvm.internal.o.g(reason, "reason");
        super.onPreFinishLoadMore(reason);
        if (reason.f352595h <= 0) {
            MMProcessBar mMProcessBar = null;
            m2.j("Finder.MegaVideoViewCallback", "no more loadMore data!", null);
            i75.c loadMoreFooter = this.f435212f.f().getLoadMoreFooter();
            if (loadMoreFooter != null && (view = loadMoreFooter.getView()) != null) {
                mMProcessBar = (MMProcessBar) view.findViewById(R.id.ilh);
            }
            if (mMProcessBar == null) {
                return;
            }
            mMProcessBar.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.ph, s65.p1
    public void onPreFinishRefresh(q3 reason) {
        View view;
        kotlin.jvm.internal.o.g(reason, "reason");
        super.onPreFinishRefresh(reason);
        if (reason.f352595h <= 0) {
            MMProcessBar mMProcessBar = null;
            m2.j("Finder.MegaVideoViewCallback", "no more refresh data!", null);
            i75.d refreshHeader = this.f435212f.f().getRefreshHeader();
            if (refreshHeader != null && (view = refreshHeader.getView()) != null) {
                mMProcessBar = (MMProcessBar) view.findViewById(R.id.lr5);
            }
            if (mMProcessBar == null) {
                return;
            }
            mMProcessBar.setVisibility(8);
        }
    }
}
