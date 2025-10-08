package yg;

import android.os.Handler;
import android.os.IBinder;
import android.os.SystemClock;

/* loaded from: classes11.dex */
public class x3 {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f436543a;

    /* renamed from: b, reason: collision with root package name */
    public final w3 f436544b;

    /* renamed from: c, reason: collision with root package name */
    public int f436545c;

    /* renamed from: d, reason: collision with root package name */
    public Runnable f436546d;

    /* renamed from: e, reason: collision with root package name */
    public v3 f436547e;

    public x3(IBinder iBinder, String str, int i16, String str2, String str3) {
        this.f436543a = iBinder;
        this.f436544b = new w3(str, i16, str2, str3);
    }

    public void a(Handler handler) {
        Runnable runnable = this.f436546d;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
            this.f436546d = null;
        }
        w3 w3Var = this.f436544b;
        w3Var.getClass();
        w3Var.f436534f = SystemClock.uptimeMillis();
    }

    public boolean equals(Object obj) {
        if (obj instanceof x3) {
            return this.f436543a.equals(obj);
        }
        return false;
    }

    public int hashCode() {
        return this.f436543a.hashCode();
    }
}
