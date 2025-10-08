package zp0;

import android.content.res.Configuration;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.ContentDescSegment;
import com.tencent.maas.moviecomposing.segments.ElementSegment;
import com.tencent.maas.moviecomposing.segments.FancyTextSegment;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.FancyTextView;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.CaptionView;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.SetContentDescView;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.SetTitleView;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieContentDescEnable;
import com.tencent.mm.ui.widget.dialog.r3;
import fq0.s1;
import java.util.ArrayList;
import java.util.Iterator;
import js0.k3;
import js0.l3;
import js0.m3;
import js0.m7;
import js0.n3;
import rq0.gb;
import rq0.k9;
import rq0.p5;
import rq0.y8;

/* loaded from: classes6.dex */
public final class v0 extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k {
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public final oh5.g F;
    public final iq0.r G;
    public final yp0.h H;
    public gq0.g I;

    /* renamed from: J */
    public final l0 f446638J;
    public final androidx.lifecycle.j0 K;
    public oq0.g L;
    public final oh5.g M;
    public final n0 N;

    /* renamed from: y */
    public r3 f446639y;

    /* renamed from: z */
    public final oh5.g f446640z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f446640z = oh5.h.a(new j(this));
        this.A = oh5.h.a(new i(this));
        this.B = oh5.h.a(new p(this));
        this.C = oh5.h.a(new n(this));
        this.D = oh5.h.a(new o0(this));
        this.E = oh5.h.a(new m(this));
        this.F = oh5.h.a(new d0(this));
        this.G = new iq0.r(D3());
        this.H = new yp0.h(D3());
        this.I = gq0.g.f255309d;
        this.f446638J = new l0(this);
        this.K = new androidx.lifecycle.j0();
        this.M = oh5.h.a(new u0(this));
        this.N = new n0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object e4(zp0.v0 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zp0.v0.e4(zp0.v0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void f4(v0 v0Var, MJTime mJTime) {
        String strP0;
        Object next;
        ContentDescSegment contentDescSegmentH0;
        pq0.c cVarY3 = v0Var.L3().Y3(mJTime);
        if (cVarY3 == null) {
            return;
        }
        boolean zD4 = v0Var.G3().d4();
        MJID segmentID = cVarY3.f329848b;
        if (!zD4) {
            v0Var.t4(segmentID);
        }
        Segment segment = cVarY3.f329847a;
        ElementSegment elementSegment = segment instanceof ElementSegment ? (ElementSegment) segment : null;
        if (elementSegment == null || (contentDescSegmentH0 = elementSegment.h0()) == null || (strP0 = contentDescSegmentH0.P0()) == null) {
            strP0 = "";
        }
        g gVar = (g) v0Var.f65158w;
        if (gVar != null) {
            kotlin.jvm.internal.o.g(segmentID, "segmentID");
            dq0.f fVar = dq0.f.f215436e;
            Iterator it = gVar.F.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((dq0.n) next).f215450b == fVar) {
                        break;
                    }
                }
            }
            dq0.n nVar = (dq0.n) next;
            View view = nVar != null ? nVar.f215451c : null;
            SetContentDescView setContentDescView = (SetContentDescView) (view instanceof SetContentDescView ? view : null);
            if (setContentDescView != null) {
                setContentDescView.f(segmentID);
                setContentDescView.d(segmentID, strP0);
            }
        }
    }

    public static final void g4(v0 v0Var, Segment segment) {
        v0Var.getClass();
        bg.m mVarC = segment.C();
        kotlin.jvm.internal.o.f(mVarC, "getSegmentType(...)");
        k9 k9VarJ3 = v0Var.J3();
        MJID mjid = segment.f29972a;
        kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
        if (k9.X3(k9VarJ3, mjid, false, false, 6, null)) {
            v0Var.B3().e4(mVarC);
        }
    }

    public static final void h4(v0 v0Var) {
        MJID mjid;
        MovieTitleSegment movieTitleSegmentE4 = v0Var.L3().e4();
        if (movieTitleSegmentE4 == null || (mjid = movieTitleSegmentE4.f29972a) == null) {
            v0Var.l4();
        } else {
            v0Var.C3().d4(mjid, true);
        }
    }

    public static final void i4(v0 v0Var, MJID mjid) {
        Segment segment;
        pq0.c cVarX3 = v0Var.L3().X3(mjid);
        if (cVarX3 == null || (segment = cVarX3.f329847a) == null) {
            return;
        }
        if (segment.B().containsTime(v0Var.G3().Y3())) {
            return;
        }
        y8 y8VarG3 = v0Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        MJTime startTime = segment.B().getStartTime();
        kotlin.jvm.internal.o.f(startTime, "getStartTime(...)");
        y8VarG3.h4(startTime, true, 0L);
    }

    public static final void j4(v0 v0Var) {
        MovieTitleSegment movieTitleSegmentE4 = v0Var.L3().e4();
        if (movieTitleSegmentE4 == null) {
            return;
        }
        if (movieTitleSegmentE4.B().containsTime(v0Var.G3().Y3())) {
            return;
        }
        y8 y8VarG3 = v0Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        MJTime mJTimeA = movieTitleSegmentE4.A();
        kotlin.jvm.internal.o.f(mJTimeA, "getPresentationStartTime(...)");
        y8VarG3.h4(mJTimeA, true, 0L);
    }

    public static final void k4(v0 v0Var, gq0.g gVar) {
        v0Var.I = gVar;
        s65.a1.f(new p0(v0Var, gVar));
    }

    public static void p4(v0 v0Var, zo0.e openPage, kq0.b bVar, MJID mjid, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            openPage = zo0.e.f446465e;
        }
        if ((i16 & 2) != 0) {
            bVar = kq0.b.f293544e;
        }
        kq0.b entrance = bVar;
        pq0.b bVarC = null;
        if ((i16 & 4) != 0) {
            mjid = null;
        }
        v0Var.getClass();
        kotlin.jvm.internal.o.g(openPage, "openPage");
        kotlin.jvm.internal.o.g(entrance, "entrance");
        if (mjid == null) {
            pq0.a0 a0Var = v0Var.L3().f348262w;
            Object objN = a0Var != null ? a0Var.n() : null;
            if (objN instanceof pq0.b) {
                bVarC = (pq0.b) objN;
            }
        } else {
            pq0.a0 a0Var2 = v0Var.L3().f348262w;
            if (a0Var2 != null) {
                bVarC = pq0.i0.c(a0Var2, mjid);
            }
        }
        if (bVarC == null) {
            return;
        }
        if (entrance != kq0.b.f293550n || bVarC.f329851e == lq0.b.f299245e) {
            oh5.g gVar = v0Var.C;
            if (((s1) ((oh5.n) gVar).getValue()).R3()) {
                return;
            }
            s1 s1Var = (s1) ((oh5.n) gVar).getValue();
            oh5.l[] lVarArr = new oh5.l[4];
            lVarArr[0] = new oh5.l("key_open_page", openPage);
            lVarArr[1] = new oh5.l("key_caption_segment_id", bVarC.f329848b);
            lVarArr[2] = new oh5.l("key_caption_language", bVarC.A());
            lVarArr[3] = new oh5.l("key_enable_dual_language_edit", Boolean.valueOf(bVarC.B() != null));
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.d4(v0Var, s1Var, ph5.c1.h(lVarArr), entrance, null, null, 24, null);
        }
    }

    public static void q4(v0 v0Var, zo0.e openPage, kq0.b bVar, int i16, Object obj) {
        g gVar;
        MJID selectedContentDescSegmentID$plugin_mj_template_release;
        if ((i16 & 1) != 0) {
            openPage = zo0.e.f446465e;
        }
        if ((i16 & 2) != 0) {
            bVar = kq0.b.f293544e;
        }
        kq0.b entrance = bVar;
        v0Var.getClass();
        kotlin.jvm.internal.o.g(openPage, "openPage");
        kotlin.jvm.internal.o.g(entrance, "entrance");
        oh5.g gVar2 = v0Var.A;
        if (((fq0.r) ((oh5.n) gVar2).getValue()).R3() || (gVar = (g) v0Var.f65158w) == null || (selectedContentDescSegmentID$plugin_mj_template_release = gVar.getSelectedContentDescSegmentID$plugin_mj_template_release()) == null) {
            return;
        }
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.d4(v0Var, (fq0.r) ((oh5.n) gVar2).getValue(), ph5.c1.h(new oh5.l("key_open_page", openPage), new oh5.l("key_belonging_segment_id", selectedContentDescSegmentID$plugin_mj_template_release)), entrance, null, null, 24, null);
    }

    public static void r4(v0 v0Var, zo0.e openPage, kq0.b bVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            openPage = zo0.e.f446465e;
        }
        if ((i16 & 2) != 0) {
            bVar = kq0.b.f293544e;
        }
        kq0.b entrance = bVar;
        v0Var.getClass();
        kotlin.jvm.internal.o.g(openPage, "openPage");
        kotlin.jvm.internal.o.g(entrance, "entrance");
        oh5.g gVar = v0Var.f446640z;
        if (((fq0.c1) ((oh5.n) gVar).getValue()).R3()) {
            return;
        }
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.d4(v0Var, (fq0.c1) ((oh5.n) gVar).getValue(), ph5.c1.h(new oh5.l("key_open_page", openPage)), entrance, null, null, 24, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        return new g(getActivity());
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    /* renamed from: T3 */
    public void q4(BaseComposingPanel baseComposingPanel) {
        g panel = (g) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dq0.n(getString(R.string.lmt), dq0.f.f215435d, new SetTitleView(getActivity(), null, 0, 6, null)));
        js0.m0 m0Var = (js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class));
        m0Var.getClass();
        boolean z16 = false;
        if (zj0.h0.na(m0Var, false, 1, null)) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMovieContentDescEnable()) == 1) {
                z16 = true;
            }
        }
        if (z16) {
            arrayList.add(new dq0.n(getString(R.string.lms), dq0.f.f215436e, new SetContentDescView(getActivity(), null, 0, 6, null)));
        }
        arrayList.add(new dq0.n(getString(R.string.mbz), dq0.f.f215437f, new FancyTextView(getActivity(), null, 0, 6, null)));
        if (((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).ya()) {
            arrayList.add(new dq0.n(getString(R.string.m_s), dq0.f.f215438g, new CaptionView(getActivity(), null, 0, 6, null)));
        }
        panel.D(arrayList, this.f446638J, this.N);
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x016f  */
    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void U3(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r21) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zp0.v0.U3(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel):void");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void V3() {
        this.G.t();
        this.H.e();
        M3().R.p();
        Timeline timelineI4 = L3().i4();
        if (timelineI4 != null) {
            p5 p5VarE3 = E3();
            int iB4 = L3().b4();
            int iD4 = L3().d4();
            p5VarE3.getClass();
            m7 m7Var = (m7) p5VarE3.O3();
            m7Var.getClass();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.k1(m7Var, timelineI4, iB4, iD4, null), 3, null);
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void X3() {
        C3().a4();
        g gVar = (g) this.f65158w;
        if (gVar != null) {
            p5 p5VarE3 = E3();
            String entryType = gVar.getEntrance().f293552d;
            p5VarE3.getClass();
            kotlin.jvm.internal.o.g(entryType, "entryType");
            m7 m7Var = (m7) p5VarE3.O3();
            m7Var.getClass();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.s1(m7Var, entryType, null), 3, null);
            int iOrdinal = gVar.getCurrentPage().ordinal();
            if (iOrdinal == 0) {
                m7 m7Var2 = (m7) E3().O3();
                kotlinx.coroutines.l.d(m7Var2.ga(), null, null, new m3(m7Var2, null), 3, null);
            } else if (iOrdinal == 1) {
                m7 m7Var3 = (m7) E3().O3();
                kotlinx.coroutines.l.d(m7Var3.ga(), null, null, new k3(m7Var3, null), 3, null);
            } else if (iOrdinal == 2) {
                m7 m7Var4 = (m7) E3().O3();
                kotlinx.coroutines.l.d(m7Var4.ga(), null, null, new l3(m7Var4, null), 3, null);
            } else if (iOrdinal == 3) {
                m7 m7Var5 = (m7) E3().O3();
                kotlinx.coroutines.l.d(m7Var5.ga(), null, null, new n3(m7Var5, null), 3, null);
            }
        }
        MJTime mJTime = (MJTime) I3().f347884f.getValue();
        if (mJTime != null) {
            l1.e(this, mJTime);
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void Y3() {
        kq0.d panelLevel;
        k9 k9VarJ3 = J3();
        g gVar = (g) this.f65158w;
        if (gVar == null || (panelLevel = gVar.getPanelLevel()) == null) {
            panelLevel = kq0.d.f293554f;
        }
        k9.V3(k9VarJ3, panelLevel, null, 2, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void a4(BaseComposingPanel baseComposingPanel) {
        g panel = (g) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        kotlinx.coroutines.l.d(getMainScope(), null, null, new e0(this, null), 3, null);
    }

    public final void l4() {
        C3().R3(false);
    }

    public final CaptionTimelineView m4() {
        Object next;
        g gVar = (g) this.f65158w;
        if (gVar == null) {
            return null;
        }
        dq0.f fVar = dq0.f.f215438g;
        Iterator it = gVar.F.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((dq0.n) next).f215450b == fVar) {
                break;
            }
        }
        dq0.n nVar = (dq0.n) next;
        View view = nVar != null ? nVar.f215451c : null;
        if (!(view instanceof CaptionView)) {
            view = null;
        }
        CaptionView captionView = (CaptionView) view;
        if (captionView != null) {
            return captionView.getTimelineView();
        }
        return null;
    }

    public final CaptionView n4() {
        Object next;
        g gVar = (g) this.f65158w;
        if (gVar == null) {
            return null;
        }
        dq0.f fVar = dq0.f.f215438g;
        Iterator it = gVar.F.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((dq0.n) next).f215450b == fVar) {
                break;
            }
        }
        dq0.n nVar = (dq0.n) next;
        View view = nVar != null ? nVar.f215451c : null;
        return (CaptionView) (view instanceof CaptionView ? view : null);
    }

    public final gb o4() {
        return (gb) ((oh5.n) this.D).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        g gVar;
        dq0.f currentPage;
        g gVar2;
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!R3() || (gVar = (g) this.f65158w) == null || (currentPage = gVar.getCurrentPage()) == null || (gVar2 = (g) this.f65158w) == null) {
            return;
        }
        gVar2.F(currentPage, false);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        super.onDestroy();
        this.G.s();
        this.H.d();
        ho0.o0 o0Var = (ho0.o0) ((oh5.n) this.M).getValue();
        o0Var.c();
        kotlinx.coroutines.y0.e(o0Var.f263578j, null, 1, null);
        do0.m.a().m();
    }

    public final void s4(MJID captionSegmentID) {
        kotlin.jvm.internal.o.g(captionSegmentID, "captionSegmentID");
        if (G3().e4()) {
            C3().d4(captionSegmentID, false);
        }
    }

    public final void t4(MJID mjid) {
        ContentDescSegment contentDescSegmentH0;
        MJID mjid2;
        pq0.c cVarX3 = L3().X3(mjid);
        Object obj = cVarX3 != null ? cVarX3.f329847a : null;
        ClipSegment clipSegment = obj instanceof ClipSegment ? (ClipSegment) obj : null;
        if (clipSegment == null || (contentDescSegmentH0 = clipSegment.h0()) == null || (mjid2 = contentDescSegmentH0.f29972a) == null) {
            l4();
        } else {
            C3().d4(mjid2, true);
        }
    }

    public final void u4(FancyTextSegment segment, kq0.b entrance, xo0.c editPurpose) {
        kotlin.jvm.internal.o.g(segment, "segment");
        kotlin.jvm.internal.o.g(entrance, "entrance");
        kotlin.jvm.internal.o.g(editPurpose, "editPurpose");
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.d4(this, (sp0.d0) ((oh5.n) this.B).getValue(), ph5.c1.h(new oh5.l("key_open_page", zo0.e.f446465e), new oh5.l("key_segment_id", segment.f29972a), new oh5.l("key_edit_purpose", editPurpose)), entrance, null, null, 24, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v4(com.tencent.maas.model.time.MJTime r6) {
        /*
            r5 = this;
            java.lang.String r0 = "targetTime"
            kotlin.jvm.internal.o.g(r6, r0)
            rq0.pb r0 = r5.L3()
            pq0.a0 r0 = r0.f348262w
            if (r0 != 0) goto Lf
            return
        Lf:
            r1 = 1
            r0.N(r6, r1)
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r2 = r5.f65158w
            zp0.g r2 = (zp0.g) r2
            r3 = 0
            if (r2 == 0) goto L29
            dq0.f r2 = r2.getCurrentPage()
            dq0.f r4 = dq0.f.f215438g
            if (r2 != r4) goto L24
            r2 = r1
            goto L25
        L24:
            r2 = r3
        L25:
            if (r2 != r1) goto L29
            r2 = r1
            goto L2a
        L29:
            r2 = r3
        L2a:
            if (r2 == 0) goto L3d
            pq0.r r2 = r0.n()
            if (r2 == 0) goto L35
            bg.m r2 = r2.f329849c
            goto L36
        L35:
            r2 = 0
        L36:
            bg.m r4 = bg.m.Caption
            if (r2 == r4) goto L3d
            pq0.i0.a(r0, r6)
        L3d:
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r0 = r5.f65158w
            zp0.g r0 = (zp0.g) r0
            if (r0 == 0) goto L51
            dq0.f r0 = r0.getCurrentPage()
            dq0.f r2 = dq0.f.f215438g
            if (r0 != r2) goto L4d
            r0 = r1
            goto L4e
        L4d:
            r0 = r3
        L4e:
            if (r0 != r1) goto L51
            goto L52
        L51:
            r1 = r3
        L52:
            if (r1 == 0) goto L57
            zp0.l1.c(r5, r6, r3)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zp0.v0.v4(com.tencent.maas.model.time.MJTime):void");
    }
}
