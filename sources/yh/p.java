package yh;

import android.util.SparseArray;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dh.t0;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import yg.c1;
import yg.d3;
import yg.o2;

/* loaded from: classes11.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static List f436776a = Collections.emptyList();

    /* renamed from: b, reason: collision with root package name */
    public static int f436777b = dh.m.u(a3.f181960a);

    /* renamed from: c, reason: collision with root package name */
    public static long f436778c = 0;

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(xg.b r30, yg.o2 r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yh.p.a(xg.b, yg.o2, java.lang.String):void");
    }

    public static void b(final String str, final c1 c1Var, final boolean z16) {
        final xg.b bVar;
        final wg.u uVarE = nh.d.e();
        if (uVarE == null) {
            return;
        }
        if ((str.equals("canary") || str.equals("module") || str.equals("biz") || str.equals("alertBatt") || str.equals("alertThermal")) && (bVar = c1Var.f436320l) != null) {
            c1Var.u(JiffiesMonitorFeature$JiffiesSnapshot.class, new t0() { // from class: yh.p$$m
                /* JADX WARN: Removed duplicated region for block: B:183:0x05da A[Catch: Exception -> 0x060d, TryCatch #0 {Exception -> 0x060d, blocks: (B:173:0x05ba, B:175:0x05c4, B:177:0x05ca, B:191:0x05f6, B:193:0x05fc, B:182:0x05d7, B:183:0x05da, B:189:0x05e9, B:190:0x05ee), top: B:296:0x05ba }] */
                /* JADX WARN: Removed duplicated region for block: B:193:0x05fc A[Catch: Exception -> 0x060d, TRY_LEAVE, TryCatch #0 {Exception -> 0x060d, blocks: (B:173:0x05ba, B:175:0x05c4, B:177:0x05ca, B:191:0x05f6, B:193:0x05fc, B:182:0x05d7, B:183:0x05da, B:189:0x05e9, B:190:0x05ee), top: B:296:0x05ba }] */
                /* JADX WARN: Removed duplicated region for block: B:218:0x06a8 A[PHI: r12
  0x06a8: PHI (r12v4 int) = (r12v3 int), (r12v3 int), (r12v6 int) binds: [B:207:0x0665, B:209:0x066d, B:211:0x0675] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:79:0x0316  */
                /* JADX WARN: Removed duplicated region for block: B:80:0x0319  */
                @Override // dh.t0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void accept(java.lang.Object r48) {
                    /*
                        Method dump skipped, instructions count: 3069
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: yh.p$$m.accept(java.lang.Object):void");
                }
            });
        }
    }

    public static void c(boolean z16, String str, o2 o2Var) {
        String str2;
        String strG = i.g();
        StringBuilder sb6 = new StringBuilder("finish=");
        d3 d3Var = o2Var.f436476c;
        int i16 = ((yg.f) d3Var).f436368h;
        int i17 = ((yg.f) d3Var).f436369i;
        long jMax = Math.max(1L, o2Var.f436477d / 60000);
        d3 d3Var2 = o2Var.f436476c;
        long jLongValue = ((Long) ((yg.f) d3Var2).f436367g.f436542a).longValue() / jMax;
        m2.j("Matrix.battery.BatteryReporter", "#reportTaskJiffiesException, feat = " + str, null);
        sb6.append(((yg.f) d3Var2).f436371k);
        int iL = dh.m.l(a3.f181960a);
        sb6.append("|batTemp=");
        sb6.append(iL);
        int[] iArrP = dh.m.p();
        if (iArrP.length > 0) {
            sb6.append("|cupFreq=");
            sb6.append(Arrays.toString(iArrP));
        }
        StringBuilder sb7 = new StringBuilder();
        if (str.equals("threadPool")) {
            str2 = "avgTaskJiffies";
        } else {
            str2 = "avg" + i.a(str) + "TaskJiffies";
        }
        sb7.append(str2);
        sb7.append(z16 ? "LongException" : "Exception");
        String string = sb7.toString();
        SparseArray sparseArray = s.f436821a;
        s.b(1, 5, strG, sb6.toString(), i16, i17, string, jLongValue, ((yg.f) d3Var2).f436365e, ((Long) ((yg.f) o2Var.f436475b).f436367g.f436542a).longValue(), "duringMin", jMax, ((yg.f) d3Var2).f436370j, "", ((yg.f) d3Var2).f436372l, ((yg.f) d3Var2).f436373m, ((yg.f) d3Var2).f436374n, "");
    }

    public static void d(xg.b bVar, boolean z16, long j16, long j17) {
        if (bVar.g() || bVar.f423238b <= Math.max(nh.d.f311208a, 0)) {
            return;
        }
        String strG = i.g();
        String str = z16 ? "wifi" : "mobile";
        int iC = bVar.c();
        int iD = bVar.d();
        m2.j("Matrix.battery.BatteryReporter", "#reportTrafficException", null);
        SparseArray sparseArray = s.f436821a;
        s.b(1, 5, strG, str, iC, iD, z16 ? "avgWifiException" : "avgRadioException", z16 ? j16 : j17, z16 ? "avgRadio" : "avgWifi", z16 ? j17 : j16, "duringMin", Math.max(1L, bVar.f423250n / 60000), bVar.f423245i, "", bVar.f423238b, bVar.f423241e, bVar.f423246j, "");
    }
}
