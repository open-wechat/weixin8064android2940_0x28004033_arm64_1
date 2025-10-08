package zp0;

import android.content.res.Resources;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;
import js0.k3;
import js0.l3;
import js0.m3;
import js0.m7;
import js0.n3;
import rq0.b7;

/* loaded from: classes6.dex */
public final class e implements uq0.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f446561a;

    public e(g gVar) {
        this.f446561a = gVar;
    }

    @Override // uq0.m
    public void a(int i16) throws Resources.NotFoundException {
        g gVar = this.f446561a;
        dq0.n nVar = (dq0.n) ph5.n0.Y(gVar.F, i16);
        if (nVar != null) {
            b bVar = gVar.D;
            if (bVar != null) {
                v0 v0Var = ((l0) bVar).f446605a;
                v0Var.l4();
                int iOrdinal = nVar.f215450b.ordinal();
                if (iOrdinal == 0) {
                    v0Var.o4().V3(new ao0.c0(false, 1, null));
                    MovieTitleSegment movieTitleSegmentE4 = v0Var.L3().e4();
                    if (movieTitleSegmentE4 != null) {
                        MJTime mJTimeR3 = v0Var.M3().R3();
                        if (!movieTitleSegmentE4.B().containsTime(mJTimeR3)) {
                            mJTimeR3 = movieTitleSegmentE4.A();
                            kotlin.jvm.internal.o.d(mJTimeR3);
                        }
                        b7 b7Var = (b7) v0Var.G3().A.getValue();
                        int i17 = b7Var == null ? -1 : h.f446580a[b7Var.ordinal()];
                        if (i17 == 1) {
                            d05.e.launchUI$default(v0Var, null, null, new o(v0Var, null), 3, null);
                        } else if (i17 == 2 || i17 == 3) {
                            MJTimeRange mJTimeRangeB = movieTitleSegmentE4.B();
                            kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
                            ao0.t.a(v0Var, mJTimeRangeB);
                            v0Var.J3().R3(mJTimeR3);
                        }
                    }
                    v0.j4(v0Var);
                    v0.h4(v0Var);
                    m7 m7Var = (m7) v0Var.E3().O3();
                    kotlinx.coroutines.l.d(m7Var.ga(), null, null, new m3(m7Var, null), 3, null);
                } else if (iOrdinal == 1) {
                    v0Var.o4().V3(new ao0.c0(false, 1, null));
                    v0.f4(v0Var, v0Var.G3().Y3());
                    m7 m7Var2 = (m7) v0Var.E3().O3();
                    kotlinx.coroutines.l.d(m7Var2.ga(), null, null, new k3(m7Var2, null), 3, null);
                } else if (iOrdinal == 2) {
                    v0Var.o4().V3(new ao0.c0(false, 1, null));
                    m7 m7Var3 = (m7) v0Var.E3().O3();
                    kotlinx.coroutines.l.d(m7Var3.ga(), null, null, new l3(m7Var3, null), 3, null);
                } else if (iOrdinal == 3) {
                    v0Var.o4().V3(v0Var.I == gq0.g.f255311f ? new ao0.f0(true) : new ao0.c0(true));
                    CaptionTimelineView captionTimelineViewM4 = v0Var.m4();
                    if (captionTimelineViewM4 != null) {
                        pq0.a0 a0Var = v0Var.L3().f348262w;
                        if (a0Var != null) {
                            if (captionTimelineViewM4.getWidth() <= 0) {
                                captionTimelineViewM4.getViewTreeObserver().addOnGlobalLayoutListener(new j1(captionTimelineViewM4, v0Var, a0Var));
                            } else {
                                l1.d(v0Var, captionTimelineViewM4, a0Var, null, 4, null);
                            }
                        }
                        m7 m7Var4 = (m7) v0Var.E3().O3();
                        kotlinx.coroutines.l.d(m7Var4.ga(), null, null, new n3(m7Var4, null), 3, null);
                    }
                }
            }
            gVar.getViewPager().setCurrentItem(i16, false);
        }
    }

    @Override // uq0.m
    public void b(int i16) {
    }
}
