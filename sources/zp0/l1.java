package zp0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import rq0.b7;
import rq0.y8;

/* loaded from: classes6.dex */
public abstract class l1 {
    public static final void a(v0 v0Var, MJID mjid) {
        pq0.r rVarN;
        MJID mjid2;
        pq0.r rVarN2;
        pq0.r rVarN3;
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        pq0.a0 a0Var = v0Var.L3().f348262w;
        if (a0Var == null || (rVarN = a0Var.n()) == null || (mjid2 = rVarN.f329848b) == null) {
            return;
        }
        Objects.toString(mjid);
        mjid2.toString();
        pq0.r rVarN4 = a0Var.n();
        Objects.toString(rVarN4 != null ? rVarN4.f329849c : null);
        bg.m mVar = bg.m.Caption;
        if (mjid == null) {
            pq0.r rVarN5 = a0Var.n();
            if ((rVarN5 != null ? rVarN5.f329849c : null) != mVar || (rVarN3 = a0Var.n()) == null) {
                return;
            }
            rVarN3.f329851e = lq0.b.f299244d;
            return;
        }
        v0Var.s4(mjid);
        if (!kotlin.jvm.internal.o.b(mjid, mjid2)) {
            pq0.i0.j(a0Var, mjid);
            return;
        }
        pq0.r rVarN6 = a0Var.n();
        if ((rVarN6 != null ? rVarN6.f329849c : null) != mVar || (rVarN2 = a0Var.n()) == null) {
            return;
        }
        rVarN2.f329851e = lq0.b.f299245e;
    }

