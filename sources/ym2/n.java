package ym2;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.q0;
import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.autoplay.FinderVideoAutoPlayManager;
import com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner;
import com.tencent.mm.plugin.finder.view.FinderLiveRoomBanner;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import dz0.qa;
import f12.a1;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import md2.k4;
import oh5.f0;
import ph5.c0;
import ph5.o1;
import s72.j1;
import sf2.c3;
import sf2.f1;
import sf2.j5;
import wq4.q04;
import x52.nl;
import xm2.h9;

/* loaded from: classes2.dex */
public class n implements a0 {

    /* renamed from: s */
    public static final c f437809s = new c(null);

    /* renamed from: t */
    public static final Set f437810t = o1.a(2003);

    /* renamed from: c */
    public RecyclerView f437813c;

    /* renamed from: e */
    public z f437815e;

    /* renamed from: n */
    public int f437824n;

    /* renamed from: o */
    public boolean f437825o;

    /* renamed from: q */
    public int f437827q;

    /* renamed from: r */
    public final boolean f437828r;

    /* renamed from: a */
    public String f437811a = "FinderFeedSelectorAdapter" + hashCode();

    /* renamed from: b */
    public final int f437812b = a3.f181960a.getResources().getDisplayMetrics().heightPixels;

    /* renamed from: d */
    public int f437814d = -1;

    /* renamed from: f */
    public final Rect f437816f = new Rect();

    /* renamed from: g */
    public q0 f437817g = new q0(false, 0, null, null, 0, 0, null, null, 255, null);

    /* renamed from: h */
    public int f437818h = 1;

    /* renamed from: i */
    public long f437819i = -1;

    /* renamed from: j */
    public final aq2.c f437820j = new aq2.c(this.f437811a);

    /* renamed from: k */
    public boolean f437821k = true;

    /* renamed from: l */
    public final oh5.g f437822l = oh5.h.a(j.f437803d);

    /* renamed from: m */
    public final oh5.g f437823m = oh5.h.a(k.f437804d);

    /* renamed from: p */
    public int f437826p = -1;

    public n() {
        ((a1) ((qa) n0.c(qa.class))).getClass();
        k4 k4Var = k4.f304092a;
        this.f437828r = ((Number) ((o32.g) ((oh5.n) nl.R2).getValue()).p()).intValue() == 0;
    }

