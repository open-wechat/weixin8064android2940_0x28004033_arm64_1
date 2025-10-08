package z71;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f442295d;

    /* renamed from: e */
    public final /* synthetic */ ze.f f442296e;

    /* renamed from: f */
    public final /* synthetic */ Runnable f442297f;

    public e(j jVar, ze.f fVar, Runnable runnable) {
        this.f442295d = jVar;
        this.f442296e = fVar;
        this.f442297f = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.f442295d;
        if (jVar.f442313g != null) {
            this.f442297f.run();
            return;
        }
        ((ArrayList) jVar.f442315i).add(this.f442296e);
    }
}
