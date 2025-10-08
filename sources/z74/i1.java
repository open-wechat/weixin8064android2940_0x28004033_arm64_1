package z74;

import b94.e2;
import b94.h2;
import b94.i2;
import b94.k2;
import b94.l1;
import b94.l3;
import b94.m1;
import b94.n1;
import b94.n3;
import b94.p1;
import b94.q2;
import b94.t2;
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
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import pa0.z2;
import urgen.ur_0025.UR_5769;
import urgen.ur_0025.UR_882D;
import urgen.ur_0025.UR_C8FE;
import vj.e9;
import vj.ja;
import vj.ka;
import vj.q8;

/* loaded from: classes9.dex */
public final class i1 extends h2 implements e9 {

    /* renamed from: r */
    public static boolean f442470r;

    /* renamed from: d */
    public b0 f442471d;

    /* renamed from: e */
    public final CopyOnWriteArraySet f442472e = new CopyOnWriteArraySet();

    /* renamed from: f */
    public final CopyOnWriteArraySet f442473f = new CopyOnWriteArraySet();

    /* renamed from: g */
    public final CopyOnWriteArraySet f442474g = new CopyOnWriteArraySet();

    /* renamed from: h */
    public final CopyOnWriteArraySet f442475h = new CopyOnWriteArraySet();

    /* renamed from: i */
    public int f442476i;

    /* renamed from: m */
    public int f442477m;

    /* renamed from: n */
    public final ConcurrentHashMap f442478n;

    /* renamed from: o */
    public final x2 f442479o;

    /* renamed from: p */
    public final b94.z0 f442480p;

    /* renamed from: q */
    public final q2 f442481q;

    public i1() {
        ja jaVar = ka.f383150e;
        this.f442476i = 0;
        this.f442477m = -1;
        this.f442478n = new ConcurrentHashMap();
        this.f442479o = new h1(this);
        this.f442480p = new c1(this);
        this.f442481q = new g1(this);
    }

