package ym2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f437796d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f437797e;

    public g(n nVar, RecyclerView recyclerView) {
        this.f437796d = nVar;
        this.f437797e = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderVideoLayout finderVideoLayout;
        gn2.m videoScaleCleanHelper;
        n.f(this.f437796d, null, false, "onChildViewAttachedToWindow", 3, null);
        RecyclerView recyclerView = this.f437797e;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
        if (finderLinearLayoutManager != null) {
            h3 h3VarP0 = recyclerView.p0(finderLinearLayoutManager.w(), false);
            s0 s0Var = h3VarP0 instanceof s0 ? (s0) h3VarP0 : null;
            if (s0Var == null || (finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k)) == null || (videoScaleCleanHelper = finderVideoLayout.getVideoScaleCleanHelper()) == null) {
                return;
            }
            videoScaleCleanHelper.g();
        }
    }
}
