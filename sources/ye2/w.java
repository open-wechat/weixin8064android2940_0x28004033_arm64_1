package ye2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.LinearLayoutManagerWrapper;
import dz0.d2;
import dz0.pa;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import sf2.j5;
import wq4.bm2;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class w extends s65.m0 {

    /* renamed from: a */
    public final /* synthetic */ p0 f435220a;

    /* renamed from: b */
    public final /* synthetic */ RecyclerView f435221b;

    public w(p0 p0Var, RecyclerView recyclerView) {
        this.f435220a = p0Var;
        this.f435221b = recyclerView;
    }

    public static final int f(p0 p0Var) {
        Iterator it = p0Var.j().getDataListJustForAdapter().iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (((j5) it.next()) instanceof af2.a) {
                return i16;
            }
            i16++;
        }
        return -1;
    }

    @Override // s65.m0
    public float b(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return ((Number) ((oh5.n) this.f435220a.G).getValue()).floatValue();
    }

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        int i16;
        int i17;
        ss0 ss0Var;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        p0 p0Var = this.f435220a;
        if (p0Var.f435190k) {
            p0Var.d();
            p0Var.k().c();
            HashSet hashSet = new HashSet();
            RecyclerView recyclerView = this.f435221b;
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.megavideo.topstory.flow.LinearLayoutManagerWrapper");
            int iW = ((LinearLayoutManagerWrapper) layoutManager).w();
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.megavideo.topstory.flow.LinearLayoutManagerWrapper");
            int iY = ((LinearLayoutManagerWrapper) layoutManager2).y();
            p0Var.f435202w = Math.max(p0Var.f435202w, iY);
            int iF = f(p0Var);
            p0Var.k().f("ViewIdMainFeed", iY - iF);
            HashSet hashSet2 = p0Var.D;
            int i18 = 1;
            boolean z16 = !hashSet2.isEmpty();
            HashMap map = p0Var.E;
            if (z16) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    oh5.o oVar = (oh5.o) it.next();
                    int iIntValue = ((Number) oVar.f319916e).intValue();
                    Object obj = oVar.f319916e;
                    if (iIntValue < iW || ((Number) obj).intValue() > iY) {
                        if (iF < 0) {
                            iF = f(p0Var);
                        }
                        int iIntValue2 = (((Number) obj).intValue() - iF) + i18;
                        pa paVar = (pa) bv4.n0.c(pa.class);
                        af2.a aVar = (af2.a) oVar.f319917f;
                        boolean zLb = ((d2) paVar).lb(aVar.getFeedObject().getUserName());
                        Object obj2 = oVar.f319915d;
                        Long lValueOf = (Long) map.get(obj2);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jCurrentTimeMillis);
                        }
                        kotlin.jvm.internal.o.d(lValueOf);
                        long jLongValue = jCurrentTimeMillis - lValueOf.longValue();
                        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                        oh5.l[] lVarArr = new oh5.l[11];
                        i16 = iY;
                        i17 = iW;
                        int i19 = iF;
                        lVarArr[0] = new oh5.l("view_id", "long_video_card");
                        lVarArr[1] = new oh5.l("finder_context_id", p0Var.f435181b);
                        lVarArr[2] = new oh5.l("comment_scene", 281);
                        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(((Number) obj2).longValue()));
                        lVarArr[4] = new oh5.l("card_idex", Integer.valueOf(iIntValue2));
                        lVarArr[5] = new oh5.l("refresh_num", Integer.valueOf(p0Var.f435189j));
                        bm2 flow_card_recommand_reason = aVar.getFeedObject().getFeedObject().getFlow_card_recommand_reason();
                        lVarArr[6] = new oh5.l("recommend_reason", flow_card_recommand_reason != null ? flow_card_recommand_reason.getString(0) : null);
                        zd2 object_extend = aVar.getFeedObject().getFeedObject().getObject_extend();
                        lVarArr[7] = new oh5.l("collection_id", ah0.v.t((object_extend == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null) ? 0L : ss0Var.getLong(0)));
                        lVarArr[8] = new oh5.l("follow_type", Integer.valueOf(zLb ? 1 : 0));
                        lVarArr[9] = new oh5.l("session_buffer", aVar.getFeedObject().getFeedObject().getSessionBuffer());
                        lVarArr[10] = new oh5.l("expose_time_ms", Long.valueOf(jLongValue));
                        ((kq1.a) vVar).Qb("view_unexp", null, ph5.c1.j(lVarArr), 1, true);
                        hashSet.add(oVar);
                        iF = i19;
                    } else {
                        i16 = iY;
                        i17 = iW;
                    }
                    iY = i16;
                    iW = i17;
                    i18 = 1;
                }
            }
            Iterator it5 = hashSet.iterator();
            while (it5.hasNext()) {
                map.remove(((oh5.o) it5.next()).f319915d);
            }
            hashSet2.removeAll(hashSet);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Iterator it6 = exposedHolders.iterator();
            while (it6.hasNext()) {
                h3 h3Var = (h3) it6.next();
                if (h3Var instanceof c75.s0) {
                    Object obj3 = ((c75.s0) h3Var).f20435i;
                    if (obj3 instanceof af2.a) {
                        af2.a aVar2 = (af2.a) obj3;
                        if (!map.containsKey(Long.valueOf(aVar2.getItemId()))) {
                            int iF2 = iF < 0 ? f(p0Var) : iF;
                            Iterator it7 = p0Var.j().getDataListJustForAdapter().iterator();
                            int i26 = 0;
                            while (true) {
                                if (!it7.hasNext()) {
                                    i26 = -1;
                                    break;
                                } else {
                                    if (((j5) it7.next()).getItemId() == aVar2.getItemId()) {
                                        break;
                                    } else {
                                        i26++;
                                    }
                                }
                            }
                            int i27 = i26;
                            p0Var.f(aVar2, i27, iF2, jCurrentTimeMillis2);
                            if (!p0Var.j().f113968p && p0Var.e() - i27 <= p0Var.j().f113967o) {
                                a.a(p0Var, false, 1, null);
                            }
                            iF = iF2;
                        }
                    }
                }
            }
        }
    }
}
