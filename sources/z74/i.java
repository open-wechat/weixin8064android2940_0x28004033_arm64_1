package z74;

import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.Objects;
import pp2.f5;

/* loaded from: classes9.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f442465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b94.j f442466e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f442467f;

    public i(j jVar, b94.j jVar2, byte[] bArr) {
        this.f442465d = jVar;
        this.f442466e = jVar2;
        this.f442467f = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ho4.i0 i0Var;
        ho4.i0 i0Var2;
        j jVar = this.f442465d;
        b94.j jVar2 = this.f442466e;
        byte[] bArr = this.f442467f;
        jVar.getClass();
        if (jVar2 != b94.j.f13472e) {
            if (jVar2 == b94.j.f13473f) {
                if (jVar.f442488m) {
                    m2.s("MicroMsg.TingAudioFocusController", "abandonFocus failed for requestFocusManual " + jVar.f442485g.f263800a, null);
                    return;
                }
                m2.j("MicroMsg.TingAudioFocusController", "abandonFocus  " + jVar.f442485g.f263800a, null);
                ho4.j0 j0Var = jVar.f442486h;
                if (j0Var != null) {
                    boolean zNh = ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
                    jVar.f442486h = null;
                    if (zNh && (jVar.f442485g instanceof ho4.x)) {
                        Objects.toString(h84.h.f259912a);
                        h84.h.f259912a = null;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        ho4.e eVarUc = ((ho4.k0) bv4.n0.c(ho4.k0.class)).uc();
        if (eVarUc.f263791a) {
            ho4.j0 j0Var2 = eVarUc.f263792b;
            if (kotlin.jvm.internal.o.b((j0Var2 == null || (i0Var2 = ((io4.e) j0Var2).f271783b) == null) ? null : i0Var2.getClass(), jVar.f442485g.getClass())) {
                ho4.j0 j0Var3 = eVarUc.f263792b;
                if (kotlin.jvm.internal.o.b((j0Var3 == null || (i0Var = ((io4.e) j0Var3).f271783b) == null) ? null : i0Var.f263800a, jVar.f442485g.f263800a)) {
                    m2.j("MicroMsg.TingAudioFocusController", "current focus scene is same as request scene, skip", null);
                    ah0.v.V(new f(jVar, 0, bArr));
                    return;
                }
            }
        }
        if (((w6) ((f5) bv4.n0.c(f5.class))).Oe()) {
            m2.j("MicroMsg.TingAudioFocusController", "requestFocus fail, isAnchorLiving", null);
            jVar.g0(null, true);
            ah0.v.V(new f(jVar, -1, bArr));
            return;
        }
        g74.a tingBizType = jVar.f442482d;
        kotlin.jvm.internal.o.g(tingBizType, "tingBizType");
        m2.j("MicroMsg.TingFloatBallManager", "checkUpdateFloatBallType tingBizType: " + tingBizType, null);
        g74.a aVar = g74.a.f236589f;
        if (tingBizType == aVar) {
            ho4.e eVarUc2 = ((ho4.k0) bv4.n0.c(ho4.k0.class)).uc();
            g74.a aVar2 = h84.h.f259912a;
            StringBuilder sb6 = new StringBuilder("checkUpdateFloatBallType currentFloatBallType: ");
            sb6.append(aVar2);
            sb6.append(", currentFocusState: ");
            sb6.append(eVarUc2.f263791a);
            sb6.append(", ");
            ho4.j0 j0Var4 = eVarUc2.f263792b;
            sb6.append(j0Var4 != null ? ((io4.e) j0Var4).f271783b : null);
            m2.j("MicroMsg.TingFloatBallManager", sb6.toString(), null);
            if (eVarUc2.f263791a) {
                ho4.j0 j0Var5 = eVarUc2.f263792b;
                if ((j0Var5 != null ? ((io4.e) j0Var5).f271783b : null) instanceof ho4.x) {
                    g74.a aVar3 = g74.a.f236588e;
                    Objects.toString(h84.h.f259912a);
                    Objects.toString(aVar3);
                    h84.h.f259912a = aVar3;
                } else {
                    ho4.j0 j0Var6 = eVarUc2.f263792b;
                    if (((j0Var6 != null ? ((io4.e) j0Var6).f271783b : null) instanceof ho4.b0) && aVar2 != g74.a.f236588e) {
                        Objects.toString(h84.h.f259912a);
                        Objects.toString(aVar);
                        h84.h.f259912a = aVar;
                    }
                }
            } else {
                Objects.toString(h84.h.f259912a);
                Objects.toString(aVar);
                h84.h.f259912a = aVar;
            }
        } else if (tingBizType == g74.a.f236588e) {
            Objects.toString(h84.h.f259912a);
            Objects.toString(tingBizType);
            h84.h.f259912a = tingBizType;
        }
        ho4.j0 j0VarIg = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(jVar.f442485g, (ho4.f) jVar.f442484f.get());
        io4.e eVar = (io4.e) j0VarIg;
        if (eVar.f271784c) {
            m2.j("MicroMsg.TingAudioFocusController", "requestFocus success, " + jVar.f442485g.f263800a + ", currentLockFocusScene: " + eVar.f271785d, null);
            ah0.v.V(new f(jVar, 0, bArr));
        } else {
            m2.j("MicroMsg.TingAudioFocusController", "requestFocus fail", null);
            jVar.g0(j0VarIg, false);
            ah0.v.V(new f(jVar, -1, bArr));
        }
        jVar.f442486h = j0VarIg;
    }
}
