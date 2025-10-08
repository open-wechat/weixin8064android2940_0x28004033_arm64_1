package zd2;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import qb2.cd;
import wq4.ao1;
import wq4.cu2;
import wq4.en2;
import wq4.gu2;
import wq4.ix1;
import wq4.jn2;
import wq4.kp0;
import wq4.ks5;
import wq4.ok5;
import wq4.os5;
import wq4.pr0;
import wq4.ri1;
import wq4.wx0;
import wq4.xx0;
import wq4.yw3;
import wq4.zk2;

/* loaded from: classes3.dex */
public final class c6 extends e {

    /* renamed from: y1 */
    public static final s5 f443643y1 = new s5(null);
    public String A;
    public boolean B;
    public String C;
    public zk2 D;
    public en2 E;
    public long F;
    public final LiveMutableData G;
    public yw3 H;
    public os5 I;

    /* renamed from: J */
    public long f443644J;
    public com.tencent.mm.protobuf.g K;
    public com.tencent.mm.protobuf.g L;
    public String M;
    public ao1 N;
    public boolean P;
    public final HashMap Q;
    public final HashMap R;
    public final HashMap S;
    public ri1 T;
    public boolean U;
    public String V;
    public kp0 W;
    public xx0 X;
    public cd Y;
    public wx0 Z;

    /* renamed from: f */
    public boolean f443645f;

    /* renamed from: g */
    public boolean f443646g;

    /* renamed from: h */
    public final kotlinx.coroutines.flow.i2 f443647h;

    /* renamed from: i */
    public boolean f443648i;

    /* renamed from: l1 */
    public final LiveMutableData f443649l1;

    /* renamed from: m */
    public boolean f443650m;

    /* renamed from: n */
    public ao1 f443651n;

    /* renamed from: o */
    public bh0.a f443652o;

    /* renamed from: p */
    public boolean f443653p;

    /* renamed from: p0 */
    public gu2 f443654p0;

    /* renamed from: p1 */
    public boolean f443655p1;

    /* renamed from: q */
    public final LinkedList f443656q;

    /* renamed from: q1 */
    public boolean f443657q1;

    /* renamed from: r */
    public List f443658r;

    /* renamed from: r1 */
    public List f443659r1;

    /* renamed from: s */
    public String f443660s;

    /* renamed from: s1 */
    public int f443661s1;

    /* renamed from: t */
    public final LiveMutableData f443662t;

    /* renamed from: t1 */
    public final LiveMutableData f443663t1;

    /* renamed from: u */
    public int f443664u;

    /* renamed from: u1 */
    public String f443665u1;

    /* renamed from: v */
    public final kotlinx.coroutines.flow.i2 f443666v;

    /* renamed from: v1 */
    public final Map f443667v1;

    /* renamed from: w */
    public sf2.j5 f443668w;

    /* renamed from: w1 */
    public final Map f443669w1;

    /* renamed from: x */
    public long f443670x;

    /* renamed from: x0 */
    public jn2 f443671x0;

    /* renamed from: x1 */
    public ix1 f443672x1;

    /* renamed from: y */
    public final ArrayList f443673y;

    /* renamed from: y0 */
    public ks5 f443674y0;

