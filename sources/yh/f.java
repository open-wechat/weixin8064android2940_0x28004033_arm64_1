package yh;

import android.app.PendingIntent;
import android.content.pm.PackageManager;
import bv4.n0;
import c70.i3;
import com.tencent.mm.feature.performance.q;

/* loaded from: classes8.dex */
public class f implements ie0.b {
    @Override // ie0.b
    public void a(String str, String str2, String str3, String str4, String str5, Object obj, Object obj2) {
    }

    @Override // ie0.b
    public void b(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) throws PackageManager.NameNotFoundException, ClassNotFoundException {
        int i16;
        a.c("alarm", str, str2, str3, str4, str5, obj, objArr);
        str4.getClass();
        switch (str4) {
            case "setExactAndAllowWhileIdle":
            case "setInexactRepeating":
            case "set":
            case "setWindow":
            case "setRepeating":
            case "setExact":
                PendingIntent pendingIntent = null;
                long jLongValue = 0;
                for (Object obj2 : objArr) {
                    if (jLongValue == 0 && (obj2 instanceof Long)) {
                        jLongValue = ((Long) obj2).longValue();
                    }
                    if (pendingIntent == null && (obj2 instanceof PendingIntent)) {
                        pendingIntent = (PendingIntent) obj2;
                    }
                }
                if (pendingIntent != null && jLongValue >= System.currentTimeMillis()) {
                    ((q) ((i3) n0.c(i3.class))).ma("type_alarm", jLongValue, com.tencent.mm.app.z.f51272c, "", pendingIntent.toString());
                    break;
                }
                break;
        }
    }
}
