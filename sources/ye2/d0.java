package ye2;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.finder.view.ph;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.sdk.platformtools.m2;
import pp2.f5;
import sf2.j5;

/* loaded from: classes2.dex */
public final class d0 extends zh1.d0 {

    /* renamed from: a */
    public final /* synthetic */ p0 f435122a;

    public d0(p0 p0Var) {
        this.f435122a = p0Var;
    }

    @Override // zh1.d0, zh1.c0
    public void C0(BallInfo ballInfo) {
        p0 p0Var = this.f435122a;
        m2.j(p0Var.f435182c, "onFloatBallDeleteButtonClick " + ballInfo, null);
        boolean z16 = false;
        if (ballInfo != null && ballInfo.f87634d == 32) {
            z16 = true;
        }
        if (z16) {
            p0Var.f435187h.f425006w = true;
            ia0.g0((ia0) d05.u.f207372a.e(f5.class).c(ia0.class), we2.u0.f391426a.h(), null, 2, null);
            b bVar = p0Var.f435184e;
            RecyclerView.LayoutManager layoutManager = bVar != null ? ((f1) bVar).getRecyclerView().getLayoutManager() : null;
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                int iT = linearLayoutManager.t();
                int iX = linearLayoutManager.x();
                if (iT != -1 && iX != -1 && iT <= iX) {
                    while (true) {
                        j5 j5Var = (j5) p0Var.j().getDataListJustForAdapter().get(iT);
                        if (j5Var instanceof af2.a) {
                            m2.j(p0Var.f435182c, "updateVisibleFeedPlayProgress " + ah0.v.t(j5Var.getItemId()) + " index=" + iT, null);
                            b bVar2 = p0Var.f435184e;
                            if (bVar2 != null) {
                                ((ph) ((f1) bVar2).a()).onItemRangeChanged(iT, 1, 103);
                            }
                        }
                        if (iT == iX) {
                            break;
                        } else {
                            iT++;
                        }
                    }
                }
            }
            ym2.b0 b0Var = p0Var.f435187h.f424997n;
            if (b0Var != null) {
                b0Var.f0(p0Var.f435182c);
            }
        }
    }
}
