package yq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautifyPanel;
import java.lang.ref.WeakReference;
import js0.f6;
import js0.g6;
import js0.h6;
import js0.i6;
import js0.m7;

/* loaded from: classes6.dex */
public final class l extends gj3.i {

    /* renamed from: b */
    public final /* synthetic */ BeautifyPanel f438556b;

    public l(BeautifyPanel beautifyPanel) {
        this.f438556b = beautifyPanel;
    }

    @Override // gj3.c
    public void b(fj3.u layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        BeautifyPanel beautifyPanel = this.f438556b;
        beautifyPanel.setVisibility(4);
        int iOrdinal = beautifyPanel.f65487g.ordinal();
        if (iOrdinal == 0) {
            beautifyPanel.f65484d.invoke();
        } else if (iOrdinal == 1) {
            WeakReference weakReference = beautifyPanel.f65485e;
            if (weakReference == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            n nVar = (n) weakReference.get();
            if (nVar != null) {
                h hVar = new h(beautifyPanel);
                hr0.c0 c0Var = (hr0.c0) nVar;
                m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
                kotlinx.coroutines.l.d(m7Var.ga(), null, null, new f6(m7Var, null), 3, null);
                kotlinx.coroutines.l.d(c0Var.f(), kotlinx.coroutines.internal.b0.f293133a, null, new hr0.r(c0Var, hVar, null), 2, null);
            }
        } else if (iOrdinal == 2) {
            WeakReference weakReference2 = beautifyPanel.f65485e;
            if (weakReference2 == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            n nVar2 = (n) weakReference2.get();
            if (nVar2 != null) {
                i iVar = new i(beautifyPanel);
                hr0.c0 c0Var2 = (hr0.c0) nVar2;
                m7 m7Var2 = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
                kotlinx.coroutines.l.d(m7Var2.ga(), null, null, new i6(m7Var2, null), 3, null);
                kotlinx.coroutines.l.d(c0Var2.f(), kotlinx.coroutines.internal.b0.f293133a, null, new hr0.a0(c0Var2, iVar, null), 2, null);
            }
        } else if (iOrdinal == 3) {
            WeakReference weakReference3 = beautifyPanel.f65485e;
            if (weakReference3 == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            n nVar3 = (n) weakReference3.get();
            if (nVar3 != null) {
                j jVar = new j(beautifyPanel);
                hr0.c0 c0Var3 = (hr0.c0) nVar3;
                m7 m7Var3 = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
                kotlinx.coroutines.l.d(m7Var3.ga(), null, null, new h6(m7Var3, null), 3, null);
                kotlinx.coroutines.l.d(c0Var3.f(), kotlinx.coroutines.internal.b0.f293133a, null, new hr0.x(c0Var3, jVar, null), 2, null);
            }
        } else if (iOrdinal == 4) {
            WeakReference weakReference4 = beautifyPanel.f65485e;
            if (weakReference4 == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            n nVar4 = (n) weakReference4.get();
            if (nVar4 != null) {
                k kVar = new k(beautifyPanel);
                hr0.c0 c0Var4 = (hr0.c0) nVar4;
                m7 m7Var4 = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
                kotlinx.coroutines.l.d(m7Var4.ga(), null, null, new g6(m7Var4, null), 3, null);
                kotlinx.coroutines.l.d(c0Var4.f(), kotlinx.coroutines.internal.b0.f293133a, null, new hr0.u(c0Var4, kVar, null), 2, null);
            }
        }
        beautifyPanel.f65487g = g.f438509d;
    }

    @Override // gj3.c
    public void d(fj3.u layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        this.f438556b.setEnabled(true);
    }
}
