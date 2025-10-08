package y64;

import android.os.SystemClock;
import fn2.m0;
import rd5.t0;

/* loaded from: classes14.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v f432438d;

    /* renamed from: e */
    public final /* synthetic */ q64.b f432439e;

    /* renamed from: f */
    public final /* synthetic */ q64.b f432440f;

    public l(v vVar, q64.b bVar, q64.b bVar2) {
        this.f432438d = vVar;
        this.f432439e = bVar;
        this.f432440f = bVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVar = this.f432438d;
        if (vVar.f432468k) {
            vVar.getClass();
            b74.r rVar = this.f432438d.f432471n;
            if (rVar != null) {
                q64.b bVar = this.f432439e;
                if (!(bVar instanceof q64.b)) {
                    bVar = null;
                }
                ((m0) rVar).C(new b74.e(bVar != null ? bVar.U1 : 0L, SystemClock.uptimeMillis(), this.f432438d.T));
            }
            ((t0) t0.f344539d).j(new k(this.f432440f), 20L);
            this.f432438d.S = null;
        }
    }
}
