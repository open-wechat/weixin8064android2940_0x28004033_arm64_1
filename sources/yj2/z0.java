package yj2;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import wq4.q04;
import xm2.ha;
import xm2.pa;

/* loaded from: classes3.dex */
public final class z0 implements a1 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f437384d;

    public z0(WeakReference rReplayPluginLayout) {
        kotlin.jvm.internal.o.g(rReplayPluginLayout, "rReplayPluginLayout");
        this.f437384d = rReplayPluginLayout;
    }

    @Override // xm2.pa
    public void A(ha haVar, b74.a aVar) {
    }

    @Override // xm2.pa
    public void C(q04 q04Var, long j16) {
        com.tencent.mm.plugin.finder.live.view.k0 k0VarH = h();
        if (k0VarH != null) {
        }
    }

    @Override // xm2.pa
    public void E(q04 q04Var) {
        bk2.i iVar;
        a1 a1Var;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarH = h();
        if (k0VarH == null || (iVar = (bk2.i) k0VarH.getPlugin(bk2.i.class)) == null || (a1Var = iVar.f16718r) == null) {
            return;
        }
        ((m) a1Var).E(q04Var);
    }

    @Override // xm2.pa
    public void G(q04 q04Var, b74.a aVar) {
        bk2.i iVar;
        a1 a1Var;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarH = h();
        if (k0VarH == null || (iVar = (bk2.i) k0VarH.getPlugin(bk2.i.class)) == null || (a1Var = iVar.f16718r) == null) {
            return;
        }
        ((m) a1Var).G(q04Var, aVar);
    }

    @Override // xm2.pa
    public void H(q04 q04Var, long j16, aq2.a aVar) {
        com.tencent.mm.plugin.finder.live.view.k0 k0VarH = h();
        if (k0VarH != null) {
        }
    }

    @Override // yj2.a1
    public void a(int i16) {
        bk2.i iVar;
        a1 a1Var;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarH = h();
        if (k0VarH == null || (iVar = (bk2.i) k0VarH.getPlugin(bk2.i.class)) == null || (a1Var = iVar.f16718r) == null) {
            return;
        }
        ((m) a1Var).a(i16);
    }

    @Override // xm2.pa
    public void b(float f16) {
        bk2.i iVar;
        a1 a1Var;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarH = h();
        if (k0VarH == null || (iVar = (bk2.i) k0VarH.getPlugin(bk2.i.class)) == null || (a1Var = iVar.f16718r) == null) {
            return;
        }
        ((m) a1Var).b(f16);
    }

    @Override // xm2.pa
    public void d(q04 q04Var) {
        com.tencent.mm.plugin.finder.live.view.k0 k0VarH = h();
        if (k0VarH != null) {
        }
    }

    @Override // xm2.pa
    public void g(q04 q04Var, ha haVar, int i16, b74.d dVar) {
        com.tencent.mm.plugin.finder.live.view.k0 k0VarH = h();
        if (k0VarH != null) {
        }
    }

    public final com.tencent.mm.plugin.finder.live.view.k0 h() {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = (com.tencent.mm.plugin.finder.live.view.k0) this.f437384d.get();
        if (k0Var == null) {
            m2.j("VideoPlayLifecycleFullUIProxy", "getPluginLayout fail!", null);
        }
        return k0Var;
    }

    @Override // xm2.pa
    public void j(q04 q04Var, b74.s sVar) {
        com.tencent.mm.plugin.finder.live.view.k0 k0VarH = h();
        if (k0VarH != null) {
        }
    }

    @Override // xm2.pa
    public void p(q04 q04Var, ha haVar, int i16) {
    }

    @Override // xm2.pa
    public void s(q04 q04Var, long j16, long j17) {
        com.tencent.mm.plugin.finder.live.view.k0 k0VarH = h();
        if (k0VarH != null) {
        }
    }

    @Override // xm2.pa
    public void t(q04 q04Var, ha haVar, int i16) {
    }

    @Override // xm2.pa
    public void x(q04 q04Var) {
        bk2.i iVar;
        a1 a1Var;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarH = h();
        if (k0VarH == null || (iVar = (bk2.i) k0VarH.getPlugin(bk2.i.class)) == null || (a1Var = iVar.f16718r) == null) {
            return;
        }
        ((m) a1Var).x(q04Var);
    }

    @Override // xm2.pa
    public void y(q04 q04Var, int i16, int i17, b74.q qVar) {
        bk2.i iVar;
        a1 a1Var;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarH = h();
        if (k0VarH == null || (iVar = (bk2.i) k0VarH.getPlugin(bk2.i.class)) == null || (a1Var = iVar.f16718r) == null) {
            return;
        }
        pa.e(a1Var, q04Var, i16, i17, null, 8, null);
    }
}
