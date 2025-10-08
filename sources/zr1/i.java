package zr1;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final q3 f447206a = new q3(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    public static final q3 f447207b = new q3("DataReportService#ThreadUtils#ASYNC_HANDLER", new h());

    /* renamed from: c, reason: collision with root package name */
    public static final List f447208c = new ArrayList();

    public static void a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            c(runnable);
        }
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        f447207b.post(runnable);
    }

    public static void c(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        f447206a.post(runnable);
    }

    public static void d(Runnable runnable, long j16) {
        if (runnable == null) {
            return;
        }
        f447206a.postDelayed(runnable, j16);
    }

    public static q3 e(n3 n3Var) {
        if (n3Var != null) {
            ArrayList arrayList = (ArrayList) f447208c;
            if (!arrayList.contains(n3Var)) {
                arrayList.add(n3Var);
            }
        }
        return f447207b;
    }
}