    public static void f(n nVar, Set set, boolean z16, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkSelectedInternal");
        }
        if ((i16 & 1) != 0) {
            c3 c3Var = c3.f355288d;
            set = c3.f355289e;
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        if ((i16 & 4) != 0) {
            str = "";
        }
        nVar.e(set, z16, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i16, boolean z16) {
        Object next;
        v42.c f123424r;
        v42.c f123424r2;
        q0 q0VarJ = j(i16, null);
        if (q0VarJ == null || q0VarJ.f97004e != 9) {
            return;
        }
        m2.j(this.f437811a, "lxltest111 autoPlayOrPauseDragFeed:" + i16 + " play:" + z16, null);
        BaseFinderFeed baseFinderFeedK = k(f437809s.a(q0VarJ.f97005f, this.f437818h));
        s0 s0Var = q0VarJ.f97006g;
        if (s0Var != null) {
            Iterator it = c0.i(s0Var.itemView.findViewById(R.id.e_k), s0Var.itemView.findViewById(R.id.svt)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((h9) next) != null) {
                        break;
                    }
                }
            }
            h9 h9Var = (h9) next;
            if (h9Var != null) {
                if (!z16) {
                    h9.c(h9Var, false, 1, null);
                    return;
                } else {
                    h9Var.setMute(true);
                    h9Var.e(s0Var.getAdapterPosition(), null, baseFinderFeedK);
                    return;
                }
            }
            if (((ViewGroup) s0Var.itemView.findViewById(R.id.fq1)) != null) {
                Object obj = s0Var.f20435i;
                f1 f1Var = obj instanceof f1 ? (f1) obj : null;
                if (f1Var == null) {
                    return;
                }
                if (!z16) {
                    FinderLiveRoomBanner finderLiveRoomBanner = (FinderLiveRoomBanner) s0Var.itemView.findViewById(R.id.fs3);
                    if (finderLiveRoomBanner == null || (f123424r = finderLiveRoomBanner.getF123424r()) == null) {
                        return;
                    }
                    ((j1) f123424r).N3(s0Var, false);
                    return;
                }
                FinderLiveRoomBanner finderLiveRoomBanner2 = (FinderLiveRoomBanner) s0Var.itemView.findViewById(R.id.fs3);
                FinderLiveRoomBanner finderLiveRoomBanner3 = (FinderLiveRoomBanner) s0Var.itemView.findViewById(R.id.fs3);
                if (finderLiveRoomBanner3 == null || (f123424r2 = finderLiveRoomBanner3.getF123424r()) == null) {
                    return;
                }
                ((j1) f123424r2).M3(s0Var, finderLiveRoomBanner2 != null ? finderLiveRoomBanner2.getMediaView() : null, f1Var);
            }
        }
    }

    public final d b(d feedList, j5 feed, s0 holder) {
        kotlin.jvm.internal.o.g(feedList, "feedList");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (this.f437828r) {
            if (f437810t.contains(Integer.valueOf(feed.h()))) {
                feedList.f437792c.add(new d(feed, holder));
            }
        }
        return feedList;
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x042d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.String r23, int r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 1200
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ym2.n.c(java.lang.String, int, boolean):void");
    }

    public void d(boolean z16) {
        f(this, null, z16, "checkSelected", 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:292:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0381 A[LOOP:2: B:236:0x014c->B:337:0x0381, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x039d A[EDGE_INSN: B:373:0x039d->B:339:0x039d BREAK  A[LOOP:2: B:236:0x014c->B:337:0x0381], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(java.util.Set r38, boolean r39, java.lang.String r40) {
        /*
            Method dump skipped, instructions count: 1182
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ym2.n.e(java.util.Set, boolean, java.lang.String):void");
    }

    public final void g(q0 feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        int i16 = feed.f97005f;
        int i17 = this.f437826p;
        if (i16 == i17 || i17 < 0) {
            return;
        }
        a(i17, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:304:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0645  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(java.util.List r26, com.tencent.mm.plugin.finder.assist.q0 r27) {
        /*
            Method dump skipped, instructions count: 1752
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ym2.n.h(java.util.List, com.tencent.mm.plugin.finder.assist.q0):void");
    }

    public final void i(List source, q0 feed) {
        z zVar;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(feed, "feed");
        aq2.c cVar = this.f437820j;
        cVar.c("onFeedUnSelected begin");
        if (m(feed, "dispatchOnFeedUnSelected") && (zVar = this.f437815e) != null) {
            s0 s0Var = feed.f97006g;
            kotlin.jvm.internal.o.d(s0Var);
            m2.j("Finder.VideoAutoPlayManager", "onFeedUnSelected position:" + feed.f97005f, null);
            h9 h9VarT0 = ((FinderVideoAutoPlayManager) zVar).t0(s0Var);
            if (h9VarT0 != null) {
                h9VarT0.setSelectedToPlay(false);
            }
        }
        cVar.c("onFeedUnSelected end");
    }

    public q0 j(int i16, s0 s0Var) {
        s0 s0Var2;
        f0 f0Var;
        LinkedList<q04> mediaList;
        q04 q04Var;
        if (s0Var == null) {
            RecyclerView recyclerView = this.f437813c;
            h3 h3VarP0 = recyclerView != null ? recyclerView.p0(i16, false) : null;
            s0Var2 = h3VarP0 instanceof s0 ? (s0) h3VarP0 : null;
        } else {
            s0Var2 = s0Var;
        }
        if (s0Var2 == null) {
            m2.s(this.f437811a, "handleOnPageSelected return for holder:" + s0Var2 + " position:" + i16, null);
            return null;
        }
        Object obj = s0Var2.f20435i;
        j5 j5Var = obj instanceof j5 ? (j5) obj : null;
        if (j5Var == null) {
            m2.s(this.f437811a, "handleOnPageSelected return for item:" + j5Var + " position:" + i16, null);
            return null;
        }
        FeedData feedDataO = o(j5Var);
        q0 q0Var = new q0(false, 0L, null, null, 0, 0, null, null, 255, null);
        q0Var.f97004e = j5Var.h();
        q0Var.f97005f = i16;
        q0Var.f97006g = s0Var2;
        q0Var.f97001b = j5Var.getItemId();
        q0Var.f97003d = feedDataO;
        q0Var.f97007h = j5Var;
        View viewN = s0Var2.n(R.id.fs3);
        LinkedList<q04> mediaList2 = feedDataO != null ? feedDataO.getMediaList() : null;
        if (viewN == null || mediaList2 == null) {
            f0Var = null;
        } else {
            FinderBaseMediaBanner finderBaseMediaBanner = (FinderBaseMediaBanner) viewN;
            if (finderBaseMediaBanner.getFocusPosition() >= 0 && finderBaseMediaBanner.getFocusPosition() < mediaList2.size()) {
                q04 q04Var2 = (q04) ph5.n0.Y(mediaList2, finderBaseMediaBanner.getFocusPosition());
                String string = q04Var2 != null ? q04Var2.getString(9) : null;
                if (string == null) {
                    string = "";
                }
                q0Var.f97002c = string;
            }
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            String string2 = (feedDataO == null || (mediaList = feedDataO.getMediaList()) == null || (q04Var = (q04) ph5.n0.Y(mediaList, 0)) == null) ? null : q04Var.getString(9);
            q0Var.f97002c = string2 != null ? string2 : "";
        }
        return q0Var;
    }

    public final BaseFinderFeed k(int i16) {
        RecyclerView recyclerView = this.f437813c;
        kotlin.jvm.internal.o.d(recyclerView);
        c2 adapter = recyclerView.getAdapter();
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.WxRecyclerAdapter<*>");
        Object objY = ph5.n0.Y(((WxRecyclerAdapter) adapter).getData(), i16);
        if (objY instanceof BaseFinderFeed) {
            return (BaseFinderFeed) objY;
        }
        return null;
    }

    public boolean l(long j16) {
        Object next;
        RecyclerView recyclerView = this.f437813c;
        kotlin.jvm.internal.o.d(recyclerView);
        c2 adapter = recyclerView.getAdapter();
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.WxRecyclerAdapter<*>");
        Iterator it = ((WxRecyclerAdapter) adapter).getData().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((c75.c) next).getItemId() == j16) {
                break;
            }
        }
        return next != null;
    }

    public final boolean m(q0 q0Var, String invokeSource) {
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        if (q0Var == null) {
            m2.s(this.f437811a, invokeSource + " checkFeedValid return for feed:" + q0Var, null);
            return false;
        }
        boolean z16 = q0Var.f97000a;
        if (!z16) {
            m2.s(this.f437811a, invokeSource + " checkFeedValid return for isValid:" + z16, null);
            return false;
        }
        if (q0Var.f97005f < 0) {
            m2.s(this.f437811a, invokeSource + " checkFeedValid return for position:" + q0Var.f97005f, null);
            return false;
        }
        if (q0Var.f97001b == 0) {
            m2.s(this.f437811a, invokeSource + " checkFeedValid return for feedId:" + q0Var.f97001b, null);
            return false;
        }
        if (q0Var.f97006g != null) {
            return true;
        }
        m2.s(this.f437811a, invokeSource + " checkFeedValid return for holder:" + q0Var.f97006g, null);
        return false;
    }

    public final void n(RecyclerView recyclerView, long j16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (this.f437819i == j16) {
            return;
        }
        Context context = recyclerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        h42.n nVarM3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).M3(this.f437814d);
        if (nVarM3 != null) {
            m2.j(this.f437811a, "publishFocusView: targetFeedId = " + j16 + ", lastFocusFeedId = " + this.f437819i, null);
            h42.a aVarC = nVarM3.c(recyclerView, 6);
            kotlin.jvm.internal.o.e(aVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.event.base.ScrollEvent");
            this.f437819i = ((h42.s) aVarC).f258972k;
            recyclerView.post(new m(nVarM3, aVarC));
        }
    }

    public final FeedData o(j5 feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        if (feed instanceof BaseFinderFeed) {
            return FeedData.Companion.a((BaseFinderFeed) feed);
        }
        if (!(feed instanceof kr)) {
            return null;
        }
        kr krVar = (kr) feed;
        FeedData feedData = new FeedData();
        feedData.setFeedId(krVar.getItemId());
        feedData.setMediaType(krVar.h());
        feedData.setRvFeedList(krVar.f101354f);
        return feedData;
    }
}
