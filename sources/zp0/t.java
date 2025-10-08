package zp0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;

/* loaded from: classes6.dex */
public final class t implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f446630d;

    public t(v0 v0Var) {
        this.f446630d = v0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        g gVar;
        nq0.c cVar = (nq0.c) obj;
        v0 v0Var = this.f446630d;
        MovieTitleSegment movieTitleSegmentE4 = v0Var.L3().e4();
        if (cVar.a() && (!cVar.f313312b.isEmpty()) && movieTitleSegmentE4 == null && (gVar = (g) v0Var.f65158w) != null) {
            gVar.setTitle("");
        }
        CaptionTimelineView captionTimelineViewM4 = v0Var.m4();
        if (captionTimelineViewM4 != null) {
            captionTimelineViewM4.n(cVar);
        }
        v0Var.G3().f4();
        pq0.a0 a0Var = v0Var.L3().f348262w;
        pq0.r rVarN = a0Var != null ? a0Var.n() : null;
        pq0.f fVar = rVarN instanceof pq0.f ? (pq0.f) rVarN : null;
        if (fVar == null) {
            return;
        }
        int iOrdinal = fVar.f329814j.ordinal();
        MJTime mJTimeA4 = iOrdinal != 1 ? iOrdinal != 2 ? v0Var.G3().a4() : fVar.i().getEndTime() : fVar.h();
        MJTime mJTime = (MJTime) v0Var.G3().D.getValue();
        if (mJTime == null) {
            mJTime = MJTime.InvalidTime;
        }
        if (mJTimeA4.isValid() && mJTime.isValid()) {
            v0Var.M3().Y3(mJTimeA4, mJTime);
        }
    }
}
