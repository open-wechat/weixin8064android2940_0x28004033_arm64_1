package yg;

import android.os.Handler;
import com.eclipsesource.mmv8.Platform;
import java.util.Collections;

/* loaded from: classes11.dex */
public class p1 implements dh.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f436482a;

    public p1(d2 d2Var) {
        this.f436482a = d2Var;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        String str;
        d2 d2Var = this.f436482a;
        int iIntValue = ((Integer) obj).intValue();
        d2Var.getClass();
        dh.k kVar = (dh.k) dh.m.t();
        synchronized (kVar) {
            kVar.f211392d = new dh.h(Integer.valueOf(iIntValue), 5000);
        }
        synchronized ("Matrix.battery.DeviceStatusMonitorFeature") {
            if (d2Var.f436351c != Collections.EMPTY_LIST) {
                switch (iIntValue) {
                    case 1:
                        str = "charging";
                        break;
                    case 2:
                        str = "non_charge";
                        break;
                    case 3:
                        str = "screen_off";
                        break;
                    case 4:
                        str = "standby_on";
                        break;
                    case 5:
                        str = "screen_on";
                        break;
                    case 6:
                        str = "standby_off";
                        break;
                    case 7:
                        str = "doze_on";
                        break;
                    case 8:
                        str = "doze_off";
                        break;
                    default:
                        str = Platform.UNKNOWN;
                        break;
                }
                vi.j.c("Matrix.battery.LifeCycle", "onStat >> ".concat(str), new Object[0]);
                d2Var.f436351c.add(0, new dh.f2(String.valueOf(iIntValue)));
                Handler handler = d2Var.f436284a.f423266f;
                Runnable runnable = d2Var.f436352d;
                handler.removeCallbacks(runnable);
                d2Var.f436284a.f423266f.postDelayed(runnable, 1000L);
            }
        }
    }
}
