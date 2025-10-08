package zp0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import js0.m7;
import js0.t4;
import js0.u4;

/* loaded from: classes6.dex */
public final class t0 implements ho0.y {

    /* renamed from: a, reason: collision with root package name */
    public boolean f446631a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v0 f446632b;

    public t0(v0 v0Var) {
        this.f446632b = v0Var;
    }

    @Override // ho0.y
    public void a() {
        v0 v0Var = this.f446632b;
        m7 m7Var = (m7) v0Var.E3().O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new u4(m7Var, null), 3, null);
        m2.j("ComposingTextPanelUIC", "videoSubtitleService onError: ", null);
        v0.k4(v0Var, gq0.g.f255311f);
        s65.a1.f(new q0(v0Var));
    }

    @Override // ho0.y
    public void b() {
        m2.j("ComposingTextPanelUIC", "videoSubtitleService onStartAutomatic: ", null);
        gq0.g gVar = gq0.g.f255310e;
        v0 v0Var = this.f446632b;
        v0.k4(v0Var, gVar);
        s65.a1.f(new s0(v0Var));
    }

    @Override // ho0.y
    public void c(List list) {
        v0 v0Var = this.f446632b;
        m7 m7Var = (m7) v0Var.E3().O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new t4(m7Var, null), 3, null);
        StringBuilder sb6 = new StringBuilder("videoSubtitleService onResult: size: ");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        m2.j("ComposingTextPanelUIC", sb6.toString(), null);
        this.f446631a = true;
        pq0.a0 a0Var = v0Var.L3().f348262w;
        if (a0Var == null) {
            return;
        }
        kotlinx.coroutines.l.d(v0Var.getMainScope(), null, null, new f0(list, a0Var, v0Var, null), 3, null);
    }

    @Override // ho0.y
    public void onCancel() {
        m2.j("ComposingTextPanelUIC", "videoSubtitleService onCancel: " + this.f446631a, null);
        boolean z16 = this.f446631a;
        v0 v0Var = this.f446632b;
        if (z16) {
            v0.k4(v0Var, gq0.g.f255311f);
        } else {
            v0.k4(v0Var, gq0.g.f255309d);
        }
    }

    @Override // ho0.y
    public void onProgress(float f16) {
        s65.a1.f(new r0(this.f446632b, f16));
    }
}
