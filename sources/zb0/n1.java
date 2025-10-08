package zb0;

import java.util.HashMap;

/* loaded from: classes6.dex */
public class n1 implements rg0.e2 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f443306d;

    public n1() {
        HashMap map = new HashMap();
        this.f443306d = map;
        map.put(-408809340, new i1(this));
        map.put(-1530979959, new j1(this));
        map.put(-556471228, new k1(this));
        map.put(67360848, new l1(this));
        map.put(-734313669, new m1(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c3  */
    @Override // rg0.e2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.HashMap p5() {
        /*
            r14 = this;
            rg0.a0 r0 = rg0.j1.p()
            vg0.b r0 = r0.a()
            android.app.Application r1 = r0.f381490c
            java.lang.String r2 = "abi64_webview_compat_sp"
            r3 = 0
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r3)
            java.lang.String r2 = "last_is_32bit_wechat"
            int r4 = r1.getInt(r2, r3)
            boolean r5 = com.tencent.mm.sdk.platformtools.z.f182626k
            r6 = 2
            r7 = 1
            if (r5 == 0) goto L1f
            r8 = r6
            goto L20
        L1f:
            r8 = r7
        L20:
            r9 = 0
            java.lang.String r10 = "MicroMsg.XWeb.PluginWebView"
            if (r5 != 0) goto L30
            if (r4 == r6) goto L2e
            java.lang.String r0 = "Still 32Bit"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r0, r9)
            goto Lcf
        L2e:
            r4 = r3
            goto L3a
        L30:
            if (r4 != r6) goto L39
            java.lang.String r0 = "Still 64Bit"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r0, r9)
            goto Lcf
        L39:
            r4 = r7
        L3a:
            android.app.Application r5 = r0.f381490c
            java.lang.String r6 = "/app_x5webview/GPUCache"
            java.lang.String r9 = "/app_webview/GPUCache"
            com.tencent.mm.vfs.r6 r11 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Throwable -> L91
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L91
            r12.<init>()     // Catch: java.lang.Throwable -> L91
            java.io.File r13 = r5.getFilesDir()     // Catch: java.lang.Throwable -> L91
            java.lang.String r13 = r13.getParent()     // Catch: java.lang.Throwable -> L91
            r12.append(r13)     // Catch: java.lang.Throwable -> L91
            r12.append(r9)     // Catch: java.lang.Throwable -> L91
            java.lang.String r9 = r12.toString()     // Catch: java.lang.Throwable -> L91
            r11.<init>(r9)     // Catch: java.lang.Throwable -> L91
            vk4.a.a(r11)     // Catch: java.lang.Throwable -> L91
            com.tencent.mm.vfs.r6 r9 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Throwable -> L91
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L91
            r11.<init>()     // Catch: java.lang.Throwable -> L91
            java.io.File r12 = r5.getFilesDir()     // Catch: java.lang.Throwable -> L91
            java.lang.String r12 = r12.getParent()     // Catch: java.lang.Throwable -> L91
            r11.append(r12)     // Catch: java.lang.Throwable -> L91
            r11.append(r6)     // Catch: java.lang.Throwable -> L91
            java.lang.String r6 = r11.toString()     // Catch: java.lang.Throwable -> L91
            r9.<init>(r6)     // Catch: java.lang.Throwable -> L91
            vk4.a.a(r9)     // Catch: java.lang.Throwable -> L91
            java.lang.String r6 = "WebViewChromiumPrefs"
            android.content.SharedPreferences r5 = r5.getSharedPreferences(r6, r3)     // Catch: java.lang.Throwable -> L91
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch: java.lang.Throwable -> L91
            android.content.SharedPreferences$Editor r5 = r5.clear()     // Catch: java.lang.Throwable -> L91
            r5.apply()     // Catch: java.lang.Throwable -> L91
            r3 = r7
            goto L9b
        L91:
            r5 = move-exception
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.String r7 = "MicroMsg.ABI64WebViewCompat"
            java.lang.String r9 = ""
            com.tencent.mm.sdk.platformtools.m2.n(r7, r5, r9, r6)
        L9b:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "result %s"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r6, r5)
            if (r3 == 0) goto Lb6
            android.content.SharedPreferences$Editor r1 = r1.edit()
            android.content.SharedPreferences$Editor r1 = r1.putInt(r2, r8)
            r1.commit()
        Lb6:
            if (r4 == 0) goto Lbb
            r1 = 8
            goto Lbd
        Lbb:
            r1 = 9
        Lbd:
            boolean r0 = r0.a()
            if (r0 == 0) goto Lcf
            rg0.j1 r0 = rg0.j1.i()
            vi4.p r2 = new vi4.p
            r2.<init>(r1)
            r0.c(r2)
        Lcf:
            java.util.HashMap r0 = r14.f443306d
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: zb0.n1.p5():java.util.HashMap");
    }
}
