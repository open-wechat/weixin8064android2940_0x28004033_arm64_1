package yh;

import android.os.SystemClock;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes3.dex */
public class c implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        Map map = a.f436653e;
        synchronized (map) {
            for (Pair pair : ((HashMap) map).values()) {
                long jUptimeMillis = SystemClock.uptimeMillis() - ((Long) pair.second).longValue();
                if (jUptimeMillis >= 60000 && ((String) pair.first).contains("@")) {
                    int iIndexOf = ((String) pair.first).indexOf("@");
                    String strSubstring = ((String) pair.first).substring(0, iIndexOf);
                    String strSubstring2 = ((String) pair.first).substring(iIndexOf + 1);
                    if (strSubstring2.contains("@")) {
                        int iIndexOf2 = strSubstring2.indexOf("@");
                        String strSubstring3 = strSubstring2.substring(0, iIndexOf2);
                        String strSubstring4 = strSubstring2.substring(iIndexOf2 + 1);
                        m2.s("Matrix.battery.AmsInvokeListener", "Long WakeLock: " + strSubstring + "@" + strSubstring3 + ", from=" + strSubstring4 + ", duringMin=" + Math.max(jUptimeMillis / 60000, 1L) + ", since=" + new SimpleDateFormat("HH:mm:ss", Locale.ENGLISH).format(new Date(System.currentTimeMillis() - jUptimeMillis)), null);
                        zn.a.a(1, "longWakelock", null, null, String.valueOf(Math.max(jUptimeMillis / 60000, 1L)), strSubstring, strSubstring4);
                    }
                }
            }
            ((HashMap) a.f436653e).clear();
        }
    }
}
