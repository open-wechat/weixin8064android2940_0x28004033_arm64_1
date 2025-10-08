package zp0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;
import rq0.y8;

/* loaded from: classes6.dex */
public final class e1 implements rr0.j {

    /* renamed from: a */
    public MJTime f446564a = MJTime.ZeroTime;

    /* renamed from: b */
    public final /* synthetic */ v0 f446565b;

    /* renamed from: c */
    public final /* synthetic */ pq0.a0 f446566c;

    /* renamed from: d */
    public final /* synthetic */ CaptionTimelineView f446567d;

    /* renamed from: e */
    public final /* synthetic */ int f446568e;

    public e1(v0 v0Var, pq0.a0 a0Var, CaptionTimelineView captionTimelineView, int i16) {
        this.f446565b = v0Var;
        this.f446566c = a0Var;
        this.f446567d = captionTimelineView;
        this.f446568e = i16;
    }

    @Override // rr0.j
    public void a(boolean z16) {
        CaptionTimelineView captionTimelineView = this.f446567d;
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(captionTimelineView.getCurrentScrolledX() / this.f446566c.s(captionTimelineView.getTimelineLayoutType()));
        v0 v0Var = this.f446565b;
        y8 y8VarG3 = v0Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        y8VarG3.h4(mJTimeFromSeconds, true, 0L);
        l1.e(v0Var, mJTimeFromSeconds);
        l1.c(v0Var, mJTimeFromSeconds, true);
        l1.f(v0Var, captionTimelineView);
        kotlinx.coroutines.l.d(v0Var.getMainScope(), null, null, new c1(v0Var, mJTimeFromSeconds, null), 3, null);
    }

    @Override // rr0.j
    public void b(boolean z16, boolean z17) {
        double dS;
        pq0.r rVarN = this.f446566c.n();
        if (rVarN != null && z17) {
            MJTime mJTimeH = z16 ? rVarN.h() : rVarN.i().getEndTime().sub(MJTime.fromSeconds(0.1d));
            kotlin.jvm.internal.o.d(mJTimeH);
            v0 v0Var = this.f446565b;
            v0Var.v4(mJTimeH);
            kotlin.jvm.internal.o.g(v0Var, "<this>");
            CaptionTimelineView timelineView = this.f446567d;
            kotlin.jvm.internal.o.g(timelineView, "timelineView");
            pq0.a0 a0Var = v0Var.L3().f348262w;
            if (a0Var != null) {
                MJTime mJTimeH2 = z16 ? rVarN.h() : rVarN.i().getEndTime();
                if (z16 || a0Var.E(rVarN.f329848b) || rVarN.f329850d) {
                    double dS2 = a0Var.s(timelineView.getTimelineLayoutType());
                    double seconds = mJTimeH2.toSeconds();
                    dS = dS2 * seconds;
                    timelineView.g(dS);
                } else {
                    dS = (a0Var.s(timelineView.getTimelineLayoutType()) * mJTimeH2.toSeconds()) - (timelineView.getGapWidth() / 2);
                    timelineView.g(dS);
                }
            }
            kotlinx.coroutines.l.d(v0Var.getMainScope(), null, null, new d1(v0Var, mJTimeH, this, null), 3, null);
        }
    }

    @Override // rr0.j
    public void c(boolean z16) {
        this.f446565b.E3().U3();
        MJTime mJTime = (MJTime) this.f446566c.f329786p.getValue();
        if (mJTime == null) {
            mJTime = MJTime.ZeroTime;
        }
        this.f446564a = mJTime;
    }

    @Override // rr0.j
    public void d() {
    }

    @Override // rr0.j
    public void e() {
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(this.f446567d.getCurrentScrolledX() / this.f446566c.s(r0.getTimelineLayoutType()));
        v0 v0Var = this.f446565b;
        y8 y8VarG3 = v0Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        y8VarG3.h4(mJTimeFromSeconds, false, 0L);
        l1.e(v0Var, mJTimeFromSeconds);
    }

    @Override // rr0.j
    public void f() {
    }

    @Override // rr0.j
    public void g() {
    }

    @Override // rr0.j
    public void h() {
    }

    @Override // rr0.j
    public void i() {
        CaptionTimelineView captionTimelineView;
        mq0.h timelineLayoutCalc;
        pq0.r rVarN = this.f446566c.n();
        pq0.f fVar = rVarN instanceof pq0.f ? (pq0.f) rVarN : null;
        if (fVar == null || (timelineLayoutCalc = (captionTimelineView = this.f446567d).getTimelineLayoutCalc()) == null) {
            return;
        }
        int iOrdinal = fVar.f329814j.ordinal();
        MJID mjid = fVar.f329848b;
        int i16 = (iOrdinal == 1 || iOrdinal != 2) ? timelineLayoutCalc.b(mjid, false).left : timelineLayoutCalc.b(mjid, false).right;
        MJTime mJTimeFromSeconds = MJTime.fromSeconds((i16 - this.f446568e) / r0.s(captionTimelineView.getTimelineLayoutType()));
        y8 y8VarG3 = this.f446565b.G3();
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        y8VarG3.h4(mJTimeFromSeconds, false, 8L);
    }
}
