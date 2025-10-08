package z74;

import b94.e2;
import b94.w2;
import b94.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.WeakPtr;
import f74.v4;
import java.util.concurrent.CopyOnWriteArraySet;
import vj.ka;

/* loaded from: classes9.dex */
public final class q0 extends w2 {

    /* renamed from: d */
    public final g74.a f442516d;

    /* renamed from: e */
    public final CopyOnWriteArraySet f442517e;

    /* renamed from: f */
    public a84.c f442518f;

    /* renamed from: g */
    public boolean f442519g;

    /* renamed from: h */
    public long f442520h;

    /* renamed from: i */
    public boolean f442521i;

    /* renamed from: m */
    public Float f442522m;

    /* renamed from: n */
    public byte[] f442523n;

    /* renamed from: o */
    public byte[] f442524o;

    /* renamed from: p */
    public a84.c f442525p;

    /* renamed from: q */
    public boolean f442526q;

    /* renamed from: r */
    public final oh5.g f442527r;

    /* renamed from: s */
    public final String f442528s;

    /* renamed from: t */
    public final String f442529t;

    public q0(g74.a tingBizType) {
        kotlin.jvm.internal.o.g(tingBizType, "tingBizType");
        this.f442516d = tingBizType;
        this.f442517e = new CopyOnWriteArraySet();
        m2.j("MicroMsg.TingPlatformPlayerCore", "initTingPlatformPlayerCore " + tingBizType, null);
        this.f442527r = oh5.h.a(j0.f442489d);
        this.f442528s = "MicroMsg.TingPlatformPlayerCoreTask@" + j0();
        this.f442529t = "MicroMsg.TingPlatformPlayerCore@" + j0();
    }

    @Override // b94.z2
    public float b() {
        Float fValueOf = this.f442522m;
        if (fValueOf == null) {
            a84.c cVar = this.f442518f;
            fValueOf = cVar != null ? Float.valueOf(cVar.b()) : null;
            if (fValueOf == null) {
                return 1.0f;
            }
        }
        return fValueOf.floatValue();
    }

    @Override // b94.z2
    public int c() {
        return 0;
    }

    @Override // b94.z2
    public long g() {
        a84.c cVar = this.f442518f;
        if (cVar != null) {
            return cVar.g();
        }
        return 0L;
    }

    public final void g0() {
        g74.a aVar = g74.a.f236596p;
        g74.a aVar2 = this.f442516d;
        if (aVar2 == aVar) {
            return;
        }
        if (aVar2 != g74.a.f236588e) {
            if (aVar2 != g74.a.f236595o) {
                zs4.b.g(i84.o.f268357d);
            }
        } else {
            e2 e2VarH0 = o74.r.f317237d.h0();
            if ((e2VarH0 != null ? v4.b(e2VarH0) : null) == ka.f383151f) {
                m2.j("MicroMsg.TingMediaController", "dot not do tryConnect for idle now", null);
            } else {
                zs4.b.g(o74.k.f317228d);
            }
        }
    }

    @Override // b94.z2
    public long h() {
        if (this.f442521i) {
            return this.f442520h;
        }
        a84.c cVar = this.f442518f;
        if (cVar != null) {
            return cVar.h();
        }
        return 0L;
    }

    @Override // b94.z2
    public long j() {
        a84.c cVar = this.f442518f;
        if (cVar != null) {
            return cVar.j();
        }
        return 0L;
    }

    public final String j0() {
        return (String) this.f442527r.getValue();
    }

    @Override // b94.z2
    public void m1(x2 x2Var) {
        this.f442517e.remove(new WeakPtr(x2Var));
    }

    public final void o0() {
        StringBuilder sb6 = new StringBuilder("stop last player core. playId:");
        a84.c cVar = this.f442525p;
        sb6.append(cVar != null ? Integer.valueOf(cVar.o()) : null);
        m2.j(this.f442529t, sb6.toString(), null);
        a84.c cVar2 = this.f442525p;
        if (cVar2 != null) {
            cVar2.stop();
        }
        a84.c cVar3 = this.f442525p;
        if (cVar3 != null) {
            cVar3.release();
        }
        this.f442525p = null;
    }

    @Override // b94.z2
    public void w0(x2 x2Var) {
        if (x2Var == null) {
            v4.f(this.f442529t, "addPlayerStateClient listener is null");
        } else {
            this.f442517e.add(new WeakPtr(x2Var));
        }
    }
}
