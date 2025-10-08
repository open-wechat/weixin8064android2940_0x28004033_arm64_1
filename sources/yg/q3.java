package yg;

import android.os.IBinder;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class q3 implements dh.h1 {

    /* renamed from: a */
    public final /* synthetic */ z3 f436489a;

    public q3(z3 z3Var) {
        this.f436489a = z3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.os.IBinder r10, int r11, java.lang.String r12, java.lang.String r13, android.os.WorkSource r14, java.lang.String r15) {
        /*
            r9 = this;
            yg.z3 r0 = r9.f436489a
            boolean r1 = r0.l(r12)
            if (r1 == 0) goto L13
            xg.f0 r1 = r0.f436284a
            xg.a0 r1 = r1.f423264d
            dh.s r1 = r1.A
            java.lang.String r1 = r1.b()
            goto L15
        L13:
            java.lang.String r1 = ""
        L15:
            java.lang.String r2 = java.lang.String.valueOf(r10)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
            r4 = r12
            r5 = r15
            r6 = r13
            r7 = r14
            r8 = r1
            java.lang.Object[] r14 = new java.lang.Object[]{r2, r3, r4, r5, r6, r7, r8}
            java.lang.String r15 = "[onAcquireWakeLock] token=%s flags=%s tag=%s historyTag=%s packageName=%s workSource=%s stack=%s"
            java.lang.String r8 = "Matrix.battery.WakeLockMonitorFeature"
            vi.j.c(r8, r15, r14)
            java.util.Map r14 = r0.f436565c
            r15 = r14
            java.util.concurrent.ConcurrentHashMap r15 = (java.util.concurrent.ConcurrentHashMap) r15
            java.lang.Object r15 = r15.get(r10)
            yg.x3 r15 = (yg.x3) r15
            if (r15 == 0) goto L41
            xg.f0 r2 = r0.f436284a
            android.os.Handler r2 = r2.f423266f
            r15.a(r2)
        L41:
            yg.x3 r15 = new yg.x3
            r2 = r15
            r3 = r10
            r4 = r12
            r5 = r11
            r6 = r13
            r7 = r1
            r2.<init>(r3, r4, r5, r6, r7)
            yg.p3 r11 = new yg.p3
            r11.<init>(r9, r15)
            r15.f436547e = r11
            xg.f0 r11 = r0.f436284a
            android.os.Handler r11 = r11.f423266f
            long r12 = r0.f436564b
            java.lang.Runnable r1 = r15.f436546d
            r2 = 0
            yg.w3 r3 = r15.f436544b
            if (r1 != 0) goto L7b
            long r4 = r3.f436534f
            long r6 = r3.f436533e
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L6a
            r1 = 1
            goto L6b
        L6a:
            r1 = r2
        L6b:
            if (r1 == 0) goto L6e
            goto L7b
        L6e:
            r15.f436545c = r2
            yg.u3 r1 = new yg.u3
            r1.<init>(r15, r11, r12)
            r15.f436546d = r1
            r11.postDelayed(r1, r12)
            goto L8e
        L7b:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "cant not start tracing of wakelock, target = "
            r11.<init>(r12)
            r11.append(r3)
            java.lang.String r11 = r11.toString()
            java.lang.Object[] r12 = new java.lang.Object[r2]
            vi.j.f(r8, r11, r12)
        L8e:
            java.util.concurrent.ConcurrentHashMap r14 = (java.util.concurrent.ConcurrentHashMap) r14
            r14.put(r10, r15)
            java.lang.String r10 = r3.f436530b
            yg.z3.k(r0, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yg.q3.a(android.os.IBinder, int, java.lang.String, java.lang.String, android.os.WorkSource, java.lang.String):void");
    }

    public void b(IBinder iBinder, int i16) {
        x3 x3Var;
        vi.j.c("Matrix.battery.WakeLockMonitorFeature", "[onReleaseWakeLock] token=%s flags=%s", Integer.valueOf(iBinder.hashCode()), Integer.valueOf(i16));
        Iterator it = ((ConcurrentHashMap) this.f436489a.f436565c).entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                x3Var = null;
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() == iBinder) {
                x3Var = (x3) entry.getValue();
                it.remove();
                break;
            }
        }
        if (x3Var == null) {
            vi.j.f("Matrix.battery.WakeLockMonitorFeature", "missing tracking, token = " + iBinder, new Object[0]);
            return;
        }
        x3Var.a(this.f436489a.f436284a.f423266f);
        y3 y3Var = this.f436489a.f436566d;
        w3 w3Var = x3Var.f436544b;
        synchronized (y3Var.f436551a) {
            y3Var.f436552b++;
            y3Var.f436553c += w3Var.a();
        }
        String str = x3Var.f436544b.f436530b;
        vi.j.c("Matrix.battery.WakeLockMonitorFeature", "[onReleaseWakeLock] tag = " + str + ", stack = " + (this.f436489a.l(str) ? this.f436489a.f436284a.f423264d.A.b() : ""), new Object[0]);
        z3.k(this.f436489a, str);
    }
}
