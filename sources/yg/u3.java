package yg;

import android.os.Handler;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Handler f436505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f436506e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x3 f436507f;

    public u3(x3 x3Var, Handler handler, long j16) {
        this.f436507f = x3Var;
        this.f436505d = handler;
        this.f436506e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        x3 x3Var = this.f436507f;
        int i16 = x3Var.f436545c + 1;
        x3Var.f436545c = i16;
        v3 v3Var = x3Var.f436547e;
        if (v3Var != null) {
            w3 w3Var = x3Var.f436544b;
            p3 p3Var = (p3) v3Var;
            q3 q3Var = p3Var.f436484b;
            q3Var.f436489a.f436284a.g(i16, w3Var);
            x3 x3Var2 = p3Var.f436483a;
            if (x3Var2.f436545c >= 30) {
                z3 z3Var = q3Var.f436489a;
                x3Var2.a(z3Var.f436284a.f423266f);
                Iterator it = ((ConcurrentHashMap) z3Var.f436565c).entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((Map.Entry) it.next()).getValue() == x3Var2) {
                        it.remove();
                        break;
                    }
                }
            }
        }
        int i17 = x3Var.f436545c;
        x3Var.getClass();
        if (i17 < 30) {
            this.f436505d.postDelayed(this, this.f436506e);
        }
    }
}
