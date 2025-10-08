package z74;

import b94.e2;
import b94.i2;
import b94.k2;
import b94.l1;
import b94.l3;
import b94.m1;
import b94.n1;
import b94.n3;
import b94.p1;
import b94.q2;
import b94.u1;
import b94.w1;
import b94.x2;
import com.tencent.mm.plugin.ting.media.TingMediaBrowserService;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import f74.d3;
import f74.v4;
import gf5.bc0;
import gf5.ec0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import urgen.ur_0025.UR_5769;
import urgen.ur_0025.UR_882D;
import urgen.ur_0025.UR_C8FE;
import vj.ja;
import vj.ka;

/* loaded from: classes9.dex */
public final class s {

    /* renamed from: a */
    public int f442537a;

    /* renamed from: b */
    public int f442538b;

    /* renamed from: c */
    public b0 f442539c;

    /* renamed from: d */
    public final CopyOnWriteArraySet f442540d;

    /* renamed from: e */
    public final CopyOnWriteArraySet f442541e;

    /* renamed from: f */
    public final CopyOnWriteArraySet f442542f;

    /* renamed from: g */
    public final CopyOnWriteArraySet f442543g;

    /* renamed from: h */
    public final x2 f442544h;

    /* renamed from: i */
    public final b94.z0 f442545i;

    /* renamed from: j */
    public final q2 f442546j;

    public s() {
        ja jaVar = ka.f383150e;
        this.f442537a = 0;
        this.f442538b = -1;
        this.f442540d = new CopyOnWriteArraySet();
        this.f442541e = new CopyOnWriteArraySet();
        this.f442542f = new CopyOnWriteArraySet();
        this.f442543g = new CopyOnWriteArraySet();
        this.f442544h = new r(this);
        this.f442545i = new m(this);
        this.f442546j = new q(this);
    }

    public final void a() {
        boolean zI;
        e2 e2VarJ0;
        b0 b0Var = this.f442539c;
        boolean z16 = false;
        if (b0Var != null) {
            ja jaVar = ka.f383150e;
            b0Var.c();
            zI = jaVar.a(0).i();
        } else {
            zI = true;
        }
        if (zI) {
            if (((b0Var == null || (e2VarJ0 = b0Var.j0()) == null) ? null : v4.c(e2VarJ0)) == null) {
                z16 = true;
            }
        }
        if (z16) {
            l3 l3VarA = n3.f13480d.a();
            if (l3VarA != null) {
                UR_5769.UR_F655(((n3) l3VarA).getCppPointer());
                return;
            }
            return;
        }
        l3 l3VarA2 = n3.f13480d.a();
        if (l3VarA2 != null) {
            UR_5769.UR_2C1C(((n3) l3VarA2).getCppPointer());
        }
    }

    public final e2 b(String id6) {
        e2 e2VarJ0;
        m1 m1VarJ0;
        kotlin.jvm.internal.o.g(id6, "id");
        synchronized (this) {
            e2VarJ0 = null;
            m2.j("MicroMsg.TingMusicPlayerManager", "Ting-Trace createTask:".concat(id6), null);
            b0 b0Var = this.f442539c;
            if (b0Var == null) {
                u1 u1VarA = w1.f13530d.a();
                if (u1VarA != null) {
                    n1 n1VarG0 = ((w1) u1VarA).g0(bc0.TingMusic);
                    if (n1VarG0 != null && (m1VarJ0 = ((p1) n1VarG0).j0()) != null) {
                        e2VarJ0 = m1VarJ0.F();
                    }
                }
            } else {
                e2VarJ0 = b0Var.j0();
            }
            kotlin.jvm.internal.o.d(e2VarJ0);
        }
        return e2VarJ0;
    }

