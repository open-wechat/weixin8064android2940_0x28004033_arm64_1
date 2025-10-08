package zp0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;

/* loaded from: classes6.dex */
public final class a0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f446541d;

    public a0(v0 v0Var) {
        this.f446541d = v0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        pq0.r rVarN;
        lq0.e eVar = (lq0.e) obj;
        v0 v0Var = this.f446541d;
        pq0.a0 a0Var = v0Var.L3().f348262w;
        if (a0Var == null || (rVarN = a0Var.n()) == null) {
            return;
        }
        if (rVarN.f329849c == bg.m.Caption && ph5.z.E(new lq0.e[]{lq0.e.f299259h, lq0.e.f299260i}, eVar) && rVarN.f329851e == lq0.b.f299245e) {
            l1.g(v0Var, rVarN);
        }
        CaptionTimelineView captionTimelineViewM4 = v0Var.m4();
        if (captionTimelineViewM4 != null) {
            BaseTimelineView.i(captionTimelineViewM4, false, 1, null);
        }
    }
}
