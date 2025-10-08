package zp0;

import com.tencent.maas.base.MJID;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;

/* loaded from: classes6.dex */
public final class i1 implements rr0.h {

    /* renamed from: a */
    public final /* synthetic */ CaptionTimelineView f446588a;

    /* renamed from: b */
    public final /* synthetic */ pq0.a0 f446589b;

    /* renamed from: c */
    public final /* synthetic */ v0 f446590c;

    public i1(CaptionTimelineView captionTimelineView, pq0.a0 a0Var, v0 v0Var) {
        this.f446588a = captionTimelineView;
        this.f446589b = a0Var;
        this.f446590c = v0Var;
    }

    @Override // rr0.h
    public void a(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        CaptionTimelineView captionTimelineView = this.f446588a;
        captionTimelineView.recyclerView.e1();
        pq0.b bVarC = pq0.i0.c(this.f446589b, segmentID);
        if (bVarC == null) {
            return;
        }
        v0 v0Var = this.f446590c;
        l1.g(v0Var, bVarC);
        l1.a(v0Var, bVarC.f329848b);
        l1.f(v0Var, captionTimelineView);
    }

    @Override // rr0.h
    public void b(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        v0.p4(this.f446590c, null, null, segmentID, 3, null);
    }
}