    public static final MJTime b(v0 v0Var) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        CaptionTimelineView captionTimelineViewM4 = v0Var.m4();
        if (captionTimelineViewM4 == null) {
            return null;
        }
        return MJTime.fromSeconds(captionTimelineViewM4.getCurrentScrolledX() / (v0Var.L3().f348262w != null ? r5.s(captionTimelineViewM4.getTimelineLayoutType()) : 1.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c(zp0.v0 r3, com.tencent.maas.model.time.MJTime r4, boolean r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r3, r0)
            java.lang.String r0 = "targetTime"
            kotlin.jvm.internal.o.g(r4, r0)
            rq0.pb r0 = r3.L3()
            pq0.a0 r0 = r0.f348262w
            if (r0 != 0) goto L14
            return
        L14:
            androidx.lifecycle.j0 r0 = r0.f329794x
            java.lang.Object r0 = r0.getValue()
            lq0.e r0 = (lq0.e) r0
            if (r0 != 0) goto L1f
            return
        L1f:
            lq0.e r1 = lq0.e.f299259h
            if (r0 == r1) goto L2c
            lq0.e r1 = lq0.e.f299260i
            if (r0 == r1) goto L2c
            lq0.e r1 = lq0.e.f299255d
            if (r0 == r1) goto L2c
            return
        L2c:
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView r0 = r3.m4()
            r1 = 0
            if (r0 == 0) goto L47
            rr0.q r0 = r0.mainItemDecoration
            r2 = 1
            if (r0 == 0) goto L43
            com.tencent.maas.base.MJID r0 = r0.N
            if (r0 == 0) goto L3e
            r0 = r2
            goto L3f
        L3e:
            r0 = r1
        L3f:
            if (r0 != r2) goto L43
            r0 = r2
            goto L44
        L43:
            r0 = r1
        L44:
            if (r0 != r2) goto L47
            r1 = r2
        L47:
            if (r1 == 0) goto L4c
            if (r5 != 0) goto L4c
            return
        L4c:
            rq0.pb r5 = r3.L3()
            pq0.b r4 = r5.W3(r4)
            if (r4 == 0) goto L59
            com.tencent.maas.base.MJID r4 = r4.f329848b
            goto L5a
        L59:
            r4 = 0
        L5a:
            a(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zp0.l1.c(zp0.v0, com.tencent.maas.model.time.MJTime, boolean):void");
    }

    public static void d(v0 v0Var, CaptionTimelineView timelineView, pq0.a0 timelineVM, MJTime mJTime, int i16, Object obj) {
        pq0.v vVar;
        List list;
        if ((i16 & 4) != 0) {
            mJTime = null;
        }
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        kotlin.jvm.internal.o.g(timelineView, "timelineView");
        kotlin.jvm.internal.o.g(timelineVM, "timelineVM");
        int i17 = (int) (v0Var.getContext().getResources().getDisplayMetrics().widthPixels * 0.5f);
        timelineView.b(timelineVM, new mq0.j(x3.d.a(i17, (int) (js4.m.a(a3.f181960a).getDisplayMetrics().density * 40), i17, 0), (int) (js4.m.a(a3.f181960a).getDisplayMetrics().density * 28)), v0Var.getMainScope());
        timelineView.setPlaybackStateListener(new w0(v0Var));
        timelineView.setTimelineScaleListener(new y0(v0Var));
        timelineView.setScrollTimeChangedListener(new b1(v0Var, timelineVM, timelineView));
        timelineView.setTimelineItemDecorationTrimListener(new e1(v0Var, timelineVM, timelineView, i17));
        timelineView.setScrollStateChangeListener(new h1(v0Var));
        timelineView.setTapSelectSegmentListener(new i1(timelineView, timelineVM, v0Var));
        kotlinx.coroutines.x0 mainScope = v0Var.getMainScope();
        kotlin.jvm.internal.o.g(mainScope, "mainScope");
        pq0.a0 timelineVM2 = timelineView.getTimelineVM();
        if (timelineVM2 != null && (vVar = timelineVM2.f329777g) != null && (list = vVar.f329857e) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                pq0.r rVar = (pq0.r) it.next();
                timelineView.getThumbnailProviderManager().d(rVar.f329848b);
                if (rVar.f329849c != bg.m.Transition) {
                    kotlinx.coroutines.l.d(mainScope, null, null, new hq0.d(timelineView, rVar, null), 3, null);
                }
            }
        }
        if (mJTime == null) {
            e(v0Var, v0Var.G3().a4());
            return;
        }
        if (v0Var.L3().f348262w == null) {
            return;
        }
        timelineView.g(r6.s(timelineView.getTimelineLayoutType()) * mJTime.toSeconds());
    }

    public static final void e(v0 v0Var, MJTime currentTime) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        kotlin.jvm.internal.o.g(currentTime, "currentTime");
        CaptionTimelineView captionTimelineViewM4 = v0Var.m4();
        if (captionTimelineViewM4 != null && currentTime.isValid()) {
            v0Var.v4(currentTime);
            if (v0Var.L3().f348262w != null) {
                captionTimelineViewM4.g(r1.s(captionTimelineViewM4.getTimelineLayoutType()) * currentTime.toSeconds());
            }
            f(v0Var, captionTimelineViewM4);
        }
    }

    public static final void f(v0 v0Var, CaptionTimelineView timelineView) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        kotlin.jvm.internal.o.g(timelineView, "timelineView");
        if ((timelineView.recyclerView.getScrollState() != 0) || v0Var.G3().A.getValue() == b7.f347809h) {
            return;
        }
        s65.a1.f(new k1(v0Var, timelineView));
    }

    public static final void g(v0 v0Var, pq0.r segmentVM) {
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        kotlin.jvm.internal.o.g(segmentVM, "segmentVM");
        MJTime mJTimeB = b(v0Var);
        if (mJTimeB == null) {
            mJTimeB = v0Var.G3().a4();
        }
        MJTime startTime = mJTimeB.smallThan(segmentVM.h()) ? segmentVM.i().getStartTime() : mJTimeB.bigThan(segmentVM.i().getEndTime()) ? segmentVM.i().getEndTime().sub(new MJTime(1L)) : MJTime.InvalidTime;
        if (startTime.isValid()) {
            y8 y8VarG3 = v0Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            y8VarG3.h4(startTime, true, 0L);
            e(v0Var, startTime);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void h(zp0.v0 r8) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zp0.l1.h(zp0.v0):void");
    }
}
