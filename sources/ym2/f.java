package ym2;

import android.content.Context;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.assist.q0;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.autoplay.FinderVideoAutoPlayManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import fk2.k1;
import java.util.List;
import xh0.d0;

/* loaded from: classes2.dex */
public final class f implements i42.c {

    /* renamed from: a */
    public final /* synthetic */ n f437795a;

    public f(n nVar) {
        this.f437795a = nVar;
    }

    @Override // i42.c
    public void a(RecyclerView recyclerView, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        n nVar = this.f437795a;
        m2.j(nVar.f437811a, "handleOnPageSelected position:" + i16, null);
        aq2.c cVar = nVar.f437820j;
        cVar.a("handleOnPageSelected begin");
        c2 adapter = recyclerView.getAdapter();
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.WxRecyclerAdapter<*>");
        List data = ((WxRecyclerAdapter) adapter).getData();
        q0 q0VarJ = nVar.j(i16, null);
        if (q0VarJ == null) {
            m2.s(nVar.f437811a, "handleOnPageSelected return for valid feed.", null);
            return;
        }
        if (q0VarJ.f97004e == 9) {
            d0.H.b("FinderFeedSelector", SystemClock.elapsedRealtime());
        }
        x52.c2 c2Var = x52.c2.f420104a;
        if (((Number) ((o32.g) ((oh5.n) x52.c2.M).getValue()).p()).intValue() == 0 && q0VarJ.f97004e == 9) {
            m2.s(nVar.f437811a, "handleOnPageSelected return for valid feed type:" + q0VarJ.f97004e + '.', null);
            return;
        }
        if (nVar.m(q0VarJ, "handleOnPageSelected")) {
            FeedData feedData = q0VarJ.f97003d;
            if (!(feedData != null && feedData.getMediaType() == 15)) {
                nVar.n(recyclerView, q0VarJ.f97001b);
            }
            Context context = recyclerView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            h42.n nVarM3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).M3(nVar.f437814d);
            if (nVarM3 != null) {
                h42.u uVar = new h42.u(1);
                uVar.f258977e = i16;
                uVar.f258978f = q0VarJ.f97001b;
                recyclerView.post(new l(nVarM3, uVar));
            }
        }
        nVar.g(q0VarJ);
        q0 q0Var = nVar.f437817g;
        long j16 = q0Var.f97001b;
        if (j16 > 0 && j16 == q0VarJ.f97001b) {
            m2.s(nVar.f437811a, "handleOnPageSelected return for selected same feed:" + nVar.f437817g, null);
            return;
        }
        nVar.i(data, q0Var);
        FeedData feedData2 = q0VarJ.f97003d;
        if (feedData2 != null && feedData2.getMediaType() == 9) {
            k1.e(k1.f230394a, false, nVar.f437821k, 1, null);
        }
        nVar.f437821k = false;
        nVar.h(data, q0VarJ);
        cVar.b("handleOnPageSelected end");
    }

    @Override // i42.c
    public void b(RecyclerView recyclerView, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        n nVar = this.f437795a;
        nVar.f437824n = i16;
        if (nVar.f437827q == 0 && i16 == 1) {
            nVar.f437825o = true;
        }
        nVar.f437827q = i16;
        z zVar = nVar.f437815e;
        if (zVar != null) {
            FinderVideoAutoPlayManager finderVideoAutoPlayManager = (FinderVideoAutoPlayManager) zVar;
            m2.j("Finder.VideoAutoPlayManager", "onPageScrollStateChanged state:" + i16, null);
            if (i16 == 0) {
                finderVideoAutoPlayManager.f123006p.b("onViewIdle");
            }
        }
    }

    @Override // i42.c
    public void c(RecyclerView recyclerView, int i16, float f16, int i17) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        n nVar = this.f437795a;
        if (nVar.f437825o) {
            x52.c2 c2Var = x52.c2.f420104a;
            if (((Number) ((o32.g) ((oh5.n) x52.c2.M).getValue()).p()).intValue() != 0) {
                nVar.f437825o = false;
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                int iW = linearLayoutManager != null ? linearLayoutManager.w() : 0;
                RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager2 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                int iY = linearLayoutManager2 != null ? linearLayoutManager2.y() : 0;
                int i18 = nVar.f437817g.f97005f;
                nVar.f437826p = -1;
                if (iW != iY) {
                    if (iW != i18) {
                        nVar.f437826p = iW;
                    } else if (iY != i18) {
                        nVar.f437826p = iY;
                    }
                    int i19 = nVar.f437826p;
                    if (i19 >= 0) {
                        nVar.a(i19, true);
                    }
                }
            }
        }
    }
}
