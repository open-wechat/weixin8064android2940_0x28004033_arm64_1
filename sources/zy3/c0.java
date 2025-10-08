package zy3;

import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.model.h3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import pw3.x0;
import rd5.t0;
import rg0.j1;
import wq4.xx5;

/* loaded from: classes4.dex */
public final class c0 implements u0 {

    /* renamed from: d */
    public final MvvmList f448241d;

    /* renamed from: e */
    public final int f448242e;

    /* renamed from: f */
    public int f448243f;

    /* renamed from: g */
    public long f448244g;

    /* renamed from: h */
    public final ArrayList f448245h;

    public c0(MvvmList liveList) {
        kotlin.jvm.internal.o.g(liveList, "liveList");
        this.f448241d = liveList;
        this.f448242e = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_timeline_unread_jump_preload_max_count_android, 3);
        this.f448244g = -1L;
        this.f448245h = new ArrayList();
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("doNetPreload", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader");
        m2.j("MicroMsg.Improve.UnreadLoader", "preload retryCount:" + this.f448243f + " snsid:" + x0.t0(this.f448244g), null);
        j1.n().f345592b.g(new h3(this.f448244g, 0L, 2));
        SnsMethodCalculate.markEndTimeMs("doNetPreload", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader");
    }

    public final ArrayList b() {
        SnsMethodCalculate.markStartTimeMs("getUnreadList", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader");
        ArrayList arrayList = this.f448245h;
        SnsMethodCalculate.markEndTimeMs("getUnreadList", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader");
        return arrayList;
    }

    public final void c(ArrayList feedList) {
        c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("preload", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader");
        kotlin.jvm.internal.o.g(feedList, "feedList");
        this.f448245h.clear();
        Iterator it = feedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            synchronized (ug0.k.f372755i) {
                j1.b().c();
                if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(pz3.g.class);
            }
            nz3.p pVarM3 = ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).M3(x0.E0(str));
            if (pVarM3 == null) {
                this.f448245h.clear();
                break;
            }
            this.f448245h.add(new pz3.a(pVarM3, true));
        }
        this.f448244g = x0.E0((String) ph5.n0.V(feedList)) + 1;
        a();
        SnsMethodCalculate.markEndTimeMs("preload", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader");
        if (n1Var instanceof h3) {
            h3 h3Var = (h3) n1Var;
            if (h3Var.O()) {
                xx5 xx5VarL = h3Var.L();
                int size = xx5VarL.f414710f.size();
                m2.j("MicroMsg.Improve.UnreadLoader", "errType:" + i16 + ", errCode:" + i17 + " size:" + size, null);
                LinkedList ObjectList = xx5VarL.f414710f;
                kotlin.jvm.internal.o.f(ObjectList, "ObjectList");
                if (!ObjectList.isEmpty()) {
                    ((t0) t0.f344539d).a(new b0(this, size, xx5VarL));
                } else {
                    int i18 = this.f448243f;
                    if (i18 > this.f448242e) {
                        m2.j("MicroMsg.Improve.UnreadLoader", "drop preload unread fault, too many times!!", null);
                    } else {
                        this.f448243f = i18 + 1;
                        a();
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveUnreadLoader");
    }
}
