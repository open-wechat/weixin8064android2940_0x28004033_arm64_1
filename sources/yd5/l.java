package yd5;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes11.dex */
public class l implements j {

    /* renamed from: d, reason: collision with root package name */
    public final Handler f435038d = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        long id6 = Thread.currentThread().getId();
        Handler handler = this.f435038d;
        if (id6 == handler.getLooper().getThread().getId()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    @Override // yd5.j
    public String getTag() {
        return ee5.b.b().f220770a;
    }

    @Override // yd5.j
    public void j() {
        this.f435038d.removeCallbacksAndMessages(null);
    }
}
