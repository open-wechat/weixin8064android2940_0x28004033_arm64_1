package ym2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.video.autoplay.FinderMultiFlowVideoAutoPlayManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.o0;
import java.util.HashMap;
import ph5.c1;
import wq4.al2;
import xm2.p9;

/* loaded from: classes2.dex */
public final class p implements p9 {

    /* renamed from: d */
    public final /* synthetic */ FinderMultiFlowVideoAutoPlayManager f437831d;

    /* renamed from: e */
    public final /* synthetic */ long f437832e;

    /* renamed from: f */
    public final /* synthetic */ FinderVideoLayout f437833f;

    /* renamed from: g */
    public final /* synthetic */ h3 f437834g;

    /* renamed from: h */
    public final /* synthetic */ BaseFinderFeed f437835h;

    public p(FinderMultiFlowVideoAutoPlayManager finderMultiFlowVideoAutoPlayManager, long j16, FinderVideoLayout finderVideoLayout, h3 h3Var, BaseFinderFeed baseFinderFeed) {
        this.f437831d = finderMultiFlowVideoAutoPlayManager;
        this.f437832e = j16;
        this.f437833f = finderVideoLayout;
        this.f437834g = h3Var;
        this.f437835h = baseFinderFeed;
    }

    public boolean equals(Object obj) {
        return true;
    }

    public int hashCode() {
        return hashCode();
    }

    @Override // xm2.p9
    public void onVideoPause() {
        o0 o0VarN3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l16 = (Long) this.f437831d.f122991o.remove(Long.valueOf(this.f437832e));
        if (l16 == null) {
            l16 = 0L;
        }
        long jLongValue = l16.longValue();
        if (jLongValue == 0) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("[onVideoPause] autoplay_duration=");
        long j16 = jCurrentTimeMillis - jLongValue;
        sb6.append(j16);
        sb6.append("ms ");
        FinderVideoLayout finderVideoLayout = this.f437833f;
        sb6.append(finderVideoLayout.getFTPPTag());
        m2.j("Finder.MultiFlowVideoAutoPlayManager", sb6.toString(), null);
        Context context = finderVideoLayout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2Var = (jzVar == null || (o0VarN3 = jzVar.N3(-1)) == null) ? null : o0VarN3.f230518h;
        lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
        View view = this.f437834g.itemView;
        oh5.l[] lVarArr = new oh5.l[7];
        lVarArr[0] = new oh5.l("view_id", "care_feed_card");
        lVarArr[1] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
        lVarArr[2] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
        lVarArr[3] = new oh5.l("behaviour_session_id", al2Var != null ? al2Var.getString(0) : null);
        lVarArr[4] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        BaseFinderFeed baseFinderFeed = this.f437835h;
        lVarArr[5] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        lVarArr[6] = new oh5.l("autoplay_duration", Long.valueOf(j16));
        ((kq1.a) vVar).hc("exit_autoplay", view, c1.j(lVarArr), 25496);
    }

    @Override // xm2.p9
    public void onVideoPlay() {
        FinderMultiFlowVideoAutoPlayManager finderMultiFlowVideoAutoPlayManager = this.f437831d;
        HashMap map = finderMultiFlowVideoAutoPlayManager.f122991o;
        long j16 = this.f437832e;
        if (map.containsKey(Long.valueOf(j16))) {
            return;
        }
        m2.j("Finder.MultiFlowVideoAutoPlayManager", "[onVideoPlay] " + this.f437833f.getFTPPTag(), null);
        finderMultiFlowVideoAutoPlayManager.f122991o.put(Long.valueOf(j16), Long.valueOf(System.currentTimeMillis()));
    }

    @Override // xm2.p9
    public void x2(long j16, long j17) {
    }
}
