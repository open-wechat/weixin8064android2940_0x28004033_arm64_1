package zc1;

import java.util.concurrent.FutureTask;

/* loaded from: classes8.dex */
public abstract class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final FutureTask f443506d;

    public i0(Runnable runnable) {
        this.f443506d = new FutureTask(runnable, 0);
    }

    public void onDestroy() {
        run();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f443506d.run();
    }
}
