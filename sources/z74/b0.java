package z74;

import b94.e2;
import b94.k2;
import b94.l3;
import b94.n3;
import b94.t2;
import b94.u2;
import b94.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObject;
import com.tencent.unit_rc.BaseObjectDef;
import f74.d3;
import f74.k8;
import f74.v4;
import urgen.ur_0025.UR_5769;
import urgen.ur_0025.UR_C8FE;
import vj.i9;

/* loaded from: classes9.dex */
public final class b0 extends BaseObject implements d3, ho4.f {

    /* renamed from: d */
    public final g74.a f442417d;

    /* renamed from: e */
    public final t2 f442418e;

    /* renamed from: f */
    public final q0 f442419f;

    /* renamed from: g */
    public final q0 f442420g;

    /* renamed from: h */
    public final oh5.g f442421h;

    /* renamed from: i */
    public final oh5.g f442422i;

    /* renamed from: m */
    public final oh5.g f442423m;

    /* renamed from: n */
    public boolean f442424n;

    public b0(g74.a tingBizType, t2 t2Var) {
        kotlin.jvm.internal.o.g(tingBizType, "tingBizType");
        this.f442417d = tingBizType;
        this.f442418e = t2Var;
        this.f442419f = new q0(tingBizType);
        this.f442420g = new q0(tingBizType);
        this.f442421h = oh5.h.a(a0.f442393d);
        this.f442422i = oh5.h.a(new u(this));
        this.f442423m = oh5.h.a(new z(this));
    }

    public e2 F() {
        e2 e2VarJ0 = j0();
        kotlin.jvm.internal.o.d(e2VarJ0);
        return e2VarJ0;
    }

    @Override // b94.z2
    public long T0() {
        return h();
    }

    @Override // b94.z2
    public float b() {
        return g0().b();
    }

    @Override // b94.z2
    public int c() {
        g0().getClass();
        return 0;
    }

    @Override // b94.z2
    public long g() {
        return g0().g();
    }

    public final q0 g0() {
        e2 e2VarJ0 = j0();
        u2 u2Var = e2VarJ0 != null ? (u2) UR_C8FE.UR_3679(((k2) e2VarJ0).getCppPointer()) : null;
        return u2Var instanceof q0 ? (q0) u2Var : this.f442419f;
    }

    @Override // b94.z2
    public long h() {
        return g0().h();
    }

    @Override // b94.z2
    public long j() {
        return g0().j();
    }

    public final e2 j0() {
        return (e2) ((oh5.n) this.f442423m).getValue();
    }

    @Override // ho4.f
    public void k(boolean z16) {
        m2.j("MicroMsg.TingPlatformPlayer", "TingAudioFocusController " + r0() + '-' + this.f442417d + " onPause, canDuck:" + z16, null);
        l3 l3VarIa = ((k8) ((i9) bv4.n0.c(i9.class))).Ia();
        if (l3VarIa != null) {
            UR_5769.UR_2A78(((n3) l3VarIa).getCppPointer());
        }
        ah0.v.V(new w(this));
    }

    @Override // b94.z2
    public void m1(x2 x2Var) {
        g0().m1(x2Var);
    }

    public final a84.c o0() {
        return g0().f442518f;
    }

    @Override // ho4.f
    public void onResume() {
        l3 l3VarIa = ((k8) ((i9) bv4.n0.c(i9.class))).Ia();
        if (l3VarIa != null) {
            UR_5769.UR_AB95(((n3) l3VarIa).getCppPointer());
        }
        m2.j("MicroMsg.TingPlatformPlayer", "TingAudioFocusController " + r0() + '-' + this.f442417d + " onResume", null);
        ah0.v.V(new y(this));
    }

    @Override // ho4.f
    public void onStop() {
        m2.j("MicroMsg.TingPlatformPlayer", "TingAudioFocusController " + r0() + '-' + this.f442417d + " onStop", null);
        l3 l3VarIa = ((k8) ((i9) bv4.n0.c(i9.class))).Ia();
        if (l3VarIa != null) {
            UR_5769.UR_2595(((n3) l3VarIa).getCppPointer());
        }
        BaseObjectDef baseObjectDefJ0 = j0();
        if (baseObjectDefJ0 != null) {
            ((do5.n) baseObjectDefJ0).o0();
        }
        if (l.f442493b) {
            m2.j("MicroMsg.TingAudioFocusLossToastLogic", "mark lost audio focus in background", null);
            l.f442492a = true;
        }
    }

    public final String r0() {
        return (String) ((oh5.n) this.f442421h).getValue();
    }

    @Override // b94.z2
    public void w0(x2 x2Var) {
        if (x2Var == null) {
            v4.f("MicroMsg.TingPlatformPlayer", "addPlayerStateClient listener is null");
        } else {
            g0().w0(x2Var);
        }
    }
}
