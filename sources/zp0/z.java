package zp0;

import com.tencent.maas.base.MJID;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;

/* loaded from: classes6.dex */
public final class z implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f446649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f446650e;

    public z(g gVar, v0 v0Var) {
        this.f446649d = gVar;
        this.f446650e = v0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        pq0.r rVar = (pq0.r) obj;
        if (this.f446649d.getCurrentPage() == dq0.f.f215438g) {
            bg.m mVar = rVar != null ? rVar.f329849c : null;
            bg.m mVar2 = bg.m.Caption;
            v0 v0Var = this.f446650e;
            if (mVar == mVar2) {
                l1.g(v0Var, rVar);
                if (v0Var.G3().e4()) {
                    MJID mjid = rVar.f329847a.f29972a;
                    kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
                    v0Var.s4(mjid);
                }
            } else {
                v0Var.l4();
            }
            l1.h(v0Var);
            CaptionTimelineView captionTimelineViewM4 = v0Var.m4();
            if (captionTimelineViewM4 != null) {
                BaseTimelineView.i(captionTimelineViewM4, false, 1, null);
            }
        }
    }
}
