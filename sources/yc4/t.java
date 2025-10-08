package yc4;

import com.tencent.mm.plugin.voip.ui.t0;

/* loaded from: classes13.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f434779d;

    public t(v vVar) {
        this.f434779d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f434779d.f434782f) {
            t0 t0Var = this.f434779d.f434782f[0];
            if (t0Var != null) {
                t0Var.a(true);
                this.f434779d.f434782f[0] = null;
            }
        }
    }
}
