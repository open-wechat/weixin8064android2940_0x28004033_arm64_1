package y62;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.i00;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveInfiniteLoopView;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveNoticeBannerView;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.al2;
import wq4.g21;
import wq4.l52;
import wq4.rv1;
import wq4.sv1;
import wq4.v61;

/* loaded from: classes3.dex */
public final class xl extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f432177m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f432178n;

    /* renamed from: o, reason: collision with root package name */
    public sv1 f432179o;

    /* renamed from: p, reason: collision with root package name */
    public FinderLiveNoticeBannerView f432180p;

    /* renamed from: q, reason: collision with root package name */
    public i00 f432181q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xl(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432177m = "LiveNoticeBannerController";
    }

    public static final void N3(xl xlVar, int i16) {
        xlVar.getClass();
        if (md2.k4.f304092a.A1()) {
            lf0.g gVar = new lf0.g();
            gVar.o("result", i16);
            sv1 sv1Var = xlVar.f432179o;
            gVar.o("display", (sv1Var != null ? sv1Var.getInteger(2) : 0) <= 0 ? 1 : 2);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.X1, gVar.toString(), null, 4, null);
            return;
        }
        lf0.g gVar2 = new lf0.g();
        gVar2.o("result", i16);
        sv1 sv1Var2 = xlVar.f432179o;
        gVar2.o("notice_count", sv1Var2 != null ? sv1Var2.getInteger(2) : 0);
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC2, yc2.q3.f434404z2, gVar2.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public static final void O3(xl xlVar, boolean z16, rv1 rv1Var) {
        xlVar.getClass();
        lf0.g gVar = new lf0.g();
        gVar.o("result", z16 ? 3 : 4);
        gVar.h("notice_id", rv1Var.getString(4));
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.f434404z2, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public static final void P3(xl xlVar, sv1 sv1Var) throws JSONException, Resources.NotFoundException {
        LinkedList list;
        com.tencent.mm.plugin.finder.live.view.kc kcVar;
        com.tencent.mm.plugin.finder.live.view.kc kcVar2;
        aj0.c liveStatus;
        xlVar.getClass();
        if (md2.k4.f304092a.A1()) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h4 h4Var = yc2.h0.f433913i;
            yc2.i1 i1Var = yc2.i1.f433982o;
            h4Var.getClass();
            h4Var.f433948e0 = i1Var;
            sv1 sv1Var2 = xlVar.f432179o;
            LinkedList list2 = sv1Var2 != null ? sv1Var2.getList(0) : null;
            boolean z16 = list2 == null || list2.isEmpty();
            cc2.d2 d2Var = cc2.g2.f22260l;
            if (z16) {
                MMActivity mMActivityA3 = xlVar.A3();
                if (mMActivityA3 != null) {
                    d2Var.c(mMActivityA3, sv1Var, null, true);
                    return;
                }
                return;
            }
            MMActivity mMActivityA32 = xlVar.A3();
            if (mMActivityA32 != null) {
                d2Var.d(mMActivityA32, sv1Var, null, true);
                return;
            }
            return;
        }
        if (sv1Var == null || (list = sv1Var.getList(0)) == null) {
            return;
        }
        LinkedList linkedList = list.isEmpty() ^ true ? list : null;
        if (linkedList != null) {
            if (linkedList.size() != 1) {
                bv4.m mVarC = bv4.n0.c(v52.d5.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.za zaVarSc = v52.d5.sc((v52.d5) mVarC, ((zd2.v0) xlVar.business(zd2.v0.class)).f444185n, xlVar.B3(), false, new al2(), 0, 16, null);
                com.tencent.mm.plugin.finder.profile.widget.b4 b4Var = (com.tencent.mm.plugin.finder.profile.widget.b4) zaVarSc;
                b4Var.F = true;
                String strValueOf = String.valueOf(nt0.kc.c());
                kotlin.jvm.internal.o.g(strValueOf, "<set-?>");
                b4Var.E = strValueOf;
                b4Var.G = new wl(xlVar);
                b4Var.H = 105;
                pp2.za.a(zaVarSc, sv1Var, null, false, null, 0, 0, null, 126, null);
                return;
            }
            rv1 rv1Var = (rv1) ph5.n0.X(linkedList);
            if (rv1Var == null || (kcVar = xlVar.f208501e) == null || kcVar.getLiveStatus() == null) {
                return;
            }
            if (xlVar.f432181q == null && (kcVar2 = xlVar.f208501e) != null && (liveStatus = kcVar2.getLiveStatus()) != null) {
                i00 i00Var = new i00(xlVar.B3(), xlVar.getStore().getLiveRoomData(), liveStatus, null, null);
                i00Var.f106941u = new ol(xlVar);
                i00Var.f106942v = 105;
                xlVar.f432181q = i00Var;
            }
            i00 i00Var2 = xlVar.f432181q;
            if (i00Var2 != null) {
                i00Var2.c0(new qd2.y(rv1Var));
                i00Var2.f106940t = false;
                i00Var2.f106933m.performClick();
            }
        }
    }

    public final FinderLiveInfiniteLoopView Q3() {
        return (FinderLiveInfiniteLoopView) F3(R.id.teh);
    }

    public final FinderLiveNoticeBannerView R3() {
        FinderLiveNoticeBannerView finderLiveNoticeBannerView = this.f432180p;
        if (finderLiveNoticeBannerView != null) {
            return finderLiveNoticeBannerView;
        }
        FinderLiveNoticeBannerView finderLiveNoticeBannerView2 = new FinderLiveNoticeBannerView(B3());
        finderLiveNoticeBannerView2.setOnClickListener(new pl(this));
        s65.a1.h(finderLiveNoticeBannerView2, new ql(this));
        this.f432180p = finderLiveNoticeBannerView2;
        return finderLiveNoticeBannerView2;
    }

    public final void S3() throws Resources.NotFoundException {
        FinderLiveInfiniteLoopView finderLiveInfiniteLoopViewQ3;
        LinkedList list;
        if (Q3() == null) {
            return;
        }
        sv1 sv1Var = this.f432179o;
        boolean z16 = false;
        rv1 rv1Var = (sv1Var == null || (list = sv1Var.getList(0)) == null) ? null : (rv1) ph5.n0.X(list);
        if (rv1Var != null || md2.k4.f304092a.A1()) {
            FinderLiveInfiniteLoopView finderLiveInfiniteLoopViewQ32 = Q3();
            if (finderLiveInfiniteLoopViewQ32 != null) {
                if (!finderLiveInfiniteLoopViewQ32.f111148p.contains(R3())) {
                    z16 = true;
                }
            }
            if (z16 && (finderLiveInfiniteLoopViewQ3 = Q3()) != null) {
                finderLiveInfiniteLoopViewQ3.c(R3());
            }
            R3().b(rv1Var);
        } else {
            FinderLiveNoticeBannerView finderLiveNoticeBannerViewR3 = R3();
            FinderLiveInfiniteLoopView finderLiveInfiniteLoopViewQ33 = Q3();
            if (finderLiveInfiniteLoopViewQ33 != null) {
                finderLiveInfiniteLoopViewQ33.f(finderLiveNoticeBannerViewR3);
            }
        }
        FinderLiveInfiniteLoopView finderLiveInfiniteLoopViewQ34 = Q3();
        if (finderLiveInfiniteLoopViewQ34 != null) {
            finderLiveInfiniteLoopViewQ34.post(new vl(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) throws Resources.NotFoundException {
        LinkedList list;
        Object next;
        String strE0;
        LinkedList list2;
        LinkedList list3;
        super.onLiveMsg(g21Var);
        if (!this.f432178n || g21Var == null || (list = g21Var.getList(15)) == null) {
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((l52) next).getInteger(0) == 30023) {
                    break;
                }
            }
        }
        l52 l52Var = (l52) next;
        if (l52Var != null) {
            sv1 sv1Var = new sv1();
            com.tencent.mm.protobuf.g byteString = l52Var.getByteString(1);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG == null) {
                sv1Var = null;
            } else {
                try {
                    sv1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            StringBuilder sb6 = new StringBuilder("onLiveMsg: update notice list, size=");
            sb6.append((sv1Var == null || (list3 = sv1Var.getList(0)) == null) ? null : Integer.valueOf(list3.size()));
            sb6.append(", ids = ");
            if (sv1Var == null || (list2 = sv1Var.getList(0)) == null) {
                strE0 = null;
            } else {
                ArrayList arrayList = new ArrayList(ph5.d0.q(list2, 10));
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    arrayList.add(((rv1) it5.next()).getString(4));
                }
                strE0 = ph5.n0.e0(arrayList, "|", null, null, 0, null, null, 62, null);
            }
            sb6.append(strE0);
            com.tencent.mm.sdk.platformtools.m2.j(this.f432177m, sb6.toString(), null);
            this.f432179o = sv1Var;
            S3();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        boolean zY = ah0.v.y(v61Var != null ? v61Var.getInteger(12) : 0, 8);
        com.tencent.mm.sdk.platformtools.m2.j(this.f432177m, "noticeBannerSwitch set to " + zY, null);
        this.f432178n = zY;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        if (((zd2.v0) business(zd2.v0.class)).W4() && this.f432178n) {
            S3();
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f432180p = null;
        this.f432181q = null;
    }
}
