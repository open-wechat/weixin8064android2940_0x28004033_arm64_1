package zc;

import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class f0 {

    /* renamed from: a */
    public final ConcurrentHashMap f443395a = new ConcurrentHashMap();

    public f0() {
        new Handler(Looper.getMainLooper());
    }

    public final boolean a(Class cls) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            ConcurrentHashMap concurrentHashMap = this.f443395a;
            for (e0 e0Var : concurrentHashMap.keySet()) {
                if (cls.isInstance(e0Var)) {
                    boolean zA = e0Var.a();
                    if (((Boolean) concurrentHashMap.get(e0Var)).booleanValue()) {
                        concurrentHashMap.remove(e0Var);
                    }
                    if (zA) {
                        return true;
                    }
                }
            }
        } else {
            m2.e("LuggagePageEventBus", "notifyListener on non-UI thread", null);
        }
        return false;
    }
}
