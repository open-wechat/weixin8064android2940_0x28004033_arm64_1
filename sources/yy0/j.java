package yy0;

import android.content.Context;
import com.tencent.mm.platformtools.BroadcastHelper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes9.dex */
public class j implements Runnable {
    public j(BroadcastHelper broadcastHelper) {
    }

    @Override // java.lang.Runnable
    public void run() {
        nt4.d dVar = nt4.d.f314658a;
        Context context = a3.f181960a;
        if (context == null) {
            m2.e("NetWorkCache", "initCache error ctx is null", null);
        } else {
            synchronized (dVar) {
                m2.j("NetWorkCache", "registerNetWorkBroadCastReceiver = " + nt4.d.f314659b, null);
                if (!nt4.d.f314659b) {
                    ((rd5.t0) rd5.t0.f344539d).g(new nt4.b(context));
                    nt4.d.f314659b = true;
                }
            }
        }
        boolean zI = r4.G().i("clicfg_network_cache_wifi", true);
        boolean zI2 = r4.G().i("clicfg_network_cache_wap", true);
        boolean zI3 = r4.G().i("clicfg_get_active_network_cache", true);
        nt4.d.f314663f = zI;
        nt4.d.f314664g = zI2;
        nt4.d.f314665h = zI3;
    }
}
