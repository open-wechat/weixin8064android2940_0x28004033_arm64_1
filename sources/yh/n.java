package yh;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dh.t0;
import dh.u1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import nh.g1;
import nh.v0;
import nh.w0;
import nh.y1;
import yg.c1;
import yg.c4;
import yg.f1;
import yg.g2;
import yg.k2;
import yg.n3;
import yg.o2;
import yg.s2;
import yg.t1;
import yg.t3;
import yg.w1;
import yg.w3;

/* loaded from: classes11.dex */
public class n {

    /* renamed from: a */
    public final String f436755a;

    public n(String str) {
        this.f436755a = str;
    }

    public void a(final c1 c1Var) {
        xg.b bVar;
        ActivityInfo activityInfo;
        if ("biz".equals(c1Var.f436327s) && (c1Var instanceof w0)) {
            String strZ = ((w0) c1Var).z();
            if ("ExplicitBg".equals(strZ) || "ExplicitBgPoll".equals(strZ) || "ExplicitFg".equals(strZ) || "ExcessiveCpu".equals(strZ)) {
                c1Var.q(new t0() { // from class: yh.n$$g
                    @Override // dh.t0
                    public final void accept(Object obj) {
                        final xg.b bVar2;
                        this.f436764a.getClass();
                        final c1 c1Var2 = c1Var;
                        w0 w0Var = (w0) c1Var2;
                        if (w0Var.P()) {
                            String strZ2 = w0Var.z();
                            if ("ExplicitBg".equals(strZ2) || "ExplicitBgPoll".equals(strZ2) || "ExcessiveCpu".equals(strZ2)) {
                                String str = c1Var2.f436327s;
                                List list = p.f436776a;
                                if (str.equals("biz") && (bVar2 = c1Var2.f436320l) != null) {
                                    ((w0) c1Var2).p(new t0() { // from class: yh.p$$n
                                        @Override // dh.t0
                                        public final void accept(Object obj2) {
                                            float f16;
                                            float fLongValue;
                                            float f17;
                                            float f18;
                                            c1 c1Var3;
                                            String str2;
                                            float f19;
                                            float f26;
                                            String str3;
                                            int i16;
                                            String str4;
                                            boolean z16;
                                            String str5;
                                            int i17;
                                            float f27;
                                            List list2 = (List) obj2;
                                            if (list2.isEmpty()) {
                                                return;
                                            }
                                            c1 c1Var4 = c1Var2;
                                            String strZ3 = ((w0) c1Var4).z();
                                            boolean zEquals = "ExcessiveCpu".equals(strZ3);
                                            xg.b bVar3 = bVar2;
                                            String str6 = "ExplicitBgPoll";
                                            String str7 = "Matrix.battery.BatteryReporter";
                                            if (zEquals) {
                                                if (bVar3.e() <= 15 || c1Var4.s() <= 2) {
                                                    m2.j("Matrix.battery.BatteryReporter", strZ3 + " skip, min=" + bVar3.e() + ", cpuLoad=" + c1Var4.s(), null);
                                                    return;
                                                }
                                            } else if ("ExplicitBg".equals(strZ3) || "ExplicitBgPoll".equals(strZ3)) {
                                                if (bVar3.f423250n < 300000) {
                                                    m2.j("Matrix.battery.BatteryReporter", strZ3 + " skip, duringMin=" + (bVar3.f423250n / 60000), null);
                                                    return;
                                                }
                                                if (c1Var4.s() < 85 && !list2.isEmpty()) {
                                                    if (bVar3.f423250n > 0) {
                                                        fLongValue = (((Long) ((JiffiesMonitorFeature$JiffiesSnapshot) ((o2) list2.get(0)).f436476c).f33974g.f436542a).longValue() * 10) / bVar3.f423250n;
                                                        f16 = 100.0f;
                                                    } else {
                                                        f16 = 100.0f;
                                                        fLongValue = 0.0f;
                                                    }
                                                    int i18 = (int) (fLongValue * f16);
                                                    if (i18 <= 50) {
                                                        m2.j("Matrix.battery.BatteryReporter", strZ3 + " skip, uidCpuLoad=" + c1Var4.s() + ", topPidCpuLoad=" + i18, null);
                                                        return;
                                                    }
                                                }
                                            } else if (c1Var4.s() < 85) {
                                                m2.j("Matrix.battery.BatteryReporter", strZ3 + " skip, cpuLoad=" + c1Var4.s(), null);
                                                return;
                                            }
                                            long jE = bVar3.e();
                                            int iC = bVar3.c();
                                            int iD = bVar3.d();
                                            int i19 = bVar3.f423246j;
                                            String str8 = (String) i.i(bVar3).f225778a;
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            linkedHashMap.put("work-id", Integer.valueOf(c1Var4.hashCode()));
                                            String str9 = "";
                                            int i26 = 0;
                                            String strH = "";
                                            String strH2 = strH;
                                            long jLongValue = 0;
                                            long jLongValue2 = 0;
                                            while (i26 < list2.size()) {
                                                o2 o2Var = (o2) list2.get(i26);
                                                JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot = (JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c;
                                                String str10 = jiffiesMonitorFeature$JiffiesSnapshot.f33973f;
                                                jLongValue += ((Long) jiffiesMonitorFeature$JiffiesSnapshot.f33974g.f436542a).longValue();
                                                StringBuilder sb6 = new StringBuilder("pid-");
                                                int i27 = i26 + 1;
                                                sb6.append(i27);
                                                List list3 = list2;
                                                String str11 = "-name";
                                                sb6.append("-name");
                                                String str12 = str9;
                                                linkedHashMap.put(sb6.toString(), i.h(str10));
                                                String str13 = "pid-" + i27 + "-cpuload";
                                                c1 c1Var5 = c1Var4;
                                                String str14 = strZ3;
                                                long j16 = bVar3.f423250n;
                                                String str15 = str6;
                                                if (j16 > 0) {
                                                    str2 = str7;
                                                    f26 = (r36 * 10) / j16;
                                                    f19 = 100.0f;
                                                } else {
                                                    str2 = str7;
                                                    f19 = 100.0f;
                                                    f26 = 0.0f;
                                                }
                                                linkedHashMap.put(str13, Integer.valueOf((int) (f26 * f19)));
                                                JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot2 = (JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c;
                                                if (jiffiesMonitorFeature$JiffiesSnapshot2.f33975h.f436550a.isEmpty()) {
                                                    str3 = strH;
                                                    i16 = i19;
                                                    str4 = str12;
                                                } else {
                                                    str4 = str12;
                                                    int i28 = 0;
                                                    while (i28 < jiffiesMonitorFeature$JiffiesSnapshot2.f33975h.f436550a.size()) {
                                                        if (i28 >= (i26 >= 1 ? 1 : 5)) {
                                                            break;
                                                        }
                                                        String str16 = ((JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot) jiffiesMonitorFeature$JiffiesSnapshot2.f33975h.f436550a.get(i28)).f33979c;
                                                        int i29 = ((JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot) jiffiesMonitorFeature$JiffiesSnapshot2.f33975h.f436550a.get(i28)).f33978b;
                                                        long jLongValue3 = ((Long) ((JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot) jiffiesMonitorFeature$JiffiesSnapshot2.f33975h.f436550a.get(i28)).f436542a).longValue();
                                                        if (i26 == 0 && i28 == 0) {
                                                            str4 = str16;
                                                        }
                                                        StringBuilder sb7 = new StringBuilder("pid-");
                                                        sb7.append(i27);
                                                        String str17 = str4;
                                                        sb7.append("-tid-");
                                                        int i36 = i28 + 1;
                                                        sb7.append(i36);
                                                        sb7.append(str11);
                                                        String str18 = str11;
                                                        int i37 = i19;
                                                        linkedHashMap.put(sb7.toString(), wi.e.h(str16, -1, true));
                                                        linkedHashMap.put("pid-" + i27 + "-tid-" + i36 + "-tid", Integer.valueOf(i29));
                                                        String str19 = "pid-" + i27 + "-tid-" + i36 + "-cpuload";
                                                        long j17 = bVar3.f423250n;
                                                        if (j17 > 0) {
                                                            str5 = strH;
                                                            i17 = i36;
                                                            f27 = (jLongValue3 * 10) / j17;
                                                        } else {
                                                            str5 = strH;
                                                            i17 = i36;
                                                            f27 = 0.0f;
                                                        }
                                                        linkedHashMap.put(str19, Integer.valueOf((int) (f27 * 100.0f)));
                                                        strH = str5;
                                                        str4 = str17;
                                                        str11 = str18;
                                                        i19 = i37;
                                                        i28 = i17;
                                                    }
                                                    str3 = strH;
                                                    i16 = i19;
                                                }
                                                if (i26 == 0) {
                                                    strH2 = i.h(str10);
                                                    strH = wi.e.h(str4, -1, true);
                                                    if (jiffiesMonitorFeature$JiffiesSnapshot2.f33975h.f436550a.isEmpty()) {
                                                        z16 = false;
                                                        jLongValue2 = 0;
                                                    } else {
                                                        List list4 = jiffiesMonitorFeature$JiffiesSnapshot2.f33975h.f436550a;
                                                        z16 = false;
                                                        jLongValue2 = ((Long) ((JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot) list4.get(0)).f436542a).longValue();
                                                    }
                                                } else {
                                                    z16 = false;
                                                    strH = str3;
                                                }
                                                i26 = i27;
                                                list2 = list3;
                                                str9 = str12;
                                                strZ3 = str14;
                                                c1Var4 = c1Var5;
                                                str7 = str2;
                                                str6 = str15;
                                                i19 = i16;
                                            }
                                            c1 c1Var6 = c1Var4;
                                            String str20 = strZ3;
                                            String str21 = strH;
                                            int i38 = i19;
                                            String str22 = str6;
                                            String str23 = str7;
                                            long j18 = bVar3.f423250n;
                                            if (j18 > 0) {
                                                f18 = (10 * jLongValue) / j18;
                                                f17 = 100.0f;
                                            } else {
                                                f17 = 100.0f;
                                                f18 = 0.0f;
                                            }
                                            linkedHashMap.put("pid-all-cpuLoad", Integer.valueOf((int) (f18 * f17)));
                                            if (str22.equals(str20)) {
                                                c1Var3 = c1Var6;
                                                linkedHashMap.put("poll-count", Integer.valueOf(c1Var3.f436317i.getInt("poll_count")));
                                            } else {
                                                c1Var3 = c1Var6;
                                            }
                                            String str24 = "avgJiffies" + i.c(c1Var3) + "Exception";
                                            m2.j(str23, "#reportExplicitBgJiffies: " + str24, null);
                                            s.b(1, 5, strH2, s.a(linkedHashMap), iC, iD, str24, jLongValue / jE, wi.e.h(str21, -1, true), jLongValue2 / jE, "duringMin", jE, str8, "", (long) bVar3.f423238b, (long) bVar3.f423241e, (long) i38, "");
                                        }
                                    });
                                }
                            }
                            if ("ExplicitBg".equals(strZ2) || "ExplicitBgPoll".equals(strZ2) || "ExplicitFg".equals(strZ2) || "ExcessiveCpu".equals(strZ2)) {
                                c1Var2.q(new n$$h(c1Var2));
                            }
                        }
                    }
                });
                return;
            }
        }
        if ("canary".equals(c1Var.f436327s) && !nl.k.f312557f.h() && (bVar = c1Var.f436320l) != null) {
            boolean zIsForeground = ProcessUIStartedStateOwner.INSTANCE.isForeground();
            String strG = i.g();
            String strA = com.tencent.matrix.lifecycle.supervisor.d0.f34247k.a();
            try {
                activityInfo = a3.f181960a.getPackageManager().getActivityInfo(new ComponentName(a3.f181960a, strA), 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
            String strH = activityInfo != null ? i.h(activityInfo.processName) : "";
            boolean z16 = !TextUtils.isEmpty(strH) && strH.equals(strG);
            if (!bVar.h() && !zIsForeground) {
                z16 = false;
            }
            if (!z16) {
                m2.s("Matrix.battery.listener", "maybe bg/fg changing in other proc: procFg=" + zIsForeground + ", statsFg=" + bVar.h() + ", ui=" + strA + "/" + strH + ", currProc=" + strG, null);
                if (strH.equals(strG) && nl.o.j(false, 1, null)) {
                    String[] strArr = new String[4];
                    strArr[0] = zIsForeground ? "1" : "0";
                    strArr[1] = bVar.h() ? "1" : "0";
                    strArr[2] = strA;
                    strArr[3] = strH;
                    zn.a.a(1, "battCanaryMissScope", null, null, strArr);
                    return;
                }
                return;
            }
        }
        final o2 o2VarT = c1Var.t(yg.k.class);
        String str = this.f436755a;
        if (o2VarT != null && str.equals("canary")) {
            c1Var.q(new t0() { // from class: yh.n$$m
                @Override // dh.t0
                public final void accept(Object obj) {
                    List list;
                    xg.b bVar2 = (xg.b) obj;
                    o2 o2Var = o2VarT;
                    if (o2Var.f436477d >= nh.d.c() && o2Var.b() && nl.o.c()) {
                        yg.k kVar = (yg.k) o2Var.f436476c;
                        if (((Integer) kVar.f436419d.f436542a).intValue() <= 0) {
                            return;
                        }
                        long jMax = Math.max(1L, o2Var.f436477d / 60000);
                        String strG2 = i.g();
                        StringBuilder sb6 = new StringBuilder();
                        int iIntValue = ((Integer) kVar.f436419d.f436542a).intValue();
                        int iIntValue2 = ((Integer) kVar.f436420e.f436542a).intValue();
                        List list2 = kVar.f436423h.f436550a;
                        String str2 = "";
                        if (!list2.isEmpty()) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator it = list2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                yg.i iVar = (yg.i) ((s2) it.next()).f436496a;
                                String str3 = TextUtils.isEmpty(iVar.f436410g) ? "default" : iVar.f436410g;
                                List arrayList = (List) linkedHashMap.get(str3);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    linkedHashMap.put(str3, arrayList);
                                }
                                arrayList.add(iVar);
                            }
                            int size = 0;
                            for (String str4 : linkedHashMap.keySet()) {
                                if (!str4.equals("default") && (list = (List) linkedHashMap.get(str4)) != null && list.size() > size && !str2.equals(str4)) {
                                    size = list.size();
                                    str2 = str4;
                                }
                            }
                        }
                        m2.j("Matrix.battery.BatteryReporter", "#statAlarmSnapshot, count = " + iIntValue, null);
                        SparseArray sparseArray = s.f436821a;
                        s.b(0, 5, strG2, sb6.toString(), bVar2.c(), bVar2.d(), "avgAlarm", ((long) iIntValue) / jMax, "traceCount", ((long) iIntValue2) / jMax, "duringMin", jMax, bVar2.f423245i, str2, (long) bVar2.f423238b, (long) bVar2.f423241e, (long) bVar2.f423246j, "");
                    }
                }
            });
        }
        final o2 o2VarT2 = c1Var.t(yg.z.class);
        if (o2VarT2 != null && str.equals("canary")) {
            c1Var.q(new t0() { // from class: yh.n$$k
                @Override // dh.t0
                public final void accept(Object obj) {
                    xg.b bVar2 = (xg.b) obj;
                    o2 o2Var = o2VarT2;
                    if (o2Var.f436477d >= nh.d.d() && o2Var.b()) {
                        m2.j("Matrix.battery.listener", "#onReportBlueTooth", null);
                        yg.z zVar = (yg.z) o2Var.f436476c;
                        long jIntValue = ((Integer) zVar.f436556d.f436542a).intValue();
                        int iIntValue = ((Integer) zVar.f436557e.f436542a).intValue();
                        int iIntValue2 = ((Integer) zVar.f436558f.f436542a).intValue();
                        String str2 = zVar.f436559g;
                        List list = p.f436776a;
                        if (jIntValue > 0 || iIntValue > 0 || iIntValue2 > 0) {
                            long jMax = Math.max(1L, o2Var.f436477d / 60000);
                            int iC = bVar2.c();
                            int iD = bVar2.d();
                            long j16 = jIntValue / jMax;
                            long j17 = iIntValue / jMax;
                            long j18 = iIntValue2 / jMax;
                            if (j16 > 10 || j17 > 10 || j18 > 10) {
                                String strG2 = i.g();
                                String strValueOf = String.valueOf(j16);
                                String str3 = bVar2.f423245i;
                                String strC = j.c(str2, true);
                                if (!TextUtils.isEmpty(bVar2.f423247k) && ("background".equals(bVar2.f423245i) || "bg".equals(bVar2.f423245i))) {
                                    str3 = "bg-" + bVar2.f423247k;
                                }
                                String str4 = str3;
                                m2.j("Matrix.battery.BatteryReporter", "#reportBlueToothException", null);
                                SparseArray sparseArray = s.f436821a;
                                s.b(1, 5, strG2, strValueOf, iC, iD, "avgBlueToothErr", j18, "discCount", j17, "duringMin", jMax, str4, str2, bVar2.f423238b, bVar2.f423241e, bVar2.f423246j, strC);
                            }
                        }
                    }
                }
            });
        }
        c1Var.t(w1.class);
        c1Var.t(f1.class);
        final o2 o2VarT3 = c1Var.t(JiffiesMonitorFeature$JiffiesSnapshot.class);
        if (o2VarT3 != null) {
            c1Var.q(new t0() { // from class: yh.n$$d
                /* JADX WARN: Removed duplicated region for block: B:52:0x0112  */
                /* JADX WARN: Removed duplicated region for block: B:56:0x0131  */
                /* JADX WARN: Removed duplicated region for block: B:71:0x015e  */
                /* JADX WARN: Removed duplicated region for block: B:90:0x01a1  */
                @Override // dh.t0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void accept(java.lang.Object r50) {
                    /*
                        Method dump skipped, instructions count: 965
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: yh.n$$d.accept(java.lang.Object):void");
                }
            });
        }
        final o2 o2VarT4 = c1Var.t(t1.class);
        if (o2VarT4 != null && str.equals("canary")) {
            c1Var.q(new t0() { // from class: yh.n$$j
                @Override // dh.t0
                public final void accept(Object obj) {
                    xg.b bVar2 = (xg.b) obj;
                    this.f436768a.getClass();
                    o2 o2Var = o2VarT4;
                    if (o2Var.f436477d >= nh.d.c() && o2Var.b()) {
                        m2.j("Matrix.battery.listener", "#onReportTemperature", null);
                        long jMax = Math.max(1L, o2Var.f436477d / 60000);
                        int iIntValue = ((Integer) ((t1) o2Var.f436476c).f436498d.f436542a).intValue();
                        int iIntValue2 = ((Integer) ((t1) o2Var.f436475b).f436498d.f436542a).intValue();
                        ((w0) c1Var).z();
                        if (nl.o.c() && iIntValue > 0) {
                            String strG2 = i.g();
                            m2.j("Matrix.battery.BatteryReporter", "#statTemperature, curr = " + iIntValue2, null);
                            SparseArray sparseArray = s.f436821a;
                            s.b(0, 5, strG2, "", bVar2.c(), bVar2.d(), "diffBatTemp", (long) iIntValue, "currBatTemp", (long) iIntValue2, "duringMin", jMax, bVar2.f423245i, "", (long) bVar2.f423238b, (long) bVar2.f423241e, (long) bVar2.f423246j, "");
                        }
                    }
                }
            });
        }
        final o2 o2VarT5 = c1Var.t(t3.class);
        if (o2VarT5 != null && str.equals("canary")) {
            c1Var.q(new t0() { // from class: yh.n$$c
                @Override // dh.t0
                public final void accept(Object obj) {
                    String str2;
                    long j16;
                    xg.b bVar2 = (xg.b) obj;
                    o2 o2Var = o2VarT5;
                    if (o2Var.f436477d >= nh.d.c() && o2Var.b() && nl.o.c()) {
                        t3 t3Var = (t3) o2Var.f436476c;
                        if (((Integer) t3Var.f436502g.f436542a).intValue() > 0 || ((Integer) t3Var.f436500e.f436542a).intValue() > 0) {
                            int iIntValue = ((Integer) t3Var.f436502g.f436542a).intValue();
                            long jIntValue = ((Integer) t3Var.f436503h.f436542a).intValue();
                            if (((Integer) t3Var.f436500e.f436542a).intValue() > 0) {
                                iIntValue = ((Integer) t3Var.f436500e.f436542a).intValue();
                                jIntValue = ((Long) t3Var.f436499d.f436542a).longValue();
                                str2 = "lockTime";
                            } else {
                                str2 = "rlsCount";
                            }
                            String str3 = str2;
                            long jMax = Math.max(1L, o2Var.f436477d / 60000);
                            String strG2 = i.g();
                            StringBuilder sb6 = new StringBuilder();
                            long j17 = iIntValue / jMax;
                            if (j17 <= 1) {
                                return;
                            }
                            String str4 = "";
                            if (!t3Var.f436501f.f436550a.isEmpty()) {
                                int i16 = 0;
                                while (i16 < Math.min(3, t3Var.f436501f.f436550a.size())) {
                                    w3 w3Var = (w3) ((s2) t3Var.f436501f.f436550a.get(i16)).f436496a;
                                    if (w3Var != null) {
                                        j16 = jIntValue;
                                        if (!(w3Var.f436534f >= w3Var.f436533e)) {
                                            sb6.append(w3Var.f436531c);
                                            sb6.append("-");
                                            sb6.append(w3Var.f436530b);
                                            sb6.append(w3Var.a());
                                            sb6.append("|");
                                            String str5 = w3Var.f436532d;
                                            if (!TextUtils.isEmpty(str5) && TextUtils.isEmpty(str4)) {
                                                str4 = str5;
                                            }
                                        }
                                    } else {
                                        j16 = jIntValue;
                                    }
                                    i16++;
                                    jIntValue = j16;
                                }
                            }
                            StringBuilder sb7 = new StringBuilder("#statWakeLocks, avgCount = ");
                            sb7.append(j17);
                            sb7.append(", avgDgt2 = ");
                            long j18 = jIntValue / jMax;
                            sb7.append(j18);
                            m2.j("Matrix.battery.BatteryReporter", sb7.toString(), null);
                            SparseArray sparseArray = s.f436821a;
                            s.c(false, 0, 5, strG2, sb6.toString(), bVar2.c(), bVar2.d(), "avgWakeLocks", j17, str3, j18, "duringMin", jMax, bVar2.f423245i, str4, bVar2.f423238b, bVar2.f423241e, bVar2.f423246j, "");
                        }
                    }
                }
            });
        }
        final o2 o2VarT6 = c1Var.t(c4.class);
        if (o2VarT6 != null && str.equals("canary")) {
            c1Var.q(new t0() { // from class: yh.n$$l
                @Override // dh.t0
                public final void accept(Object obj) {
                    xg.b bVar2 = (xg.b) obj;
                    o2 o2Var = o2VarT6;
                    if (o2Var.f436477d >= nh.d.d() && o2Var.b()) {
                        m2.j("Matrix.battery.listener", "#onReportWifi", null);
                        c4 c4Var = (c4) o2Var.f436476c;
                        int iIntValue = ((Integer) c4Var.f436344d.f436542a).intValue();
                        int iIntValue2 = ((Integer) c4Var.f436345e.f436542a).intValue();
                        String str2 = c4Var.f436346f;
                        List list = p.f436776a;
                        if (iIntValue > 0 || iIntValue2 > 0) {
                            long jMax = Math.max(1L, o2Var.f436477d / 60000);
                            int iC = bVar2.c();
                            int iD = bVar2.d();
                            long j16 = iIntValue / jMax;
                            long j17 = iIntValue2 / jMax;
                            if (j16 > 10 || j17 > 10) {
                                String strG2 = i.g();
                                String str3 = bVar2.f423245i;
                                String strC = j.c(str2, true);
                                if (!TextUtils.isEmpty(bVar2.f423247k) && ("background".equals(bVar2.f423245i) || "bg".equals(bVar2.f423245i))) {
                                    str3 = "bg-" + bVar2.f423247k;
                                }
                                String str4 = str3;
                                m2.j("Matrix.battery.BatteryReporter", "#reportWifiException", null);
                                SparseArray sparseArray = s.f436821a;
                                s.b(1, 5, strG2, "", iC, iD, "avgWifiErr", j16, "queryCount", j17, "duringMin", jMax, str4, str2, bVar2.f423238b, bVar2.f423241e, bVar2.f423246j, strC);
                            }
                        }
                    }
                }
            });
        }
        final o2 o2VarT7 = c1Var.t(k2.class);
        if (o2VarT7 != null && str.equals("canary")) {
            c1Var.q(new t0() { // from class: yh.n$$i
                @Override // dh.t0
                public final void accept(Object obj) {
                    xg.b bVar2 = (xg.b) obj;
                    o2 o2Var = o2VarT7;
                    if (o2Var.f436477d >= nh.d.d() && o2Var.b()) {
                        m2.j("Matrix.battery.listener", "#onReportLocation", null);
                        k2 k2Var = (k2) o2Var.f436476c;
                        int iIntValue = ((Integer) k2Var.f436426d.f436542a).intValue();
                        String str2 = k2Var.f436427e;
                        List list = p.f436776a;
                        if (iIntValue <= 0) {
                            return;
                        }
                        long jMax = Math.max(1L, o2Var.f436477d / 60000);
                        int iC = bVar2.c();
                        int iD = bVar2.d();
                        long j16 = iIntValue / jMax;
                        if (j16 <= 10) {
                            return;
                        }
                        String strG2 = i.g();
                        String str3 = bVar2.f423245i;
                        String strC = j.c(str2, true);
                        if (!TextUtils.isEmpty(bVar2.f423247k) && ("background".equals(bVar2.f423245i) || "bg".equals(bVar2.f423245i))) {
                            str3 = "bg-" + bVar2.f423247k;
                        }
                        String str4 = str3;
                        m2.j("Matrix.battery.BatteryReporter", "#reportLocationException", null);
                        SparseArray sparseArray = s.f436821a;
                        s.b(1, 5, strG2, "", iC, iD, "avgLocationErr", j16, "", 0L, "duringMin", jMax, str4, str2, bVar2.f423238b, bVar2.f423241e, bVar2.f423246j, strC);
                    }
                }
            });
        }
        final o2 o2VarT8 = c1Var.t(nh.j.class);
        if (o2VarT8 != null && str.equals("canary")) {
            c1Var.q(new t0() { // from class: yh.n$$f
                @Override // dh.t0
                public final void accept(Object obj) {
                    xg.b bVar2 = (xg.b) obj;
                    o2 o2Var = o2VarT8;
                    ql3.f.INSTANCE.idkeyStat(1013L, 200L, ((Integer) ((nh.j) o2Var.f436476c).f311276e.f436542a).intValue(), false);
                    long jD = nh.d.d();
                    long j16 = o2Var.f436477d;
                    if (j16 < jD || !nl.o.c()) {
                        return;
                    }
                    nh.j jVar = (nh.j) o2Var.f436476c;
                    if (((Integer) jVar.f311276e.f436542a).intValue() <= 0) {
                        return;
                    }
                    long jMax = Math.max(1L, j16 / 60000);
                    String strG2 = i.g();
                    int iIntValue = ((Integer) jVar.f311276e.f436542a).intValue();
                    m2.j("Matrix.battery.BatteryReporter", "#statAlarm, count = " + iIntValue, null);
                    SparseArray sparseArray = s.f436821a;
                    long j17 = (long) iIntValue;
                    s.b(0, 5, strG2, "", bVar2.c(), bVar2.d(), "avgAlarmOld", j17 / jMax, "ttlAlarm", j17, "duringMin", jMax, bVar2.f423245i, "", bVar2.f423238b, bVar2.f423241e, bVar2.f423246j, "");
                }
            });
        }
        final o2 o2VarT9 = c1Var.t(n3.class);
        if (o2VarT9 != null && str.equals("canary")) {
            c1Var.q(new t0() { // from class: yh.n$$a
                @Override // dh.t0
                public final void accept(Object obj) {
                    xg.b bVar2 = (xg.b) obj;
                    m2.j("Matrix.battery.listener", "#onReportTraffics", null);
                    if (bVar2.f423249m) {
                        o2 o2Var = o2VarT9;
                        if (o2Var.f436477d >= nh.d.d()) {
                            long jMax = Math.max(1L, o2Var.f436477d / 60000);
                            n3 n3Var = (n3) o2Var.f436476c;
                            long jLongValue = ((Long) n3Var.f436460d.f436542a).longValue() / jMax;
                            long jLongValue2 = ((Long) n3Var.f436461e.f436542a).longValue() / jMax;
                            long j16 = jLongValue + jLongValue2;
                            long jLongValue3 = (((Long) n3Var.f436465i.f436542a).longValue() / jMax) + (((Long) n3Var.f436464h.f436542a).longValue() / jMax);
                            if (j16 >= Math.max(nh.d.f311219l, 1048576L)) {
                                p.d(bVar2, true, j16, jLongValue3);
                            }
                            if (jLongValue3 >= Math.max(nh.d.f311219l, 1048576L)) {
                                p.d(bVar2, false, j16, jLongValue3);
                            }
                        }
                    }
                }
            });
        }
        if (c1Var.t(bh.g.class) != null) {
            c1Var.q(new n$$h(c1Var));
        }
        final o2 o2Var = (o2) ((HashMap) c1Var.f436311c).get(g2.class);
        if (o2Var != null && str.equals("internal")) {
            c1Var.q(new t0() { // from class: yh.n$$n
                @Override // dh.t0
                public final void accept(Object obj) {
                    xg.f0 f0Var;
                    final xg.b bVar2 = (xg.b) obj;
                    final o2 o2Var2 = o2Var;
                    if (o2Var2.f436477d >= nh.d.d() && o2Var2.b()) {
                        m2.j("Matrix.battery.listener", "#onReportInternalJiffies", null);
                        if (((Long) ((yg.f) o2Var2.f436476c).f436367g.f436542a).longValue() / Math.max(1L, o2Var2.f436477d / 60000) > 20000 && (f0Var = c1Var.f436319k) != null) {
                            f0Var.f423266f.post(new Runnable() { // from class: yh.n$$e
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str2;
                                    ThreadLocal threadLocal = u1.f211452a;
                                    dh.t1 t1VarE = u1.e(Process.myPid(), Process.myTid());
                                    String strA2 = dh.m.a("/proc/" + Process.myPid() + "/task/" + Process.myTid() + "/stat");
                                    if (t1VarE == null) {
                                        str2 = "null";
                                    } else {
                                        str2 = t1VarE.a() + ":" + strA2;
                                    }
                                    p.a(bVar2, o2Var2, str2);
                                }
                            });
                        }
                        p.a(bVar2, o2Var2, "");
                    }
                }
            });
        }
        if (c1Var instanceof w0) {
            w0 w0Var = (w0) c1Var;
            List list = (List) ((HashMap) w0Var.f436315g).get(y1.class);
            if (list != null) {
                b("threadPool", c1Var, list);
            }
            Map map = w0Var.f436315g;
            List list2 = (List) ((HashMap) map).get(g1.class);
            if (list2 != null) {
                b("handler", c1Var, list2);
            }
            List list3 = (List) ((HashMap) map).get(v0.class);
            if (list3 != null) {
                b("ipc", c1Var, list3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.String r44, yg.c1 r45, java.util.List r46) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yh.n.b(java.lang.String, yg.c1, java.util.List):void");
    }
}
