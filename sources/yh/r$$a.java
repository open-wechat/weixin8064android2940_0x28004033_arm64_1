package yh;

import android.content.Context;
import android.provider.Settings;
import com.tencent.mars.comm.NetworkSignalUtil;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Map;

/* loaded from: classes11.dex */
public final /* synthetic */ class r$$a implements f4.a {
    @Override // f4.a
    public final void accept(Object obj) {
        Map map = (Map) obj;
        Context context = a3.f181960a;
        map.put("stat-bat-temp", Integer.valueOf(dh.m.m(context)));
        map.put("stat-dev-thermal", Integer.valueOf(dh.m.u(context)));
        map.put("stat-dev-watt", Integer.valueOf(dh.m.n(context)));
        map.put("stat-dev-light", Integer.valueOf(Settings.System.getInt(context.getContentResolver(), "screen_brightness", Integer.MIN_VALUE)));
        map.put("stat-net-radio", Long.valueOf(NetworkSignalUtil.getGSMSignalStrength()));
        map.put("stat-net-wifi", Long.valueOf(NetworkSignalUtil.getWifiSignalStrength()));
        int i16 = 0;
        for (int i17 : dh.m.p()) {
            if (i17 > i16) {
                i16 = i17;
            }
        }
        map.put("stat-cpu-freq", Integer.valueOf(i16));
    }
}
