package ye2;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.autogen.events.FinderFeedDislikeEvent;
import com.tencent.mm.autogen.events.FinderLongVideoShowLastExitFeedHintEvent;
import com.tencent.mm.autogen.events.FinderTimelineRefreshEvent;
import com.tencent.mm.autogen.events.MegaVideoSeeLaterDeletedEvent;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.LinearLayoutManagerWrapper;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlowLoader;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.contract.MegaVideoPresenter$autoRefreshEventListener$1;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.contract.MegaVideoPresenter$feedDeleteListener$1;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.contract.MegaVideoPresenter$seeLaterDeleteEventListener$1;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.contract.MegaVideoPresenter$showLastExitFeedHintEventListener$1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.d2;
import dz0.pa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.u2;
import sf2.j5;
import urgen.ur_54A4.UR_720C;
import wq4.al2;
import wq4.bm2;
import wq4.kg2;
import wq4.ss0;
import wq4.zd2;
import xm2.j7;
import xm2.o9;
import ye2.c;
import ye2.h0;
import ye2.l0;
import ye2.n;

/* loaded from: classes2.dex */
public final class p0 implements a, com.tencent.mm.plugin.finder.megavideo.topstory.flow.e {
    public zh1.d0 A;
    public com.tencent.mm.plugin.finder.megavideo.topstory.flow.f B;
    public Boolean C;
    public final HashSet D;
    public final HashMap E;
    public final Rect F;
    public final oh5.g G;

    /* renamed from: a */
    public final Activity f435180a;

    /* renamed from: b */
    public final String f435181b;

    /* renamed from: c */
    public final String f435182c;

    /* renamed from: d */
    public final oh5.g f435183d;

    /* renamed from: e */
    public b f435184e;

    /* renamed from: f */
    public final oh5.g f435185f;

    /* renamed from: g */
    public final oh5.g f435186g;

    /* renamed from: h */
    public final j7 f435187h;

    /* renamed from: i */
    public long f435188i;

    /* renamed from: j */
    public int f435189j;

    /* renamed from: k */
    public boolean f435190k;

    /* renamed from: l */
    public final oh5.g f435191l;

    /* renamed from: m */
    public final kotlinx.coroutines.x0 f435192m;

    /* renamed from: n */
    public final MegaVideoPresenter$autoRefreshEventListener$1 f435193n;

    /* renamed from: o */
    public final MegaVideoPresenter$seeLaterDeleteEventListener$1 f435194o;

    /* renamed from: p */
    public final oh5.g f435195p;

    /* renamed from: q */
    public final MegaVideoPresenter$feedDeleteListener$1 f435196q;

    /* renamed from: r */
    public q2 f435197r;

    /* renamed from: s */
    public kotlinx.coroutines.x0 f435198s;

    /* renamed from: t */
    public kotlinx.coroutines.x0 f435199t;

    /* renamed from: u */
    public com.tencent.mm.protobuf.g f435200u;

    /* renamed from: v */
    public long f435201v;

    /* renamed from: w */
    public int f435202w;

    /* renamed from: x */
    public final oh5.g f435203x;

    /* renamed from: y */
    public ef2.b f435204y;

    /* renamed from: z */
    public final MegaVideoPresenter$showLastExitFeedHintEventListener$1 f435205z;