    public final void c() {
        e2 e2VarJ0;
        e2 e2VarJ02;
        b0 b0Var = this.f442539c;
        if (b0Var == null || (e2VarJ0 = b0Var.j0()) == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("onPlayerChanged:");
        b0 b0Var2 = this.f442539c;
        sb6.append(b0Var2 != null ? b0Var2.r0() : null);
        m2.j("MicroMsg.TingMusicPlayerManager", sb6.toString(), null);
        Iterator it = this.f442540d.iterator();
        while (it.hasNext()) {
            ((i2) it.next()).I(e2VarJ0);
        }
        u1 u1VarA = w1.f13530d.a();
        if (u1VarA != null) {
            n1 n1VarJ0 = ((w1) u1VarA).j0(bc0.TingMusic);
            if (n1VarJ0 != null) {
                UR_882D.UR_605F(((p1) n1VarJ0).getCppPointer(), e2VarJ0);
            }
        }
        b0 b0Var3 = this.f442539c;
        a84.c cVarO0 = b0Var3 != null ? b0Var3.o0() : null;
        b0 b0Var4 = this.f442539c;
        Integer numValueOf = (b0Var4 == null || (e2VarJ02 = b0Var4.j0()) == null) ? null : Integer.valueOf(((k2) e2VarJ02).c());
        if (cVarO0 == null || numValueOf == null) {
            return;
        }
        Iterator it5 = this.f442541e.iterator();
        while (it5.hasNext()) {
            ((t) it5.next()).A(cVarO0, ka.f383150e.a(numValueOf.intValue()), ka.f383151f);
        }
        Iterator it6 = this.f442543g.iterator();
        while (it6.hasNext()) {
            ((TingMediaBrowserService) ((b1) it6.next())).o0(null, null, ka.f383150e.a(numValueOf.intValue()), null);
        }
    }

    public final void d(d3 player) {
        BaseObjectDef baseObjectDefJ0;
        b94.x0 x0VarU1;
        b94.x0 x0VarU12;
        b94.x0 x0VarU13;
        kotlin.jvm.internal.o.g(player, "player");
        if (!kotlin.jvm.internal.o.b(player, this.f442539c) && (player instanceof b0)) {
            a();
            u1 u1VarA = w1.f13530d.a();
            n1 n1VarG0 = u1VarA != null ? ((w1) u1VarA).g0(bc0.TingMusic) : null;
            l1 l1Var = n1VarG0 != null ? (l1) UR_882D.UR_ACB1(((p1) n1VarG0).getCppPointer()) : null;
            u84.c cVar = new u84.c(n84.t.f309424a);
            b0 b0Var = (b0) player;
            cVar.f371546e = b0Var;
            if (n1VarG0 != null) {
                UR_882D.UR_77DB(((p1) n1VarG0).getCppPointer(), cVar);
            }
            b0 b0Var2 = this.f442539c;
            q2 q2Var = this.f442546j;
            x2 x2Var = this.f442544h;
            if (b0Var2 != null) {
                b0Var2.m1(x2Var);
                e2 e2VarJ0 = b0Var2.j0();
                if (e2VarJ0 != null) {
                    UR_C8FE.UR_A25F(((k2) e2VarJ0).getCppPointer(), q2Var);
                }
                e2 e2VarJ02 = b0Var2.j0();
                if (e2VarJ02 != null && (x0VarU13 = ((k2) e2VarJ02).u1()) != null) {
                    ((b94.y0) x0VarU13).g0(null);
                }
            }
            ((b0) player).w0(x2Var);
            e2 e2VarJ03 = b0Var.j0();
            if (e2VarJ03 != null) {
                ((k2) e2VarJ03).s1(q2Var);
            }
            e2 e2VarJ04 = b0Var.j0();
            if (e2VarJ04 != null && (x0VarU12 = ((k2) e2VarJ04).u1()) != null) {
                ((b94.y0) x0VarU12).g0(this.f442545i);
            }
            BaseObjectDef baseObjectDefJ02 = b0Var.j0();
            if (baseObjectDefJ02 != null) {
                ec0 ec0Var = new ec0();
                ec0Var.f239631d = false;
                ec0Var.f239635h[1] = true;
                ((do5.n) baseObjectDefJ02).r1(ec0Var);
            }
            this.f442539c = b0Var;
            if (l1Var instanceof i84.m) {
                e2 e2VarJ05 = b0Var.j0();
                if (e2VarJ05 != null && (x0VarU1 = ((k2) e2VarJ05).u1()) != null) {
                    ((b94.y0) x0VarU1).g0((i84.m) l1Var);
                }
                i84.m mVar = (i84.m) l1Var;
                mVar.getClass();
                ((rd5.t0) rd5.t0.f344539d).h(new i84.l(mVar), "MicroMsg.TingPlayAppNotificationModule");
                mVar.H0("", null);
            }
            zs4.b.g(i84.o.f268357d);
            if (b0Var2 != null && (baseObjectDefJ0 = b0Var2.j0()) != null) {
                ((do5.n) baseObjectDefJ0).stop();
            }
            c();
        }
    }
}