    @Override // vj.e9
    public d3 T(boolean z16, g74.a tingBizType) {
        b0 b0VarJ0;
        synchronized (this) {
            kotlin.jvm.internal.o.g(tingBizType, "tingBizType");
            b0VarJ0 = j0(z16, tingBizType, null);
        }
        return b0VarJ0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b94.f2
    public boolean V0(e2 e2Var) {
        if (e2Var == 0) {
            return false;
        }
        String strG0 = ((do5.n) e2Var).g0();
        if (strG0.length() == 0) {
            return false;
        }
        ConcurrentHashMap concurrentHashMap = this.f442478n;
        b0 b0Var = (b0) concurrentHashMap.get(strG0);
        if (b0Var == null) {
            return false;
        }
        a0(b0Var);
        concurrentHashMap.remove(strG0);
        return true;
    }

    @Override // b94.f2
    public void W(i2 i2Var) {
        m2.j("MicroMsg.TingPlayerManager", "addPlayTaskControllerListener:" + i2Var, null);
        if (i2Var == null) {
            v4.f("addPlayTaskControllerListener listener is null", null);
        } else {
            this.f442472e.add(i2Var);
        }
    }

    @Override // vj.e9
    public void a0(d3 player) {
        b94.x0 x0VarU1;
        b94.x0 x0VarU12;
        BaseObjectDef baseObjectDefJ0;
        b94.x0 x0VarU13;
        b94.x0 x0VarU14;
        b94.x0 x0VarU15;
        kotlin.jvm.internal.o.g(player, "player");
        if (!kotlin.jvm.internal.o.b(player, this.f442471d) && (player instanceof b0)) {
            g0();
            boolean zFa = ((z2) ((q8) bv4.n0.c(q8.class))).Fa();
            b94.z0 z0Var = this.f442480p;
            q2 q2Var = this.f442481q;
            x2 x2Var = this.f442479o;
            if (zFa) {
                u1 u1VarA = w1.f13530d.a();
                n1 n1VarG0 = u1VarA != null ? ((w1) u1VarA).g0(bc0.TingMusic) : null;
                l1 l1Var = n1VarG0 != null ? (l1) UR_882D.UR_ACB1(((p1) n1VarG0).getCppPointer()) : null;
                u84.c cVar = new u84.c(n84.t.f309424a);
                b0 b0Var = (b0) player;
                cVar.f371546e = b0Var;
                if (n1VarG0 != null) {
                    UR_882D.UR_77DB(((p1) n1VarG0).getCppPointer(), cVar);
                }
                b0 b0Var2 = this.f442471d;
                if (b0Var2 != null) {
                    b0Var2.m1(x2Var);
                    e2 e2VarJ0 = b0Var2.j0();
                    if (e2VarJ0 != null) {
                        UR_C8FE.UR_A25F(((k2) e2VarJ0).getCppPointer(), q2Var);
                    }
                    e2 e2VarJ02 = b0Var2.j0();
                    if (e2VarJ02 != null && (x0VarU15 = ((k2) e2VarJ02).u1()) != null) {
                        ((b94.y0) x0VarU15).g0(null);
                    }
                }
                ((b0) player).w0(x2Var);
                e2 e2VarJ03 = b0Var.j0();
                if (e2VarJ03 != null) {
                    ((k2) e2VarJ03).s1(q2Var);
                }
                e2 e2VarJ04 = b0Var.j0();
                if (e2VarJ04 != null && (x0VarU14 = ((k2) e2VarJ04).u1()) != null) {
                    ((b94.y0) x0VarU14).g0(z0Var);
                }
                BaseObjectDef baseObjectDefJ02 = b0Var.j0();
                if (baseObjectDefJ02 != null) {
                    ec0 ec0Var = new ec0();
                    ec0Var.f239631d = false;
                    ec0Var.f239635h[1] = true;
                    ((do5.n) baseObjectDefJ02).r1(ec0Var);
                }
                this.f442471d = b0Var;
                if (l1Var instanceof i84.m) {
                    e2 e2VarJ05 = b0Var.j0();
                    if (e2VarJ05 != null && (x0VarU13 = ((k2) e2VarJ05).u1()) != null) {
                        ((b94.y0) x0VarU13).g0((i84.m) l1Var);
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
            } else {
                b0 b0Var3 = this.f442471d;
                if (b0Var3 != null) {
                    b0Var3.m1(x2Var);
                    e2 e2VarJ06 = b0Var3.j0();
                    if (e2VarJ06 != null) {
                        UR_C8FE.UR_A25F(((k2) e2VarJ06).getCppPointer(), q2Var);
                    }
                    e2 e2VarJ07 = b0Var3.j0();
                    if (e2VarJ07 != null && (x0VarU12 = ((k2) e2VarJ07).u1()) != null) {
                        ((b94.y0) x0VarU12).g0(null);
                    }
                    BaseObjectDef baseObjectDefJ03 = b0Var3.j0();
                    if (baseObjectDefJ03 != null) {
                        ((do5.n) baseObjectDefJ03).stop();
                    }
                }
                ((b0) player).w0(x2Var);
                b0 b0Var4 = (b0) player;
                e2 e2VarJ08 = b0Var4.j0();
                if (e2VarJ08 != null) {
                    ((k2) e2VarJ08).s1(q2Var);
                }
                e2 e2VarJ09 = b0Var4.j0();
                if (e2VarJ09 != null && (x0VarU1 = ((k2) e2VarJ09).u1()) != null) {
                    ((b94.y0) x0VarU1).g0(z0Var);
                }
                BaseObjectDef baseObjectDefJ04 = b0Var4.j0();
                if (baseObjectDefJ04 != null) {
                    ec0 ec0Var2 = new ec0();
                    ec0Var2.f239631d = false;
                    ec0Var2.f239635h[1] = true;
                    ((do5.n) baseObjectDefJ04).r1(ec0Var2);
                }
                this.f442471d = b0Var4;
                e2 e2VarH0 = o74.r.f317237d.h0();
                if ((e2VarH0 != null ? v4.b(e2VarH0) : null) == ka.f383151f) {
                    m2.j("MicroMsg.TingMediaController", "dot not do tryConnect for idle now", null);
                } else {
                    zs4.b.g(o74.k.f317228d);
                }
            }
            r0();
        }
    }

    @Override // b94.f2
    public void f1(i2 i2Var) {
        m2.j("MicroMsg.TingPlayerManager", "removePlayTaskControllerListener:" + i2Var, null);
        this.f442472e.remove(i2Var);
    }

    public final void g0() {
        boolean zI;
        e2 e2VarJ0;
        b0 b0Var = this.f442471d;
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

    @Override // b94.f2
    public synchronized e2 h0() {
        b0 b0Var;
        b0Var = this.f442471d;
        return b0Var != null ? b0Var.j0() : null;
    }

    public final synchronized b0 j0(boolean z16, g74.a tingBizType, t2 t2Var) {
        b0 b0Var;
        BaseObjectDef baseObjectDefJ0;
        b94.x0 x0VarU1;
        kotlin.jvm.internal.o.g(tingBizType, "tingBizType");
        g0();
        b0Var = new b0(tingBizType, t2Var);
        m2.j("MicroMsg.TingPlayerManager", "Ting-Trace createPlayer makeActive:" + z16 + ", tingBizType: " + tingBizType + ", id:" + b0Var.r0(), null);
        if (z16) {
            b0Var.w0(this.f442479o);
            e2 e2VarJ0 = b0Var.j0();
            if (e2VarJ0 != null) {
                ((k2) e2VarJ0).s1(this.f442481q);
            }
            e2 e2VarJ02 = b0Var.j0();
            if (e2VarJ02 != null && (x0VarU1 = ((k2) e2VarJ02).u1()) != null) {
                ((b94.y0) x0VarU1).g0(this.f442480p);
            }
            this.f442471d = b0Var;
            r0();
        } else if (tingBizType == g74.a.f236588e && (baseObjectDefJ0 = b0Var.j0()) != null) {
            ec0 ec0Var = new ec0();
            ec0Var.f239631d = true;
            ec0Var.f239635h[1] = true;
            ((do5.n) baseObjectDefJ0).r1(ec0Var);
        }
        return b0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b94.f2
    public boolean m0(e2 e2Var) {
        String strG0 = e2Var != 0 ? ((do5.n) e2Var).g0() : null;
        if (strG0 != null) {
            if (!(strG0.length() == 0)) {
                this.f442478n.remove(strG0);
                return true;
            }
        }
        return false;
    }

    @Override // vj.e9
    public d3 o() {
        return this.f442471d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e2 o0(String taskId, g74.a tingBizType, boolean z16) {
        b0 b0VarJ0;
        kotlin.jvm.internal.o.g(taskId, "taskId");
        kotlin.jvm.internal.o.g(tingBizType, "tingBizType");
        synchronized (this) {
            b0VarJ0 = j0(false, tingBizType, null);
        }
        e2 e2VarJ0 = b0VarJ0.j0();
        if (e2VarJ0 == 0) {
            return null;
        }
        if (z16) {
            this.f442478n.put(((do5.n) e2VarJ0).g0(), b0VarJ0);
        }
        return e2VarJ0;
    }

    public final void r0() {
        e2 e2VarJ0;
        e2 e2VarJ02;
        u1 u1VarA;
        b0 b0Var = this.f442471d;
        if (b0Var == null || (e2VarJ0 = b0Var.j0()) == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("onPlayerChanged:");
        b0 b0Var2 = this.f442471d;
        sb6.append(b0Var2 != null ? b0Var2.r0() : null);
        m2.j("MicroMsg.TingPlayerManager", sb6.toString(), null);
        Iterator it = this.f442472e.iterator();
        while (it.hasNext()) {
            ((i2) it.next()).I(e2VarJ0);
        }
        if (((z2) ((q8) bv4.n0.c(q8.class))).Fa() && (u1VarA = w1.f13530d.a()) != null) {
            n1 n1VarJ0 = ((w1) u1VarA).j0(bc0.TingMusic);
            if (n1VarJ0 != null) {
                UR_882D.UR_605F(((p1) n1VarJ0).getCppPointer(), e2VarJ0);
            }
        }
        b0 b0Var3 = this.f442471d;
        a84.c cVarO0 = b0Var3 != null ? b0Var3.o0() : null;
        b0 b0Var4 = this.f442471d;
        Integer numValueOf = (b0Var4 == null || (e2VarJ02 = b0Var4.j0()) == null) ? null : Integer.valueOf(((k2) e2VarJ02).c());
        if (cVarO0 == null || numValueOf == null) {
            return;
        }
        Iterator it5 = this.f442473f.iterator();
        while (it5.hasNext()) {
            ((t) it5.next()).A(cVarO0, ka.f383150e.a(numValueOf.intValue()), ka.f383151f);
        }
        Iterator it6 = this.f442475h.iterator();
        while (it6.hasNext()) {
            ((TingMediaBrowserService) ((b1) it6.next())).o0(null, null, ka.f383150e.a(numValueOf.intValue()), null);
        }
    }

    @Override // b94.f2
    public e2 u(String id6) {
        e2 e2VarJ0;
        m1 m1VarJ0;
        kotlin.jvm.internal.o.g(id6, "id");
        synchronized (this) {
            e2VarJ0 = null;
            m2.j("MicroMsg.TingPlayerManager", "Ting-Trace createTask:".concat(id6), null);
            b0 b0Var = this.f442471d;
            if (b0Var != null) {
                e2VarJ0 = b0Var.j0();
            } else if (((z2) ((q8) bv4.n0.c(q8.class))).Fa()) {
                u1 u1VarA = w1.f13530d.a();
                if (u1VarA != null) {
                    n1 n1VarG0 = ((w1) u1VarA).g0(bc0.TingMusic);
                    if (n1VarG0 != null && (m1VarJ0 = ((p1) n1VarG0).j0()) != null) {
                        e2VarJ0 = m1VarJ0.F();
                    }
                }
            } else {
                b0 b0Var2 = (b0) T(true, g74.a.f236588e);
                this.f442471d = b0Var2;
                e2VarJ0 = b0Var2.j0();
            }
            kotlin.jvm.internal.o.d(e2VarJ0);
        }
        return e2VarJ0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b94.f2
    public e2 z0(String taskId) {
        b0 b0VarJ0;
        kotlin.jvm.internal.o.g(taskId, "taskId");
        g74.a aVar = ((z2) ((q8) bv4.n0.c(q8.class))).Fa() ? g74.a.f236594n : g74.a.f236588e;
        synchronized (this) {
            b0VarJ0 = j0(false, aVar, null);
        }
        e2 e2VarJ0 = b0VarJ0.j0();
        if (e2VarJ0 == 0) {
            return null;
        }
        this.f442478n.put(((do5.n) e2VarJ0).g0(), b0VarJ0);
        return e2VarJ0;
    }
}