    public p0(Activity activity, String contextId) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        this.f435180a = activity;
        this.f435181b = contextId;
        this.f435182c = "Finder.MegaVideoPresenter";
        this.f435183d = oh5.h.a(q.f435206d);
        this.f435185f = oh5.h.a(new g0(this));
        this.f435186g = oh5.h.a(new s(this));
        this.f435187h = new j7(9);
        this.f435189j = 1;
        this.f435191l = oh5.h.a(f0.f435129d);
        this.f435192m = kotlinx.coroutines.y0.b();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f435193n = new IListener<FinderTimelineRefreshEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.megavideo.topstory.flow.contract.MegaVideoPresenter$autoRefreshEventListener$1
            public MegaVideoPresenter$autoRefreshEventListener$1(final b0 b0Var2) {
                super(b0Var2);
                this.__eventId = 999423702;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderTimelineRefreshEvent event = (FinderTimelineRefreshEvent) iEvent;
                o.g(event, "event");
                v.V(new c(event, this.f113985d));
                return false;
            }
        };
        this.f435194o = new IListener<MegaVideoSeeLaterDeletedEvent>(b0Var2) { // from class: com.tencent.mm.plugin.finder.megavideo.topstory.flow.contract.MegaVideoPresenter$seeLaterDeleteEventListener$1
            public MegaVideoPresenter$seeLaterDeleteEventListener$1(final b0 b0Var2) {
                super(b0Var2);
                this.__eventId = -1264681165;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MegaVideoSeeLaterDeletedEvent event = (MegaVideoSeeLaterDeletedEvent) iEvent;
                o.g(event, "event");
                v.V(new h0(this.f113988d, event));
                return false;
            }
        };
        this.f435195p = oh5.h.a(new i0(this));
        this.f435196q = new IListener<FeedDeleteEvent>(b0Var2) { // from class: com.tencent.mm.plugin.finder.megavideo.topstory.flow.contract.MegaVideoPresenter$feedDeleteListener$1
            public MegaVideoPresenter$feedDeleteListener$1(final b0 b0Var2) {
                super(b0Var2);
                this.__eventId = -108499199;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
                o.g(event, "event");
                v.V(new n(this.f113986d, event));
                return false;
            }
        };
        this.f435203x = oh5.h.a(f.f435128d);
        new IListener<FinderFeedDislikeEvent>(b0Var2) { // from class: com.tencent.mm.plugin.finder.megavideo.topstory.flow.contract.MegaVideoPresenter$feedDislikeListener$1
            {
                this.__eventId = -633386071;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x004b A[EDGE_INSN: B:54:0x004b->B:19:0x004b BREAK  A[LOOP:0: B:3:0x0017->B:57:?], SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:57:? A[LOOP:0: B:3:0x0017->B:57:?, LOOP_END, SYNTHETIC] */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r14) {
                /*
                    Method dump skipped, instructions count: 317
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.megavideo.topstory.flow.contract.MegaVideoPresenter$feedDislikeListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f435205z = new IListener<FinderLongVideoShowLastExitFeedHintEvent>(b0Var2) { // from class: com.tencent.mm.plugin.finder.megavideo.topstory.flow.contract.MegaVideoPresenter$showLastExitFeedHintEventListener$1
            public MegaVideoPresenter$showLastExitFeedHintEventListener$1(final b0 b0Var2) {
                super(b0Var2);
                this.__eventId = 1499630395;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLongVideoShowLastExitFeedHintEvent event = (FinderLongVideoShowLastExitFeedHintEvent) iEvent;
                o.g(event, "event");
                v.V(new l0(this.f113989d, event));
                return false;
            }
        };
        this.D = new HashSet();
        this.E = new HashMap();
        this.F = new Rect();
        this.G = oh5.h.a(l.f435162d);
    }

    public static final void b(p0 p0Var, j5 j5Var, boolean z16) {
        int i16;
        if (p0Var.i()) {
            return;
        }
        kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
        long itemId = j5Var.getItemId();
        g0Var.f292780d = itemId;
        m2.j(p0Var.f435182c, "mega_verify try delete %s, isLV: %b", Long.valueOf(itemId), Boolean.valueOf(z16));
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        ArrayList dataListJustForAdapter = p0Var.j().getDataListJustForAdapter();
        synchronized (dataListJustForAdapter) {
            Iterator it = dataListJustForAdapter.iterator();
            i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                } else {
                    if (((j5) it.next()).getItemId() == g0Var.f292780d) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
        }
        f0Var.f292775d = i16;
        if (i16 <= p0Var.f435202w) {
            m2.j(p0Var.f435182c, "mega_verify skip, index: %d, maxLVExposeIndex: %d", Integer.valueOf(i16), Integer.valueOf(p0Var.f435202w));
        } else {
            m2.j(p0Var.f435182c, "mega_verify delete, index: %d, maxLVExposeIndex: %d", Integer.valueOf(i16), Integer.valueOf(p0Var.f435202w));
            ah0.v.V(new h(z16, p0Var, f0Var, j5Var, g0Var));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(ye2.p0 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ye2.p0.c(ye2.p0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void d() {
        if (this.f435204y == null) {
            return;
        }
        ah0.v.V(new d(this));
    }

    public int e() {
        return j().getDataListJustForAdapter().size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(af2.a aVar, int i16, int i17, long j16) {
        ss0 ss0Var;
        HashMap map = this.E;
        if (map.containsKey(Long.valueOf(aVar.getItemId()))) {
            return;
        }
        boolean zLb = ((d2) ((pa) bv4.n0.c(pa.class))).lb(aVar.getFeedObject().getUserName());
        aVar.getFeedObject().getDescription();
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[10];
        lVarArr[0] = new oh5.l("view_id", "long_video_card");
        lVarArr[1] = new oh5.l("finder_context_id", this.f435181b);
        lVarArr[2] = new oh5.l("comment_scene", 281);
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(aVar.getItemId()));
        lVarArr[4] = new oh5.l("card_idex", Integer.valueOf((i16 - i17) + 1));
        lVarArr[5] = new oh5.l("refresh_num", Integer.valueOf(this.f435189j));
        bm2 flow_card_recommand_reason = aVar.getFeedObject().getFeedObject().getFlow_card_recommand_reason();
        lVarArr[6] = new oh5.l("recommend_reason", flow_card_recommand_reason != null ? flow_card_recommand_reason.getString(0) : null);
        zd2 object_extend = aVar.getFeedObject().getFeedObject().getObject_extend();
        lVarArr[7] = new oh5.l("collection_id", ah0.v.t((object_extend == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null) ? 0L : ss0Var.getLong(0)));
        lVarArr[8] = new oh5.l("follow_type", Integer.valueOf(zLb ? 1 : 0));
        lVarArr[9] = new oh5.l("session_buffer", aVar.getFeedObject().getFeedObject().getSessionBuffer());
        ((kq1.a) vVar).Qb("view_exp", null, ph5.c1.j(lVarArr), 1, true);
        HashSet hashSet = this.D;
        Iterator it = hashSet.iterator();
        int i18 = 0;
        while (true) {
            if (!it.hasNext()) {
                i18 = -1;
                break;
            }
            Object next = it.next();
            if (i18 < 0) {
                ph5.c0.p();
                throw null;
            }
            if ((((Number) ((oh5.o) next).f319915d).longValue() == aVar.getItemId()) == true) {
                break;
            } else {
                i18++;
            }
        }
        if (i18 == -1) {
            hashSet.add(new oh5.o(Long.valueOf(aVar.getItemId()), Integer.valueOf(i16), aVar));
            map.put(Long.valueOf(aVar.getItemId()), Long.valueOf(j16));
        }
    }

    public final void g() {
        b bVar = this.f435184e;
        RecyclerView.LayoutManager layoutManager = bVar != null ? ((f1) bVar).getRecyclerView().getLayoutManager() : null;
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = layoutManager instanceof LinearLayoutManagerWrapper ? (LinearLayoutManagerWrapper) layoutManager : null;
        int i16 = -1;
        int iW = linearLayoutManagerWrapper != null ? linearLayoutManagerWrapper.w() : -1;
        b bVar2 = this.f435184e;
        RecyclerView.LayoutManager layoutManager2 = bVar2 != null ? ((f1) bVar2).getRecyclerView().getLayoutManager() : null;
        LinearLayoutManagerWrapper linearLayoutManagerWrapper2 = layoutManager2 instanceof LinearLayoutManagerWrapper ? (LinearLayoutManagerWrapper) layoutManager2 : null;
        int iY = linearLayoutManagerWrapper2 != null ? linearLayoutManagerWrapper2.y() : -1;
        this.f435202w = Math.max(this.f435202w, iY);
        if (iW < 0 || iY < 0 || iY >= j().getDataListJustForAdapter().size()) {
            return;
        }
        k().c();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = j().getDataListJustForAdapter().iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((j5) it.next()) instanceof af2.a) {
                i16 = i17;
                break;
            }
            i17++;
        }
        k().f("ViewIdMainFeed", iY - i16);
        int i18 = iY + 1;
        while (iW < i18) {
            j5 j5Var = (j5) j().getDataListJustForAdapter().get(iW);
            if (j5Var instanceof af2.a) {
                b bVar3 = this.f435184e;
                h3 h3VarO0 = bVar3 != null ? ((f1) bVar3).getRecyclerView().o0(iW) : null;
                if (h3VarO0 != null && (h3VarO0 instanceof c75.s0)) {
                    c75.s0 s0Var = (c75.s0) h3VarO0;
                    boolean globalVisibleRect = s0Var.itemView.getGlobalVisibleRect(this.F);
                    float fWidth = (s0Var.itemView.getMeasuredWidth() <= 0 || s0Var.itemView.getMeasuredHeight() <= 0) ? 0.0f : (r7.width() * r7.height()) / (s0Var.itemView.getMeasuredWidth() * s0Var.itemView.getMeasuredHeight());
                    if (globalVisibleRect && fWidth >= ((Number) ((oh5.n) this.G).getValue()).floatValue()) {
                        f((af2.a) j5Var, iW, i16, jCurrentTimeMillis);
                    }
                }
            }
            iW++;
        }
    }

    public boolean h() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.W5).getValue()).p()).intValue() == 3;
    }

    public final boolean i() {
        return ((Boolean) ((oh5.n) this.f435203x).getValue()).booleanValue();
    }

    public final MegaVideoFlowLoader j() {
        return (MegaVideoFlowLoader) ((oh5.n) this.f435186g).getValue();
    }

    public final bf2.a k() {
        return (bf2.a) ((oh5.n) this.f435191l).getValue();
    }

    public final al2 l() {
        return (al2) ((oh5.n) this.f435185f).getValue();
    }

    public void m(c75.s0 holder, int i16, String playSessionId, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(playSessionId, "playSessionId");
        j5 j5Var = (j5) holder.f20435i;
        if (!(j5Var instanceof af2.a)) {
            m2.e(this.f435182c, "jumpLongVideoShare fail, feed=" + j5Var, null);
            return;
        }
        af2.a aVar = (af2.a) j5Var;
        o(aVar, i16);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        n(2, context, holder, aVar.getFeedObject(), i16, playSessionId, z16);
    }

    public final void n(int i16, Context context, c75.s0 s0Var, FinderItem finderItem, int i17, String str, boolean z16) {
        FinderVideoLayout finderVideoLayout;
        o9 videoView;
        ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).fa(hj1.b.f262067v);
        bf2.a aVarK = k();
        aVarK.getClass();
        n53.w wVar = aVarK.f15055l;
        if (wVar != null) {
            UR_720C.UR_A58C(((n53.x) wVar).getCppPointer(), 6, "ViewIdMainFeed");
        }
        ((FinderVideoRecycler) this.f435187h.f424994h).P3(this.f435180a);
        long currentPlayMs = (s0Var == null || (finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k)) == null || (videoView = finderVideoLayout.getVideoView()) == null || this.f435188i != finderItem.getId()) ? 0L : videoView.getCurrentPlayMs();
        if (currentPlayMs <= 0) {
            currentPlayMs = we2.u0.f391426a.j(finderItem);
            if (currentPlayMs <= 0) {
                kg2 playhistory_info = finderItem.getFeedObject().getPlayhistory_info();
                currentPlayMs = playhistory_info != null ? playhistory_info.getInteger(0) : 0;
            }
        }
        long j16 = currentPlayMs;
        sq2.k.b(context, this.f435181b, finderItem, j16, z16, str);
        ((xe2.f) bv4.n0.c(xe2.f.class)).da(context, null);
        m2.j(this.f435182c, "source " + i16 + " jumpToFinderLongVideoShareUI position=" + i17 + " MegaVideoCardFeed:" + finderItem + ",playTime=" + j16, null);
    }

    public final void o(af2.a aVar, int i16) {
        ss0 ss0Var;
        Iterator it = j().getDataListJustForAdapter().iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            } else if (((j5) it.next()) instanceof af2.a) {
                break;
            } else {
                i17++;
            }
        }
        boolean zLb = ((d2) ((pa) bv4.n0.c(pa.class))).lb(aVar.getFeedObject().getUserName());
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[10];
        lVarArr[0] = new oh5.l("view_id", "long_video_card");
        lVarArr[1] = new oh5.l("finder_context_id", this.f435181b);
        lVarArr[2] = new oh5.l("comment_scene", 281);
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(aVar.getItemId()));
        lVarArr[4] = new oh5.l("card_idex", Integer.valueOf((i16 - i17) + 1));
        lVarArr[5] = new oh5.l("refresh_num", Integer.valueOf(this.f435189j));
        bm2 flow_card_recommand_reason = aVar.getFeedObject().getFeedObject().getFlow_card_recommand_reason();
        lVarArr[6] = new oh5.l("recommend_reason", flow_card_recommand_reason != null ? flow_card_recommand_reason.getString(0) : null);
        zd2 object_extend = aVar.getFeedObject().getFeedObject().getObject_extend();
        lVarArr[7] = new oh5.l("collection_id", ah0.v.t((object_extend == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null) ? 0L : ss0Var.getLong(0)));
        lVarArr[8] = new oh5.l("follow_type", Integer.valueOf(zLb ? 1 : 0));
        lVarArr[9] = new oh5.l("session_buffer", aVar.getFeedObject().getFeedObject().getSessionBuffer());
        ((kq1.a) vVar).Qb("view_clk", null, ph5.c1.j(lVarArr), 1, false);
    }

    public final void p() {
        kotlinx.coroutines.x0 x0Var;
        boolean zI = i();
        String str = this.f435182c;
        if (zI) {
            m2.j(str, "mega_verify start fail as closeDetectionValidity", null);
            return;
        }
        m2.j(str, "mega_verify start", null);
        q2 q2Var = this.f435197r;
        if (q2Var != null && ((b3) q2Var).a()) {
            m2.j(str, "mega_verify start fail as job active", null);
            return;
        }
        kotlinx.coroutines.b0 b0VarA = u2.a(null, 1, null);
        this.f435197r = b0VarA;
        this.f435198s = kotlinx.coroutines.y0.a(p1.f293216c.plus(b0VarA));
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        q2 q2Var2 = this.f435197r;
        kotlin.jvm.internal.o.e(q2Var2, "null cannot be cast to non-null type kotlinx.coroutines.CompletableJob");
        this.f435199t = kotlinx.coroutines.y0.a(f3Var.plus((kotlinx.coroutines.b0) q2Var2));
        if (this.f435197r == null || (x0Var = this.f435198s) == null) {
            m2.j(str, "mega_verify start fail as coroutine", null);
        } else {
            kotlinx.coroutines.l.d(x0Var, null, null, new n0(this, null), 3, null);
        }
    }
}
