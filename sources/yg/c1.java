package yg;

import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import com.tencent.matrix.batterycanary.monitor.feature.CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$UidJiffiesSnapshot;
import com.tencent.mm.feature.performance.c2$$d;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class c1 {

    /* renamed from: k */
    public final xg.f0 f436319k;

    /* renamed from: l */
    public xg.b f436320l;

    /* renamed from: n */
    public xg.g0 f436322n;

    /* renamed from: o */
    public x0 f436323o;

    /* renamed from: p */
    public w0 f436324p;

    /* renamed from: q */
    public dh.s0 f436325q;

    /* renamed from: s */
    public final String f436327s;

    /* renamed from: a */
    public final List f436309a = new ArrayList();

    /* renamed from: b */
    public final Map f436310b = new HashMap();

    /* renamed from: c */
    public final Map f436311c = new HashMap();

    /* renamed from: d */
    public final Map f436312d = new HashMap();

    /* renamed from: e */
    public final Map f436313e = new HashMap();

    /* renamed from: f */
    public final Map f436314f = new HashMap();

    /* renamed from: g */
    public final Map f436315g = new HashMap();

    /* renamed from: h */
    public final Map f436316h = new HashMap();

    /* renamed from: i */
    public final Bundle f436317i = new Bundle();

    /* renamed from: j */
    public final Map f436318j = new HashMap();

    /* renamed from: m */
    public boolean f436321m = true;

    /* renamed from: r */
    public long f436326r = SystemClock.uptimeMillis();

    /* renamed from: t */
    public boolean f436328t = false;

    public c1(xg.f0 f0Var, String str) {
        this.f436319k = f0Var;
        this.f436327s = str;
    }

    public static long f(long j16, long j17) {
        if (j17 > 0) {
            return (long) (j16 / (j17 / 60000.0f));
        }
        throw new IllegalArgumentException("Illegal millis: " + j17);
    }

    public int A() {
        int iS = s();
        if (iS == -1) {
            vi.j.f("Matrix.battery.CompositeMonitors", "cpu is invalid", new Object[0]);
            return -1;
        }
        b3 b3VarB = B(w1.class);
        if (b3VarB == null) {
            vi.j.f("Matrix.battery.CompositeMonitors", "cpufreq is null", new Object[0]);
            return -1;
        }
        ArrayList arrayList = (ArrayList) dh.m.q();
        if (arrayList.size() != dh.m.o()) {
            vi.j.f("Matrix.battery.CompositeMonitors", "cpuCore is invalid: " + arrayList.size() + " vs " + dh.m.o(), new Object[0]);
        }
        Iterator it = arrayList.iterator();
        long j16 = 0;
        while (it.hasNext()) {
            int i16 = 0;
            for (int i17 : (int[]) it.next()) {
                if (i17 > i16) {
                    i16 = i17;
                }
            }
            j16 += i16;
        }
        if (j16 <= 0) {
            vi.j.f("Matrix.battery.CompositeMonitors", "cpufreq sum is invalid: " + j16, new Object[0]);
            return -1;
        }
        double d16 = j16;
        if (b3VarB.f436306h >= d16) {
            vi.j.f("Matrix.battery.CompositeMonitors", "NorCpuLoad err: sampling = " + b3VarB, new Object[0]);
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                vi.j.f("Matrix.battery.CompositeMonitors", "NorCpuLoad err: freqs = " + Arrays.toString((int[]) it5.next()), new Object[0]);
            }
        }
        return (int) ((iS * b3VarB.f436306h) / d16);
    }

    public b3 B(Class cls) {
        return (b3) ((HashMap) this.f436314f).get(cls);
    }

    public void C(Class cls, dh.t0 t0Var) {
        b3 b3VarB = B(cls);
        if (b3VarB != null) {
            t0Var.accept(b3VarB);
        }
    }

    public List D(Class cls) {
        List list = (List) ((HashMap) this.f436315g).get(cls);
        return list == null ? Collections.emptyList() : list;
    }

    public boolean E() {
        boolean z16;
        synchronized (this) {
            z16 = this.f436328t;
        }
        return z16;
    }

    public c1 F(Class cls) {
        List list = this.f436309a;
        if (!((ArrayList) list).contains(cls)) {
            ((ArrayList) list).add(cls);
        }
        return this;
    }

    public c1 G() {
        F(JiffiesMonitorFeature$JiffiesSnapshot.class);
        F(k.class);
        F(t3.class);
        F(f1.class);
        F(v.class);
        F(w1.class);
        F(t1.class);
        F(n3.class);
        F(z.class);
        F(c4.class);
        F(k2.class);
        return this;
    }

    public c1 H(Class cls, long j16) {
        ((HashMap) this.f436312d).put(cls, Long.valueOf(j16));
        return this;
    }

    public void I() {
        synchronized (this) {
            vi.j.c("Matrix.battery.CompositeMonitors", hashCode() + " #start: " + this.f436327s, new Object[0]);
            this.f436328t = true;
            this.f436320l = null;
            if (this.f436321m && wg.t.o()) {
                xg.g0 g0Var = new xg.g0();
                this.f436322n = g0Var;
                g0Var.i();
            }
            this.f436326r = SystemClock.uptimeMillis();
            g();
            j();
            dh.s0 s0Var = this.f436325q;
            if (s0Var != null && s0Var.k()) {
                throw new IllegalStateException("Leaked CallStackSampler?");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5 */
    public d3 J(Class cls) {
        bh.h hVar;
        String string;
        String string2;
        f1 f1VarA;
        dh.u0 u0Var;
        CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat cpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat;
        xg.f0 f0Var;
        com.tencent.matrix.batterycanary.monitor.feature.c cVar;
        xg.f0 f0Var2;
        w1 w1VarL;
        boolean z16 = false;
        k kVar = null;
        if (cls == k.class) {
            m mVar = (m) w(m.class);
            if (mVar != null) {
                l lVar = mVar.f436441c;
                lVar.getClass();
                kVar = new k();
                synchronized (lVar.f436428a) {
                    kVar.f436419d = x2.b(Integer.valueOf(lVar.f436429b));
                    kVar.f436420e = x2.b(Integer.valueOf(lVar.f436430c));
                    kVar.f436421f = x2.b(0);
                    kVar.f436422g = x2.b(0);
                    kVar.f436423h = y2.b();
                }
            }
            return kVar;
        }
        if (cls == z.class) {
            b0 b0Var = (b0) w(b0.class);
            if (b0Var == null) {
                return null;
            }
            a0 a0Var = b0Var.f436297b;
            a0Var.getClass();
            z zVar = new z();
            zVar.f436556d = x2.b(Integer.valueOf(a0Var.f436285a));
            zVar.f436557e = x2.b(Integer.valueOf(a0Var.f436286b));
            zVar.f436558f = x2.b(Integer.valueOf(a0Var.f436287c));
            zVar.f436559g = a0Var.f436288d;
            return zVar;
        }
        if (cls == w1.class) {
            d2 d2Var = (d2) w(d2.class);
            if (d2Var == null) {
                return null;
            }
            try {
                w1VarL = d2Var.l(dh.m.p());
            } catch (Throwable th6) {
                vi.j.d("Matrix.battery.DeviceStatusMonitorFeature", th6, "#currentCpuFreq error", new Object[0]);
                w1VarL = d2Var.l(new int[0]);
            }
            return w1VarL;
        }
        if (cls == t1.class) {
            d2 d2Var2 = (d2) w(d2.class);
            if (d2Var2 == null || (f0Var2 = this.f436319k) == null) {
                return null;
            }
            return d2Var2.k(f0Var2.d());
        }
        if (cls == JiffiesMonitorFeature$JiffiesSnapshot.class) {
            com.tencent.matrix.batterycanary.monitor.feature.c cVar2 = (com.tencent.matrix.batterycanary.monitor.feature.c) w(com.tencent.matrix.batterycanary.monitor.feature.c.class);
            if (cVar2 != null) {
                return cVar2.k(true);
            }
            return null;
        }
        if (cls == JiffiesMonitorFeature$UidJiffiesSnapshot.class && (cVar = (com.tencent.matrix.batterycanary.monitor.feature.c) w(com.tencent.matrix.batterycanary.monitor.feature.c.class)) != null) {
            return cVar.l();
        }
        if (cls == k2.class) {
            m2 m2Var = (m2) w(m2.class);
            if (m2Var == null) {
                return null;
            }
            l2 l2Var = m2Var.f436450b;
            l2Var.getClass();
            k2 k2Var = new k2();
            k2Var.f436426d = x2.b(Integer.valueOf(l2Var.f436434a));
            k2Var.f436427e = l2Var.f436435b;
            return k2Var;
        }
        if (cls == n3.class) {
            o3 o3Var = (o3) w(o3.class);
            if (o3Var == null || (f0Var = this.f436319k) == null) {
                return null;
            }
            return o3Var.k(f0Var.d());
        }
        if (cls == t3.class) {
            z3 z3Var = (z3) w(z3.class);
            if (z3Var == null) {
                return null;
            }
            y3 y3Var = z3Var.f436566d;
            y3Var.getClass();
            t3 t3Var = new t3();
            t3Var.f436499d = x2.b(Long.valueOf(y3Var.f436553c));
            t3Var.f436500e = x2.b(Integer.valueOf(y3Var.f436552b));
            t3Var.f436501f = y2.b();
            t3Var.f436502g = x2.b(Integer.valueOf(y3Var.f436554d));
            t3Var.f436503h = x2.b(Integer.valueOf(y3Var.f436555e));
            return t3Var;
        }
        if (cls == c4.class) {
            e4 e4Var = (e4) w(e4.class);
            if (e4Var == null) {
                return null;
            }
            d4 d4Var = e4Var.f436362b;
            d4Var.getClass();
            c4 c4Var = new c4();
            c4Var.f436344d = x2.b(Integer.valueOf(d4Var.f436356a));
            c4Var.f436345e = x2.b(Integer.valueOf(d4Var.f436357b));
            c4Var.f436346f = d4Var.f436358c;
            return c4Var;
        }
        if (cls == f1.class) {
            k1 k1Var = (k1) w(k1.class);
            if (k1Var == null || !k1Var.y()) {
                return null;
            }
            return k1Var.w();
        }
        if (cls == j1.class) {
            k1 k1Var2 = (k1) w(k1.class);
            if (k1Var2 == null || !k1Var2.y()) {
                return null;
            }
            j1 j1Var = new j1();
            try {
                ArrayList arrayList = (ArrayList) zg.c.n(k1Var2.f436284a.d());
                j1Var.f436414d = new ArrayList(arrayList.size());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    f4.d dVar = (f4.d) it.next();
                    int iIntValue = ((Integer) dVar.f225778a).intValue();
                    String strValueOf = String.valueOf(dVar.f225779b);
                    if (iIntValue == Process.myPid()) {
                        f1VarA = k1Var2.w();
                    } else {
                        f1 f1VarX = dh.u1.a(iIntValue) ? k1Var2.x(iIntValue) : null;
                        f1VarA = (f1VarX == null || f1VarX.f436355c || (u0Var = k1Var2.f436284a.f423264d.C) == null || (cpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat = (CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat) ((c2$$d) u0Var).apply(dVar)) == null) ? f1VarX : i1.a(cpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat);
                    }
                    if (f1VarA != null) {
                        f1VarA.f436377f = iIntValue;
                        f1VarA.f436378g = ah.o.c(strValueOf);
                        j1Var.f436414d.add(f1VarA);
                    }
                }
            } catch (Exception e16) {
                vi.j.f("Matrix.battery.CpuStatFeature", "get curr UidCpuStatSnapshot failed: " + e16.getMessage(), new Object[0]);
                j1Var.f436355c = false;
            }
            return j1Var;
        }
        if (cls != n1.class) {
            if (cls == v.class) {
                w wVar = (w) w(w.class);
                if (wVar != null) {
                    return wVar.k(0L);
                }
                return null;
            }
            if (cls != bh.g.class || (hVar = (bh.h) w(bh.h.class)) == null) {
                return null;
            }
            return hVar.k();
        }
        n1 n1Var = new n1(null);
        int iO = dh.m.o();
        ArrayList arrayList2 = new ArrayList();
        int i16 = 0;
        while (i16 < iO) {
            HashMap map = new HashMap();
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/cpu" + i16 + "/cpuidle").listFiles();
            if (fileArrListFiles != null) {
                int length = fileArrListFiles.length;
                for (?? r122 = z16; r122 < length; r122++) {
                    File it5 = fileArrListFiles[r122];
                    kotlin.jvm.internal.o.f(it5, "it");
                    String name = it5.getName();
                    kotlin.jvm.internal.o.f(name, "it.name");
                    if (wk5.i0.w(name, "state", z16)) {
                        String strA = dh.m.a(new File(it5, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME).getAbsolutePath());
                        if (strA == null || (string = wk5.n0.q0(strA).toString()) == null) {
                            string = "";
                        }
                        if (string.length() > 0 ? true : z16) {
                            String strA2 = dh.m.a(new File(it5, "time").getAbsolutePath());
                            map.put(string, Long.valueOf(((strA2 == null || (string2 = wk5.n0.q0(strA2).toString()) == null) ? 0L : Long.parseLong(string2)) / 1000));
                        }
                    }
                    z16 = false;
                }
            }
            arrayList2.add(map);
            i16++;
            z16 = false;
        }
        n1Var.b().addAll(arrayList2);
        return n1Var;
    }

    public c3 K(Class cls) {
        bh.h hVar;
        Long l16;
        Map map = this.f436313e;
        xg.f0 f0Var = this.f436319k;
        if (cls == w1.class) {
            d2 d2Var = (d2) w(d2.class);
            if (d2Var == null || f0Var == null) {
                return null;
            }
            k1 k1Var = (k1) w(k1.class);
            if (k1Var != null && k1Var.y()) {
                this.f436323o = new x0(dh.m.q());
            }
            c3 c3Var = new c3("cpufreq", f0Var.f423266f, new p0(this, k1Var, d2Var));
            ((HashMap) map).put(cls, c3Var);
            return c3Var;
        }
        if (cls == t1.class) {
            d2 d2Var2 = (d2) w(d2.class);
            if (d2Var2 == null || f0Var == null) {
                return null;
            }
            c3 c3Var2 = new c3("batt-temp", f0Var.f423266f, new q0(this, d2Var2));
            ((HashMap) map).put(cls, c3Var2);
            return c3Var2;
        }
        if (cls == c2.class) {
            d2 d2Var3 = (d2) w(d2.class);
            if (Build.VERSION.SDK_INT < 29 || d2Var3 == null || f0Var == null) {
                return null;
            }
            c3 c3Var3 = new c3("thermal-stat", f0Var.f423266f, new r0(this));
            ((HashMap) map).put(cls, c3Var3);
            return c3Var3;
        }
        if (cls == b2.class) {
            d2 d2Var4 = (d2) w(d2.class);
            if (Build.VERSION.SDK_INT < 30 || d2Var4 == null || f0Var == null || (l16 = (Long) ((HashMap) this.f436312d).get(cls)) == null || l16.longValue() < 1000) {
                return null;
            }
            c3 c3Var4 = new c3("thermal-headroom", f0Var.f423266f, new s0(this, l16));
            ((HashMap) map).put(cls, c3Var4);
            return c3Var4;
        }
        if (cls == u1.class) {
            if (((d2) w(d2.class)) == null || f0Var == null) {
                return null;
            }
            c3 c3Var5 = new c3("batt-watt", f0Var.f423266f, new t0(this));
            ((HashMap) map).put(cls, c3Var5);
            return c3Var5;
        }
        if (cls == f1.class) {
            k1 k1Var2 = (k1) w(k1.class);
            if (k1Var2 == null || !k1Var2.y() || f0Var == null) {
                return null;
            }
            c3 c3Var6 = new c3("cpu-stat", f0Var.f423266f, new u0(this, k1Var2));
            ((HashMap) map).put(cls, c3Var6);
            return c3Var6;
        }
        if (cls == JiffiesMonitorFeature$UidJiffiesSnapshot.class) {
            com.tencent.matrix.batterycanary.monitor.feature.c cVar = (com.tencent.matrix.batterycanary.monitor.feature.c) w(com.tencent.matrix.batterycanary.monitor.feature.c.class);
            if (cVar == null || f0Var == null) {
                return null;
            }
            c3 c3Var7 = new c3("uid-jiffies", f0Var.f423266f, new com.tencent.matrix.batterycanary.monitor.feature.b(this, cVar));
            ((HashMap) map).put(cls, c3Var7);
            return c3Var7;
        }
        if (cls == n3.class) {
            o3 o3Var = (o3) w(o3.class);
            if (o3Var == null || f0Var == null) {
                return null;
            }
            c3 c3Var8 = new c3("traffic", f0Var.f423266f, new v0(this, o3Var));
            ((HashMap) map).put(cls, c3Var8);
            return c3Var8;
        }
        if (cls == l3.class) {
            o3 o3Var2 = (o3) w(o3.class);
            if (o3Var2 == null || f0Var == null) {
                return null;
            }
            this.f436324p = new w0();
            c3 c3Var9 = new c3("trafficBps", f0Var.f423266f, new c0(this, o3Var2));
            ((HashMap) map).put(cls, c3Var9);
            return c3Var9;
        }
        if (cls == r1.class) {
            if (((d2) w(d2.class)) == null || f0Var == null) {
                return null;
            }
            c3 c3Var10 = new c3("batt-curr", f0Var.f423266f, new d0(this));
            ((HashMap) map).put(cls, c3Var10);
            return c3Var10;
        }
        if (cls != bh.g.class || (hVar = (bh.h) w(bh.h.class)) == null || f0Var == null) {
            return null;
        }
        c3 c3Var11 = new c3("health-stats", f0Var.f423266f, new e0(this, hVar));
        ((HashMap) map).put(cls, c3Var11);
        return c3Var11;
    }

    public void a() {
        synchronized (this) {
            vi.j.c("Matrix.battery.CompositeMonitors", hashCode() + " #cancel: " + this.f436327s, new Object[0]);
            this.f436328t = false;
            i();
        }
    }

    public void b() {
        synchronized (this) {
            vi.j.c("Matrix.battery.CompositeMonitors", hashCode() + " #clear: " + this.f436327s, new Object[0]);
            ((HashMap) this.f436310b).clear();
            ((HashMap) this.f436311c).clear();
            ((HashMap) this.f436313e).clear();
            ((HashMap) this.f436314f).clear();
            ((HashMap) this.f436315g).clear();
            ((HashMap) this.f436316h).clear();
            this.f436317i.clear();
            ((HashMap) this.f436318j).clear();
            this.f436323o = null;
            this.f436324p = null;
            dh.s0 s0Var = this.f436325q;
            if (s0Var != null) {
                if (s0Var.k()) {
                    this.f436325q.m();
                }
                this.f436325q.a();
            }
            this.f436325q = null;
        }
    }

    public void c() {
        xg.b bVar;
        dh.s0 s0Var = this.f436325q;
        if (s0Var != null) {
            synchronized (((oh5.n) s0Var.f211441f).getValue()) {
                if (this.f436325q.k()) {
                    this.f436325q.m();
                }
            }
            Map mapG = this.f436325q.g();
            vi.j.c("Matrix.battery.CompositeMonitors", "callstacks sampling size: " + mapG.size(), new Object[0]);
            if (!mapG.isEmpty()) {
                dh.s0 s0Var2 = this.f436325q;
                s0Var2.getClass();
                dh.f.a("Matrix.battery.CompositeMonitors", "CallStack", "Thread WatchDog dump callstacks sampling:\n".concat(dh.s0.e(s0Var2, null, 0.0f, false, 7, null)), 0, 8, null);
                for (Map.Entry entry : mapG.entrySet()) {
                    Integer num = (Integer) entry.getKey();
                    String strJ = this.f436325q.j(num.intValue(), true);
                    if (strJ == null) {
                        List list = (List) entry.getValue();
                        if (!list.isEmpty()) {
                            strJ = (String) ((oh5.o) list.get(list.size() - 1)).f319917f;
                        }
                    }
                    if (strJ != null) {
                        ((HashMap) this.f436318j).put(String.valueOf(num), strJ);
                    }
                }
                return;
            }
        }
        if (this.f436319k == null || !"canary".equals(this.f436327s) || (bVar = this.f436320l) == null || bVar.h()) {
            return;
        }
        u(JiffiesMonitorFeature$JiffiesSnapshot.class, new com.tencent.matrix.batterycanary.monitor.feature.a(this));
    }

    public void d() {
        Map map = this.f436315g;
        if (((HashMap) map).isEmpty()) {
            return;
        }
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            Class cls = (Class) entry.getKey();
            for (o2 o2Var : (List) entry.getValue()) {
                if (((f) o2Var.f436474a).f436353a >= this.f436326r) {
                    Map map2 = this.f436316h;
                    d3 d3Var = o2Var.f436476c;
                    List arrayList = (List) ((HashMap) map2).get(((f) d3Var).f436365e);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        ((HashMap) map2).put(((f) d3Var).f436365e, arrayList);
                    }
                    arrayList.add(new f4.d(cls, o2Var));
                }
            }
        }
    }

    public long e(long j16) {
        xg.b bVar = this.f436320l;
        if (bVar != null) {
            return f(j16, bVar.f423250n);
        }
        vi.j.f("Matrix.battery.CompositeMonitors", "AppStats should not be null to computeAvgJiffies", new Object[0]);
        return -1L;
    }

    public void g() {
        Iterator it = ((ArrayList) this.f436309a).iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            d3 d3VarJ = J(cls);
            if (d3VarJ != null) {
                ((HashMap) this.f436310b).put(cls, d3VarJ);
                if ((d3VarJ instanceof bh.g) && ((HashMap) this.f436312d).containsKey(bh.g.class)) {
                    bh.g gVar = (bh.g) d3VarJ;
                    gVar.f15818d = new bh.f(gVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h() {
        /*
            r6 = this;
            java.util.Map r0 = r6.f436310b
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5c
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            yg.d3 r2 = (yg.d3) r2
            if (r2 == 0) goto Lc
            java.lang.Object r1 = r1.getKey()
            java.lang.Class r1 = (java.lang.Class) r1
            yg.d3 r3 = r6.J(r1)
            if (r3 == 0) goto Lc
            java.lang.Class r4 = r3.getClass()
            java.lang.Class r5 = r2.getClass()
            if (r4 != r5) goto Lc
            boolean r4 = r2 instanceof bh.g
            if (r4 == 0) goto L50
            r4 = r2
            bh.g r4 = (bh.g) r4
            bh.f r5 = r4.f15818d
            if (r5 == 0) goto L50
            bh.g r3 = (bh.g) r3
            r4.b(r3)
            bh.f r2 = r4.f15818d
            bh.g r2 = r2.f15813c
            yg.n2 r5 = new yg.n2
            r5.<init>(r4, r3, r2)
            goto L54
        L50:
            yg.o2 r5 = r3.a(r2)
        L54:
            java.util.Map r2 = r6.f436311c
            java.util.HashMap r2 = (java.util.HashMap) r2
            r2.put(r1, r5)
            goto Lc
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yg.c1.h():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i() {
        /*
            r13 = this;
            java.util.Map r0 = r13.f436313e
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Le9
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r3 = r13.hashCode()
            r2.append(r3)
            java.lang.String r3 = " "
            r2.append(r3)
            java.lang.Object r3 = r1.getValue()
            yg.c3 r3 = (yg.c3) r3
            java.lang.String r3 = r3.f436330a
            r2.append(r3)
            java.lang.String r3 = " #pause: "
            r2.append(r3)
            java.lang.String r3 = r13.f436327s
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = 0
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r5 = "Matrix.battery.CompositeMonitors"
            vi.j.c(r5, r2, r4)
            java.lang.Object r2 = r1.getValue()
            yg.c3 r2 = (yg.c3) r2
            r4 = 1
            r2.f436334e = r4
            long r4 = android.os.SystemClock.uptimeMillis()
            r2.f436338i = r4
            java.lang.Runnable r4 = r2.f436333d
            android.os.Handler r2 = r2.f436331b
            r2.removeCallbacks(r4)
            java.lang.Object r2 = r1.getValue()
            yg.c3 r2 = (yg.c3) r2
            int r4 = r2.f436336g
            r5 = 0
            java.lang.String r6 = "Matrix.battery.Sampler"
            if (r4 > 0) goto L83
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "Sampling count is invalid: "
            r4.<init>(r7)
            int r2 = r2.f436336g
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            java.lang.Object[] r3 = new java.lang.Object[r3]
            vi.j.f(r6, r2, r3)
            goto Ld8
        L83:
            long r7 = r2.f436337h
            r9 = 0
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 <= 0) goto Lb9
            long r11 = r2.f436338i
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 <= 0) goto Lb9
            int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r9 <= 0) goto L96
            goto Lb9
        L96:
            yg.b3 r5 = new yg.b3
            r5.<init>()
            long r9 = r2.f436335f
            r5.f436299a = r9
            r5.f436300b = r4
            long r11 = r11 - r7
            r5.f436301c = r11
            double r3 = r2.f436339j
            r5.f436302d = r3
            double r3 = r2.f436340k
            r5.f436303e = r3
            double r3 = r2.f436341l
            r5.f436304f = r3
            double r3 = r2.f436342m
            r5.f436305g = r3
            double r2 = r2.f436343n
            r5.f436306h = r2
            goto Ld8
        Lb9:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "Sampling bgn/end millis is invalid: "
            r4.<init>(r7)
            long r7 = r2.f436337h
            r4.append(r7)
            java.lang.String r7 = " - "
            r4.append(r7)
            long r7 = r2.f436338i
            r4.append(r7)
            java.lang.String r2 = r4.toString()
            java.lang.Object[] r3 = new java.lang.Object[r3]
            vi.j.f(r6, r2, r3)
        Ld8:
            if (r5 == 0) goto Lc
            java.util.Map r2 = r13.f436314f
            java.lang.Object r1 = r1.getKey()
            java.lang.Class r1 = (java.lang.Class) r1
            java.util.HashMap r2 = (java.util.HashMap) r2
            r2.put(r1, r5)
            goto Lc
        Le9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yg.c1.i():void");
    }

    public void j() {
        for (Map.Entry entry : ((HashMap) this.f436312d).entrySet()) {
            c3 c3VarK = K((Class) entry.getKey());
            if (c3VarK != null) {
                long jLongValue = ((Long) entry.getValue()).longValue();
                if (jLongValue > 0) {
                    c3VarK.f436335f = jLongValue;
                }
                c3VarK.f436334e = false;
                c3VarK.f436337h = SystemClock.uptimeMillis();
                c3VarK.f436331b.postDelayed(c3VarK.f436333d, c3VarK.f436335f);
            }
        }
    }

    public void k(Class cls) {
        g gVar;
        if (this.f436320l == null || (gVar = (g) w(cls)) == null) {
            return;
        }
        ((HashMap) this.f436315g).put(cls, gVar.n(this.f436320l.f423250n));
    }

    public void l() {
        int iJ;
        synchronized (this) {
            vi.j.c("Matrix.battery.CompositeMonitors", hashCode() + " #finish: " + this.f436327s, new Object[0]);
            this.f436328t = false;
            h();
            c();
            i();
            this.f436320l = xg.b.b(SystemClock.uptimeMillis() - this.f436326r);
            xg.g0 g0Var = this.f436322n;
            if (g0Var != null) {
                g0Var.h();
                xg.b bVar = this.f436320l;
                long j16 = bVar.f423250n;
                if (j16 > 0 && (iJ = this.f436322n.j(j16, bVar.f423241e)) != this.f436320l.f423241e) {
                    vi.j.c("Matrix.battery.CompositeMonitors", "correctify charging ratio: " + this.f436320l.f423241e + ">>" + iJ, new Object[0]);
                    this.f436320l.f423241e = iJ;
                }
            }
            u(bh.g.class, new g0(this));
        }
    }

    public c1 m() {
        c1 c1Var = new c1(this.f436319k, this.f436327s);
        n(c1Var);
        return c1Var;
    }

    public c1 n(c1 c1Var) {
        synchronized (this) {
            vi.j.c("Matrix.battery.CompositeMonitors", hashCode() + " #fork: " + this.f436327s, new Object[0]);
            c1Var.b();
            c1Var.f436326r = this.f436326r;
            c1Var.f436320l = this.f436320l;
            c1Var.f436321m = this.f436321m;
            c1Var.f436328t = this.f436328t;
            ((ArrayList) c1Var.f436309a).addAll(this.f436309a);
            ((HashMap) c1Var.f436310b).putAll(this.f436310b);
            ((HashMap) c1Var.f436311c).putAll(this.f436311c);
            c1Var.f436323o = this.f436323o;
            c1Var.f436324p = this.f436324p;
            ((HashMap) c1Var.f436315g).putAll(this.f436315g);
            ((HashMap) c1Var.f436316h).putAll(this.f436316h);
            c1Var.f436317i.putAll(this.f436317i);
            ((HashMap) c1Var.f436318j).putAll(this.f436318j);
        }
        return c1Var;
    }

    public List o() {
        o2 o2VarT = t(JiffiesMonitorFeature$UidJiffiesSnapshot.class);
        if (o2VarT != null) {
            return ((JiffiesMonitorFeature$UidJiffiesSnapshot) o2VarT.f436476c).f33997f;
        }
        o2 o2VarT2 = t(JiffiesMonitorFeature$JiffiesSnapshot.class);
        return o2VarT2 != null ? Collections.singletonList(o2VarT2) : Collections.emptyList();
    }

    public void p(dh.t0 t0Var) {
        List listO = o();
        if (listO != null) {
            t0Var.accept(listO);
        }
    }

    public void q(dh.t0 t0Var) {
        xg.b bVar = this.f436320l;
        if (bVar != null) {
            t0Var.accept(bVar);
        }
    }

    public void r(dh.t0 t0Var) {
        Map mapB = this.f436316h;
        if (((HashMap) mapB).size() > 1) {
            mapB = dh.m.B(mapB, new f0(this));
        }
        t0Var.accept(mapB);
    }

    public int s() {
        long jLongValue;
        if (this.f436320l == null) {
            vi.j.f("Matrix.battery.CompositeMonitors", "AppStats should not be null to get CpuLoad", new Object[0]);
            return -1;
        }
        o2 o2VarT = t(JiffiesMonitorFeature$UidJiffiesSnapshot.class);
        if (o2VarT != null) {
            jLongValue = ((Long) ((JiffiesMonitorFeature$UidJiffiesSnapshot) o2VarT.f436476c).f33995d.f436542a).longValue();
        } else {
            o2 o2VarT2 = t(JiffiesMonitorFeature$JiffiesSnapshot.class);
            if (o2VarT2 == null) {
                vi.j.f("Matrix.battery.CompositeMonitors", JiffiesMonitorFeature$JiffiesSnapshot.class + " should be metrics to get CpuLoad", new Object[0]);
                return -1;
            }
            jLongValue = ((Long) ((JiffiesMonitorFeature$JiffiesSnapshot) o2VarT2.f436476c).f33974g.f436542a).longValue();
        }
        long j16 = this.f436320l.f423250n;
        return (int) ((j16 > 0 ? (jLongValue * 10) / j16 : 0.0f) * 100.0f);
    }

    public o2 t(Class cls) {
        return (o2) ((HashMap) this.f436311c).get(cls);
    }

    public String toString() {
        return "CompositeMonitors{\nRunning=" + this.f436328t + "\n, Metrics=" + this.f436309a + "\n, BgnSnapshots=" + this.f436310b + "\n, Deltas=" + this.f436311c + "\n, SampleRegs=" + this.f436312d + "\n, Samplers=" + this.f436313e + "\n, SampleResults=" + this.f436314f + "\n, TaskDeltas=" + this.f436315g + "\n, AppStats=" + this.f436320l + "\n, Stacks=" + this.f436318j + "\n, Extras =" + this.f436317i + "\n}";
    }

    public void u(Class cls, dh.t0 t0Var) {
        o2 o2VarT = t(cls);
        if (o2VarT != null) {
            t0Var.accept(o2VarT);
        }
    }

    public int v() {
        if (this.f436320l == null) {
            vi.j.f("Matrix.battery.CompositeMonitors", "AppStats should not be null to get DevCpuLoad", new Object[0]);
            return -1;
        }
        o2 o2VarT = t(n1.class);
        if (o2VarT == null) {
            vi.j.f("Matrix.battery.CompositeMonitors", n1.class + " should be metrics to get DevCpuLoad", new Object[0]);
            return -1;
        }
        n1 n1Var = (n1) o2VarT.f436476c;
        long j16 = this.f436320l.f423250n;
        n1Var.getClass();
        int iO = dh.m.o();
        float f16 = 1;
        Iterator it = n1Var.b().iterator();
        long jH0 = 0;
        while (it.hasNext()) {
            jH0 += ph5.n0.H0(((Map) it.next()).values());
        }
        return (int) new BigDecimal(String.valueOf((f16 - (jH0 / (j16 * iO))) * 100 * iO)).setScale(2, RoundingMode.HALF_EVEN).floatValue();
    }

    public e3 w(Class cls) {
        xg.f0 f0Var = this.f436319k;
        if (f0Var == null) {
            return null;
        }
        Iterator it = ((ArrayList) f0Var.f423264d.f423235y).iterator();
        while (it.hasNext()) {
            e3 e3Var = (e3) it.next();
            if (cls.isAssignableFrom(e3Var.getClass())) {
                return e3Var;
            }
        }
        return null;
    }

    public void x(Class cls, dh.t0 t0Var) {
        e3 e3VarW = w(cls);
        if (e3VarW != null) {
            t0Var.accept(e3VarW);
        }
    }

    public String y() {
        return this.f436327s;
    }

    public String z() {
        return this.f436317i.getString("extra_module_name", "");
    }
}
