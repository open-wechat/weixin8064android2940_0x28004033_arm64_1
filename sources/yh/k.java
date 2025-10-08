package yh;

import android.content.ComponentName;
import android.os.Process;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.SparseArray;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import dh.h2;
import dh.t0;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import nh.w0;
import yg.a2;
import yg.c1;
import yg.d2;
import yg.e3;
import yg.g2;
import yg.h3;
import yg.o2;
import yg.w3;

/* loaded from: classes11.dex */
public class k extends xg.v {

    /* renamed from: g */
    public int f436710g = 0;

    /* renamed from: h */
    public String f436711h;

    @Override // xg.v, yg.i3
    public void a(h3 h3Var) {
        String str = h3Var.f436400a;
        String str2 = h3Var.f436401b;
        String str3 = h3Var.f436402c;
        long j16 = h3Var.f436403d;
        List list = p.f436776a;
        xg.b bVarA = xg.b.a();
        if (bVarA.f423249m) {
            int iC = bVarA.c();
            int iD = bVarA.d();
            String strG = i.g();
            long jMax = j16 > 0 ? Math.max(1L, j16 / 60000) : 0L;
            String str4 = TextUtils.isEmpty(str2) ? "empty" : str2;
            m2.j("Matrix.battery.BatteryReporter", "#reportIllegalNotification", null);
            SparseArray sparseArray = s.f436821a;
            if (TextUtils.isEmpty(str)) {
                str = "empty";
            }
            s.b(1, 5, strG, str4, iC, iD, "illNotify", 0L, str, 0L, "duringMin", jMax, bVarA.f423245i, str3, bVarA.f423238b, bVarA.f423241e, bVarA.f423246j, "");
        }
    }

    @Override // xg.v, yg.f2
    public void b(o2 o2Var) {
        w0 w0Var = new w0(this.f423317d, "internal");
        w0Var.f436320l = xg.b.b(o2Var.f436477d);
        ((HashMap) w0Var.f436311c).put(g2.class, o2Var);
        new n("internal").a(w0Var);
    }

    @Override // xg.v, yg.r3
    public void c(final w3 w3Var, final long j16) {
        String str = w3Var.f436530b;
        Long lValueOf = Long.valueOf(j16);
        String str2 = w3Var.f436531c;
        m2.j("Matrix.battery.listener", "#onBgWakeLockTimeout tag=%s packageName=%s millis=%s", str, str2, lValueOf);
        ql3.f.INSTANCE.idkeyStat(1540L, 50L, 1L, false);
        if (!TextUtils.isEmpty(w3Var.f436532d)) {
            final long jA = w3Var.a();
            this.f423318e.x(yg.w.class, new t0() { // from class: yh.k$$a
                @Override // dh.t0
                public final void accept(Object obj) {
                    final long j17 = jA;
                    final long j18 = j16;
                    final w3 w3Var2 = w3Var;
                    yg.w wVar = (yg.w) obj;
                    k kVar = this.f436712a;
                    kVar.getClass();
                    yg.v vVarK = wVar.k(j17);
                    if (vVarK.f436355c) {
                        final long jLongValue = ((Long) vVarK.f436510f.f436542a).longValue();
                        h2 h2VarB = wVar.l(j17).b();
                        if (h2VarB != null) {
                            final String str3 = h2VarB.f211369a;
                            final long j19 = h2VarB.f211370b;
                            kVar.f423318e.x(d2.class, new t0() { // from class: yh.k$$d
                                @Override // dh.t0
                                public final void accept(Object obj2) {
                                    long j26 = j18;
                                    long j27 = jLongValue;
                                    String str4 = str3;
                                    long j28 = j19;
                                    a2 a2VarM = ((d2) obj2).m(j17);
                                    if (a2VarM.f436355c) {
                                        long jLongValue2 = ((Long) a2VarM.f436290e.f436542a).longValue();
                                        m2.s("Matrix.battery.listener", "#onBgWakeLockTimeout report as exception!", null);
                                        List list = p.f436776a;
                                        String strG = i.g();
                                        StringBuilder sb6 = new StringBuilder();
                                        w3 w3Var3 = w3Var2;
                                        sb6.append(w3Var3.f436531c);
                                        sb6.append("-");
                                        sb6.append(w3Var3.f436530b);
                                        String string = sb6.toString();
                                        int iD = i.d();
                                        int iF = i.f();
                                        m2.j("Matrix.battery.BatteryReporter", "#reportWakeLocksOvertimeBg, mills = " + j26, null);
                                        SparseArray sparseArray = s.f436821a;
                                        s.b(1, 5, strG, string, iD, iF, "wakeBgException", j26, "lockMils", w3Var3.a(), "flag", (long) w3Var3.f436529a, str4, w3Var3.f436532d, j27, jLongValue2, j28, "");
                                    }
                                }
                            });
                        }
                    }
                }
            });
        }
        if (w3Var.a() > 3600000 || !nl.o.c()) {
            return;
        }
        String strG = i.g();
        String str3 = str2 + "-" + w3Var.f436530b;
        int iD = i.d();
        int iF = i.f();
        String strA = t.a();
        m2.j("Matrix.battery.BatteryReporter", "#statBgWakeLocks, millis = " + j16, null);
        SparseArray sparseArray = s.f436821a;
        s.b(0, 5, strG, str3, iD, iF, "wakeBgWarning", j16, "lockMils", w3Var.a(), "flag", (long) w3Var.f436529a, strA, w3Var.f436532d, 0L, 0L, 0L, "");
    }