    /* renamed from: z */
    public boolean f443675z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443647h = kotlinx.coroutines.flow.h3.a(Boolean.FALSE);
        this.f443652o = new bh0.a(new LinkedList(), null);
        this.f443653p = true;
        this.f443656q = new LinkedList();
        this.f443658r = new ArrayList();
        this.f443660s = "";
        this.f443662t = new LiveMutableData();
        this.f443666v = kotlinx.coroutines.flow.h3.a(0L);
        this.f443673y = new ArrayList();
        this.A = "";
        this.G = new LiveMutableData();
        this.M = "";
        this.P = true;
        this.Q = new HashMap();
        this.R = new HashMap();
        this.S = new HashMap();
        this.V = "";
        this.f443649l1 = new LiveMutableData();
        this.f443663t1 = new LiveMutableData();
        this.f443665u1 = "";
        this.f443667v1 = new LinkedHashMap();
        this.f443669w1 = new LinkedHashMap();
    }

    public final boolean A3() {
        return ((x0) business(x0.class)).M3() ? ((g2) business(g2.class)).f443792n : this.f443645f;
    }

    public final List B3() {
        List listA = this.f443652o.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (obj instanceof qd2.k0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean C3() {
        boolean z16;
        bh0.a aVar = this.f443652o;
        t5 t5Var = t5.f444103d;
        aVar.getClass();
        List list = aVar.f15864a;
        kotlin.jvm.internal.o.f(list, "list");
        synchronized (list) {
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Boolean) t5Var.invoke(it.next())).booleanValue()) {
                        z16 = true;
                        break;
                    }
                }
            }
            z16 = false;
        }
        return z16;
    }

    public final zk2 D3() {
        return this.D;
    }

    public final void E3(Context context, o60.v scene) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(scene, "scene");
        ok5 ok5Var = ((ox0.e0) scene).f322862g;
        if (ok5Var != null) {
            String str = ok5Var.f406625d;
            boolean z16 = x8.f182599a;
            if (!((str == null ? "" : str).length() > 0)) {
                co.a.makeText(context, R.string.e_7, 0).show();
                return;
            }
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().m(str);
            Intent intent = new Intent();
            vj.p.b(intent, ok5Var, 161);
            oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        }
    }

    public final void F3(bh0.a aVar) {
        oh5.f0 f0Var;
        sf2.j5 j5Var;
        tb2.e eVar = this.f443727d;
        if (aVar == null || (j5Var = (sf2.j5) aVar.c(x5.f444331d)) == null) {
            f0Var = null;
        } else {
            if (j5Var instanceof qd2.m0) {
                qd2.m0 m0Var = (qd2.m0) j5Var;
                ((d5) eVar.a(d5.class)).A3(new y6(m0Var.f335606v, null, 2, null));
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "save recording product, id:" + m0Var.f335607w, null);
            } else if (j5Var instanceof qd2.i0) {
                d5 d5Var = (d5) eVar.a(d5.class);
                pr0 pr0Var = ((qd2.i0) j5Var).f335592v;
                d5Var.A3(new y6(null, pr0Var, 1, null));
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "save recording product, id:" + pr0Var.getLong(0), null);
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            ((d5) eVar.a(d5.class)).A3(null);
        }
    }

    public final void G3(boolean z16) {
        this.f443655p1 = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "autoOpenShoppingList set to " + z16, null);
    }

    public final void I3(boolean z16) {
        if (z16 != this.f443645f) {
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "bindShop:from " + this.f443645f + " to " + z16 + '!', null);
            if (z16) {
                S3(((v0) business(v0.class)).j4(), null);
            }
        }
        if (((x0) business(x0.class)).M3()) {
            ((g2) business(g2.class)).B3(z16);
        } else {
            this.f443645f = z16;
        }
    }

    public final void J3(ri1 ri1Var) {
        if (!kotlin.jvm.internal.o.b(ri1Var, this.T)) {
            StringBuilder sb6 = new StringBuilder("ecReponse ");
            sb6.append(ah0.b0.g(ri1Var == null ? "" : ri1Var));
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb6.toString(), null);
        }
        this.T = ri1Var;
    }

    public final void K3(kp0 kp0Var) {
        this.W = kp0Var;
        StringBuilder sb6 = new StringBuilder("get flash sale config: entrance = ");
        kp0 kp0Var2 = this.W;
        sb6.append(kp0Var2 != null ? Integer.valueOf(kp0Var2.getInteger(2)) : null);
        sb6.append(", appId = ");
        kp0 kp0Var3 = this.W;
        sb6.append(kp0Var3 != null ? kp0Var3.getString(0) : null);
        sb6.append(", path = ");
        kp0 kp0Var4 = this.W;
        sb6.append(kp0Var4 != null ? kp0Var4.getString(1) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb6.toString(), null);
    }

    public final void L3(cd cdVar) {
        this.Y = cdVar;
        StringBuilder sb6 = new StringBuilder("get flash sale info: expireTime = ");
        cd cdVar2 = this.Y;
        sb6.append(cdVar2 != null ? Integer.valueOf(cdVar2.f334244b) : null);
        sb6.append(", cancle = ");
        cd cdVar3 = this.Y;
        sb6.append(cdVar3 != null ? Integer.valueOf(cdVar3.f334245c) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb6.toString(), null);
    }

    public final void M3(boolean z16) {
        this.f443657q1 = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "ignoreNextUnpaidOrderHint set to " + z16, null);
    }

    public final void N3(boolean z16) {
        this.f443653p = z16;
    }

    public final void O3(ao1 ao1Var) {
        StringBuilder sb6 = new StringBuilder("FinderLiveGetShopShelfResponse:");
        sb6.append(ah0.b0.g(ao1Var == null ? "" : ao1Var));
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb6.toString(), null);
        this.f443651n = ao1Var;
    }

    public final void P3(ix1 ix1Var) {
        this.f443672x1 = ix1Var;
    }

    public final void Q3(sf2.j5 j5Var) {
        cu2 cu2Var;
        boolean z16 = this.f443650m;
        kotlinx.coroutines.flow.i2 i2Var = this.f443666v;
        if (!z16 && !this.f443648i && ((j5Var instanceof qd2.m0) || (j5Var instanceof qd2.k0))) {
            this.f443670x = 0L;
            this.f443668w = null;
            ((kotlinx.coroutines.flow.g3) i2Var).i(Long.valueOf(System.currentTimeMillis()));
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "shoppingAvailable false, reset promotingProduct", null);
            return;
        }
        if (j5Var instanceof qd2.m0) {
            if (md2.j4.f304079a.E()) {
                StringBuilder sb6 = new StringBuilder("promotingProduct ShelfProductInfo");
                qd2.m0 m0Var = (qd2.m0) j5Var;
                sb6.append(m0Var.f335608x);
                sb6.append('-');
                sb6.append(m0Var.f335607w);
                sb6.append(",showBox:");
                s5 s5Var = f443643y1;
                LinkedList list = m0Var.f335606v.getList(29);
                kotlin.jvm.internal.o.f(list, "getShow_box_items(...)");
                sb6.append(s5Var.a(list));
                com.tencent.mm.sdk.platformtools.m2.o("MMFinder.LiveShopSlice", sb6.toString(), new Object[0]);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "promotingProduct ShelfProductInfo:" + ((qd2.m0) j5Var).f335607w, null);
            }
            qd2.m0 m0Var2 = (qd2.m0) j5Var;
            this.f443670x = m0Var2.f335623d;
            v0 v0Var = (v0) business(v0.class);
            String string = (m0Var2 == null || (cu2Var = m0Var2.f335606v) == null) ? null : cu2Var.getString(17);
            if (string == null) {
                string = "";
            }
            v0Var.z6(string);
            this.f443668w = j5Var;
        } else if (j5Var instanceof qd2.h0) {
            StringBuilder sb7 = new StringBuilder("promotingProduct ShopWindowAdItem:");
            qd2.h0 h0Var = (qd2.h0) j5Var;
            sb7.append(h0Var.getItemId());
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb7.toString(), null);
            this.f443670x = h0Var.f335623d;
            this.f443668w = j5Var;
        } else if (j5Var instanceof qd2.k0) {
            StringBuilder sb8 = new StringBuilder("promotingProduct ShopCouponItem:");
            qd2.k0 k0Var = (qd2.k0) j5Var;
            sb8.append(k0Var.getItemId());
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb8.toString(), null);
            this.f443670x = k0Var.f335623d;
            this.f443668w = j5Var;
        } else if (j5Var instanceof qd2.z) {
            StringBuilder sb9 = new StringBuilder("promotingProduct PromoteLiveWeComItem:");
            qd2.z zVar = (qd2.z) j5Var;
            sb9.append(zVar.getItemId());
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb9.toString(), null);
            this.f443670x = zVar.f335623d;
            this.f443668w = j5Var;
        } else if (j5Var instanceof qd2.x) {
            StringBuilder sb10 = new StringBuilder("promotingProduct PromoteLiveMpArticleItem:");
            qd2.x xVar = (qd2.x) j5Var;
            sb10.append(xVar.getItemId());
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb10.toString(), null);
            this.f443670x = xVar.f335623d;
            this.f443668w = j5Var;
        } else if (j5Var instanceof qd2.y) {
            StringBuilder sb11 = new StringBuilder("promotingProduct PromoteLiveNoticeItem:");
            qd2.y yVar = (qd2.y) j5Var;
            sb11.append(yVar.getItemId());
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb11.toString(), null);
            this.f443670x = yVar.f335623d;
            this.f443668w = j5Var;
        } else if (j5Var instanceof qd2.f0) {
            StringBuilder sb12 = new StringBuilder("promotingProduct PromoteRedPacketItem:");
            qd2.f0 f0Var = (qd2.f0) j5Var;
            sb12.append(f0Var.getItemId());
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb12.toString(), null);
            this.f443670x = f0Var.f335623d;
            this.f443668w = j5Var;
        } else if (j5Var instanceof qd2.v) {
            StringBuilder sb13 = new StringBuilder("promotingProduct PromoteH5HalfItem:");
            qd2.v vVar = (qd2.v) j5Var;
            sb13.append(vVar.getItemId());
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb13.toString(), null);
            this.f443670x = vVar.f335623d;
            this.f443668w = j5Var;
        } else if (j5Var instanceof qd2.u) {
            StringBuilder sb14 = new StringBuilder("promotingProduct PromoteGameItem:");
            qd2.u uVar = (qd2.u) j5Var;
            sb14.append(uVar.getItemId());
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb14.toString(), null);
            this.f443670x = uVar.f335623d;
            this.f443668w = j5Var;
        } else {
            StringBuilder sb15 = new StringBuilder("promotingProduct: invalid or null: ");
            sb15.append(j5Var == null);
            sb15.append(", type: ");
            boolean z17 = j5Var instanceof qd2.t;
            qd2.t tVar = z17 ? (qd2.t) j5Var : null;
            sb15.append(tVar != null ? Integer.valueOf(tVar.f335630n) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", sb15.toString(), null);
            qd2.t tVar2 = z17 ? (qd2.t) j5Var : null;
            this.f443670x = tVar2 != null ? tVar2.f335623d : 0L;
            this.f443668w = j5Var;
        }
        ((kotlinx.coroutines.flow.g3) i2Var).i(Long.valueOf(System.currentTimeMillis()));
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "promotingInfoId has update to:" + this.f443670x, null);
    }

    public final void R3(boolean z16) {
        if (z16 != this.f443648i) {
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "shoppingAvailable:from " + this.f443648i + " to " + z16 + '!', null);
            if (z16) {
                S3(((v0) business(v0.class)).j4(), null);
            }
        }
        ((kotlinx.coroutines.flow.g3) this.f443647h).i(Boolean.valueOf(z16));
        this.f443648i = z16;
    }

    public final void S3(int i16, di5.l lVar) {
        if (this.T == null && !this.U) {
            this.U = true;
            kotlinx.coroutines.l.d(this.f443727d.f363005i, null, null, new b6(this, lVar, i16, null), 3, null);
        } else if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.f443664u = 0;
        this.f443652o.f15864a.clear();
        I3(false);
        this.f443646g = false;
        O3(null);
        Q3(null);
        this.f443673y.clear();
        this.f443675z = false;
        this.A = "";
        this.F = 0L;
        this.f443644J = 0L;
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "shouldPlayBagAnim:" + this.P, null);
        this.P = false;
        this.Q.clear();
        J3(null);
        this.I = null;
        this.M = "";
        this.V = "";
        this.f443650m = false;
        this.K = null;
        this.L = null;
        this.f443672x1 = null;
        this.f443653p = true;
        L3(null);
        this.f443649l1.postValue(null);
        G3(false);
        this.f443663t1.postValue(null);
        this.f443665u1 = "";
        ((LinkedHashMap) this.f443667v1).clear();
        ((LinkedHashMap) this.f443669w1).clear();
        this.N = null;
    }
}
