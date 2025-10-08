package yh;

import dh.t0;
import java.util.HashMap;
import java.util.Map;
import yg.e3;

/* loaded from: classes11.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f436649a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final Runnable f436650b = new c();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f436651c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final ie0.b f436652d = new d();

    /* renamed from: e, reason: collision with root package name */
    public static final Map f436653e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final Map f436654f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public static final ie0.b f436655g = new e();

    /* renamed from: h, reason: collision with root package name */
    public static final Map f436656h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public static final ie0.b f436657i = new f();

    /* renamed from: j, reason: collision with root package name */
    public static final Map f436658j = new HashMap();

    /* renamed from: k, reason: collision with root package name */
    public static final ie0.b f436659k = new g();

    /* renamed from: l, reason: collision with root package name */
    public static final Map f436660l = new HashMap();

    /* renamed from: m, reason: collision with root package name */
    public static final ie0.b f436661m = new h();

    public static void a(Class cls, t0 t0Var) {
        wg.u uVar;
        e3 e3VarI;
        if (!pg.d.c() || (uVar = (wg.u) pg.d.d().a(wg.u.class)) == null) {
            return;
        }
        xg.f0 f0Var = uVar.f391888h;
        if (f0Var.f423264d.f423227q || (e3VarI = f0Var.i(cls)) == null) {
            return;
        }
        t0Var.accept(e3VarI);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b(android.os.PowerManager.WakeLock r9) {
        /*
            java.lang.String r0 = ")"
            java.lang.String r1 = "WakeLock ("
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 1
            r4 = 0
            java.lang.Class r5 = r9.getClass()     // Catch: java.lang.Throwable -> L24
            java.lang.String r6 = "getTag"
            r7 = 0
            java.lang.Class[] r8 = new java.lang.Class[r7]     // Catch: java.lang.Throwable -> L24
            java.lang.reflect.Method r5 = r5.getDeclaredMethod(r6, r8)     // Catch: java.lang.Throwable -> L24
            r5.setAccessible(r3)     // Catch: java.lang.Throwable -> L24
            java.lang.Object[] r6 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L24
            java.lang.Object r5 = r5.invoke(r9, r6)     // Catch: java.lang.Throwable -> L24
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L24
            goto L29
        L24:
            r5 = move-exception
            r2.add(r5)
            r5 = r4
        L29:
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 == 0) goto L48
            java.lang.Class r6 = r9.getClass()     // Catch: java.lang.Throwable -> L44
            java.lang.String r7 = "mTag"
            java.lang.reflect.Field r6 = r6.getDeclaredField(r7)     // Catch: java.lang.Throwable -> L44
            r6.setAccessible(r3)     // Catch: java.lang.Throwable -> L44
            java.lang.Object r6 = r6.get(r9)     // Catch: java.lang.Throwable -> L44
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L44
            r5 = r6
            goto L48
        L44:
            r6 = move-exception
            r2.add(r6)
        L48:
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 == 0) goto L89
            java.lang.Class r6 = r9.getClass()     // Catch: java.lang.Throwable -> L85
            java.lang.String r7 = "mTraceName"
            java.lang.reflect.Field r6 = r6.getDeclaredField(r7)     // Catch: java.lang.Throwable -> L85
            r6.setAccessible(r3)     // Catch: java.lang.Throwable -> L85
            java.lang.Object r9 = r6.get(r9)     // Catch: java.lang.Throwable -> L85
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L85
            if (r9 == 0) goto L83
            boolean r3 = r9.startsWith(r1)     // Catch: java.lang.Throwable -> L80
            if (r3 == 0) goto L83
            boolean r3 = r9.endsWith(r0)     // Catch: java.lang.Throwable -> L80
            if (r3 == 0) goto L83
            int r1 = r9.indexOf(r1)     // Catch: java.lang.Throwable -> L80
            int r1 = r1 + 10
            int r0 = r9.lastIndexOf(r0)     // Catch: java.lang.Throwable -> L80
            if (r1 >= r0) goto L83
            java.lang.String r9 = r9.substring(r1, r0)     // Catch: java.lang.Throwable -> L80
            goto L83
        L80:
            r0 = move-exception
            r5 = r9
            goto L86
        L83:
            r5 = r9
            goto L89
        L85:
            r0 = move-exception
        L86:
            r2.add(r0)
        L89:
            boolean r9 = android.text.TextUtils.isEmpty(r5)
            if (r9 == 0) goto Lcd
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.util.Iterator r0 = r2.iterator()
        L98:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lba
            java.lang.Object r1 = r0.next()
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            int r2 = r9.length()
            if (r2 != 0) goto Lad
            java.lang.String r2 = ""
            goto Laf
        Lad:
            java.lang.String r2 = ";"
        Laf:
            r9.append(r2)
            java.lang.String r1 = r1.getMessage()
            r9.append(r1)
            goto L98
        Lba:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getWakeLockTag err: "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            java.lang.String r0 = "Matrix.battery.AmsInvokeListener"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r9, r4)
        Lcd:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: yh.a.b(android.os.PowerManager$WakeLock):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:101:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(java.lang.String r24, final java.lang.String r25, final java.lang.String r26, final java.lang.String r27, final java.lang.String r28, java.lang.String r29, final java.lang.Object r30, final java.lang.Object[] r31) throws android.content.pm.PackageManager.NameNotFoundException, java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 1004
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yh.a.c(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Object, java.lang.Object[]):void");
    }
}