    @Override // xg.v, xg.e0
    public void d(boolean z16) {
        e3 e3VarW;
        m2.j("Matrix.battery.listener", "#onTraceEnd, fg = " + z16, null);
        if ((vs4.c.a() || v9.f182561c) && (e3VarW = this.f423318e.w(com.tencent.matrix.batterycanary.stats.k.class)) != null) {
            ((com.tencent.matrix.batterycanary.stats.k) e3VarW).k("Canary End: count = " + this.f436710g + ", fg = " + z16, 0, Collections.emptyMap());
        }
        super.d(z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x02d6 A[LOOP:7: B:259:0x02d4->B:260:0x02d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0308 A[LOOP:8: B:262:0x0306->B:263:0x0308, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x038f  */
    @Override // xg.v, com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(yg.y2 r45) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 988
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yh.k.e(yg.y2):void");
    }

    @Override // xg.v, xg.e0
    public void f() {
        e3 e3VarW;
        m2.j("Matrix.battery.listener", "#onTraceBegin", null);
        if (this.f423318e.E()) {
            m2.s("Matrix.battery.listener", "monitors is still running, cancel it before a re-start", null);
            this.f423318e.a();
            this.f423318e.b();
        }
        if ((vs4.c.a() || v9.f182561c) && (e3VarW = this.f423318e.w(com.tencent.matrix.batterycanary.stats.k.class)) != null) {
            ((com.tencent.matrix.batterycanary.stats.k) e3VarW).k("Canary Begin: count = " + this.f436710g, 0, Collections.emptyMap());
        }
        super.f();
    }

    @Override // xg.v, yg.r3
    public void g(final int i16, final w3 w3Var) {
        String str = w3Var.f436530b;
        Integer numValueOf = Integer.valueOf(i16);
        String str2 = w3Var.f436531c;
        m2.j("Matrix.battery.listener", "#onWakeLockTimeout tag=%s packageName=%s warningCount=%s", str, str2, numValueOf);
        if (i16 <= 1) {
            ql3.f.INSTANCE.idkeyStat(1013L, 201L, 1L, false);
        }
        long j16 = i16;
        if (j16 == Math.max(nh.d.f311215h, 2L) && !TextUtils.isEmpty(w3Var.f436532d)) {
            final long jA = w3Var.a();
            this.f423318e.x(yg.w.class, new t0() { // from class: yh.k$$b
                @Override // dh.t0
                public final void accept(Object obj) {
                    final long j17 = jA;
                    final int i17 = i16;
                    final w3 w3Var2 = w3Var;
                    yg.w wVar = (yg.w) obj;
                    k kVar = this.f436716a;
                    kVar.getClass();
                    yg.v vVarK = wVar.k(j17);
                    if (vVarK.f436355c) {
                        final long jLongValue = ((Long) vVarK.f436510f.f436542a).longValue();
                        h2 h2VarB = wVar.l(j17).b();
                        if (h2VarB != null) {
                            final String str3 = h2VarB.f211369a;
                            final long j18 = h2VarB.f211370b;
                            kVar.f423318e.x(d2.class, new t0() { // from class: yh.k$$e
                                @Override // dh.t0
                                public final void accept(Object obj2) {
                                    long j19 = jLongValue;
                                    String str4 = str3;
                                    long j26 = j18;
                                    a2 a2VarM = ((d2) obj2).m(j17);
                                    if (a2VarM.f436355c) {
                                        long jLongValue2 = ((Long) a2VarM.f436290e.f436542a).longValue();
                                        m2.s("Matrix.battery.listener", "#onWakeLockTimeout report as exception!", null);
                                        List list = p.f436776a;
                                        String strG = i.g();
                                        StringBuilder sb6 = new StringBuilder();
                                        w3 w3Var3 = w3Var2;
                                        sb6.append(w3Var3.f436531c);
                                        sb6.append("-");
                                        sb6.append(w3Var3.f436530b);
                                        String string = sb6.toString();
                                        int iD = i.d();
                                        int iF = i.f();
                                        StringBuilder sb7 = new StringBuilder("#reportWakeLocksOvertime, count = ");
                                        int i18 = i17;
                                        sb7.append(i18);
                                        m2.j("Matrix.battery.BatteryReporter", sb7.toString(), null);
                                        SparseArray sparseArray = s.f436821a;
                                        s.b(1, 5, strG, string, iD, iF, "wakeWarningException", i18, "lockMils", w3Var3.a(), "flag", w3Var3.f436529a, str4, w3Var3.f436532d, j19, jLongValue2, j26, "");
                                    }
                                }
                            });
                        }
                    }
                }
            });
        }
        if (i16 > 100 || w3Var.a() > 3600000 || !nl.o.c()) {
            return;
        }
        String strG = i.g();
        String str3 = str2 + "-" + w3Var.f436530b;
        int iD = i.d();
        int iF = i.f();
        String strA = t.a();
        m2.j("Matrix.battery.BatteryReporter", "#statWakeLocks, count = " + i16, null);
        SparseArray sparseArray = s.f436821a;
        s.b(0, 5, strG, str3, iD, iF, "wakeWarning", j16, "lockMils", w3Var.a(), "flag", (long) w3Var.f436529a, strA, w3Var.f436532d, 0L, 0L, 0L, "");
    }

    @Override // xg.v, yg.t
    public void h(boolean z16, int i16, int i17, ComponentName componentName, long j16) {
        m2.j("Matrix.battery.listener", "statForegroundServiceLeak", null);
        if ((z16 || a3.q()) && nl.o.c() && componentName != null) {
            String strG = i.g();
            String className = componentName.getClassName();
            int iD = i.d();
            int iF = i.f();
            String strA = t.a();
            m2.j("Matrix.battery.BatteryReporter", "#statForegroundServiceLeak, isMyself = " + z16, null);
            SparseArray sparseArray = s.f436821a;
            s.b(0, 5, strG, className, iD, iF, z16 ? "statMyImportance" : "statOtherImportance", i16, "gblIpt", i17, "duringMin", j16, strA, "", 0L, 0L, 0L, "");
        }
    }

    @Override // xg.v
    public xg.v i(xg.f0 f0Var) {
        this.f423317d = f0Var;
        this.f423318e = new l(this, f0Var, "canary").f311236a;
        return this;
    }

    @Override // xg.v
    public void j(final c1 c1Var) {
        final xg.b bVar;
        super.j(c1Var);
        if (!nh.d.g(c1Var.f436327s, c1Var) || (bVar = c1Var.f436320l) == null) {
            return;
        }
        c1Var.u(JiffiesMonitorFeature$JiffiesSnapshot.class, new t0() { // from class: yh.k$$f
            @Override // dh.t0
            public final void accept(Object obj) {
                final o2 o2Var = (o2) obj;
                if (!o2Var.b() || ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c).f33975h.f436550a.isEmpty()) {
                    return;
                }
                final xg.b bVar2 = bVar;
                c1Var.x(com.tencent.matrix.batterycanary.monitor.feature.c.class, new t0() { // from class: yh.k$$g
                    @Override // dh.t0
                    public final void accept(Object obj2) {
                        ((com.tencent.matrix.batterycanary.monitor.feature.c) obj2).m(bVar2.h(), Process.myPid(), ((JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot) ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c).f33975h.f436550a.get(0)).f33978b);
                    }
                });
            }
        });
    }

    @Override // xg.v
    public xg.t k() {
        return new m();
    }

    @Override // xg.v
    public void l(c1 c1Var) {
        m2.j("Matrix.battery.listener", "onCanaryDump monitors", null);
        c1Var.q(new t0() { // from class: yh.k$$c
            @Override // dh.t0
            public final void accept(Object obj) {
                k kVar = this.f436720a;
                kVar.getClass();
                long j16 = ((xg.b) obj).f423250n;
                if (j16 < nh.d.c()) {
                    m2.s("Matrix.battery.BatteryReporter", "#batteryDumpError, minWindowMillis = " + nh.d.c() + ", actual = " + j16, null);
                    if (j16 <= 0) {
                        m2.e("Matrix.battery.BatteryReporter", "#batteryDumpError fatal, windowMillis = " + j16, null);
                        ql3.f.INSTANCE.idkeyStat(1540L, 9L, 1L, false);
                    } else {
                        ql3.f.INSTANCE.idkeyStat(1540L, 10L, 1L, false);
                    }
                } else if (j16 <= 600000) {
                    ql3.f.INSTANCE.idkeyStat(1540L, 11L, 1L, false);
                } else if (j16 <= 1200000) {
                    ql3.f.INSTANCE.idkeyStat(1540L, 12L, 1L, false);
                } else if (j16 <= 1800000) {
                    ql3.f.INSTANCE.idkeyStat(1540L, 13L, 1L, false);
                } else {
                    ql3.f.INSTANCE.idkeyStat(1540L, 14L, 1L, false);
                }
                String strValueOf = String.valueOf(DateFormat.format("yyyyMMdd", System.currentTimeMillis()));
                if (!TextUtils.isEmpty(kVar.f436711h) && !kVar.f436711h.equalsIgnoreCase(strValueOf)) {
                    kVar.f436710g = 0;
                }
                kVar.f436711h = strValueOf;
                int i16 = kVar.f436710g + 1;
                kVar.f436710g = i16;
                int i17 = i16 + 200;
                if (i17 <= 256) {
                    ql3.f.INSTANCE.idkeyStat(1540L, i17, 1L, false);
                }
            }
        });
        super.l(c1Var);
    }

    @Override // xg.v
    public void m(c1 c1Var) {
        new n("canary").a(c1Var);
        super.m(c1Var);
    }
}
