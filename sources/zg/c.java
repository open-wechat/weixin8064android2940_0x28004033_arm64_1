package zg;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseArray;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import f4.d;
import f4.i;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes11.dex */
public class c extends yg.a {

    /* renamed from: b */
    public final SparseArray f444629b = new SparseArray();

    public static float k(long j16, long j17) {
        return (j16 / (j17 * 1.0f)) * 100.0f;
    }

    public static String l(String str, int i16) {
        if (str != null && str.length() >= i16) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(new String(new char[i16 - (str == null ? 0 : str.length())]).replace("\u0000", " "));
        sb6.append(str);
        return sb6.toString();
    }

    public static String m(float f16, int i16) {
        return String.format("%." + i16 + "f", Float.valueOf(f16));
    }

    public static List n(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ArrayList arrayList = new ArrayList();
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.processName.contains(context.getPackageName())) {
                    arrayList.add(new d(Integer.valueOf(runningAppProcessInfo.pid), runningAppProcessInfo.processName));
                }
            }
        }
        return arrayList;
    }

    @Override // yg.e3
    public int b() {
        return Integer.MIN_VALUE;
    }

    @Override // yg.a
    public String i() {
        return "Matrix.battery.TopThread";
    }

    public void o() {
        this.f444629b.clear();
    }

    public void p(int i16, i iVar, b bVar) {
        if (((com.tencent.matrix.batterycanary.monitor.feature.c) this.f436284a.i(com.tencent.matrix.batterycanary.monitor.feature.c.class)) == null) {
            return;
        }
        long j16 = i16 * 1000;
        AtomicReference atomicReference = new AtomicReference(null);
        HandlerThread handlerThread = new HandlerThread("matrix_top");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        handler.postDelayed(new a(this, atomicReference, bVar, j16, handler, iVar), j16);
    }
}
