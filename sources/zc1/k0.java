package zc1;

import android.os.Looper;
import rd5.t0;

/* loaded from: classes6.dex */
public abstract class k0 {

    /* renamed from: a */
    public static volatile j0 f443507a;

    public static j0 a() {
        if (f443507a == null) {
            synchronized (k0.class) {
                if (f443507a == null) {
                    f443507a = new j0("Luggage.Common.ThreadUtil.WORKER_THREAD");
                }
            }
        }
        return f443507a;
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            ((t0) t0.f344539d).B(runnable);
        }
    }
}
