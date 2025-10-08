package ye1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import ff.c0;
import ff.h1;

/* loaded from: classes10.dex */
public final class i implements ff.h {

    /* renamed from: b */
    public final ff.i f435067b;

    public i(ff.t weEffectManager) {
        ff.i h1Var;
        kotlin.jvm.internal.o.g(weEffectManager, "weEffectManager");
        if (weEffectManager instanceof y) {
            m2.s("MicroMsg.AppBrand.MakeupApplyAdapter", "weEffectManager is IWeEffectWorkaroundManager", null);
            h1Var = ((i) ((y) weEffectManager).f435110d).f435067b;
        } else {
            h1Var = new h1(weEffectManager);
        }
        this.f435067b = h1Var;
    }

    @Override // ff.i
    public void b(ff.r type, String path) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(path, "path");
        this.f435067b.b(type, path);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00aa  */
    @Override // ff.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(ff.f r10) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ye1.i.c(ff.f):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x009e  */
    @Override // ff.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(ff.d r11) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ye1.i.d(ff.d):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x008f  */
    @Override // ff.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e(ff.c r10) {
        /*
            r9 = this;
            java.lang.String r0 = "info"
            kotlin.jvm.internal.o.g(r10, r0)
            ye1.j r0 = ye1.j.f435068b
            r0.getClass()
            com.tencent.mm.vfs.r6 r1 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.r6 r2 = r0.a()
            java.lang.String r3 = r0.c(r10)
            r1.<init>(r2, r3)
            boolean r2 = r1.m()
            r3 = 1
            r4 = 0
            java.lang.String r5 = "MicroMsg.AppBrand.MakeupApplyAdapterCoreLogic"
            r6 = 0
            if (r2 != 0) goto L33
            java.lang.String r2 = r1.o()
            boolean r2 = com.tencent.mm.vfs.w6.v(r2)
            if (r2 != 0) goto L33
            java.lang.String r10 = "convert2PathImpl, create resDir fail"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r10, r6)
            goto Lcd
        L33:
            ye1.d r2 = new ye1.d
            r2.<init>()
            float r7 = r10.f228461a
            r2.f435044a = r7
            int r7 = r10.f228462b
            r2.f435045b = r7
            ff.b r7 = r10.f228463c
            int r7 = r7.f228454d
            r2.f435046c = r7
            com.tencent.mm.vfs.r6 r7 = new com.tencent.mm.vfs.r6
            java.lang.String r10 = r10.f228464d
            r7.<init>(r10)
            com.tencent.mm.vfs.r6 r10 = r0.b(r1, r7)
            if (r10 == 0) goto L58
            java.lang.String r10 = r10.getName()
            goto L59
        L58:
            r10 = r6
        L59:
            java.lang.String r0 = ""
            if (r10 != 0) goto L5e
            r10 = r0
        L5e:
            r2.f435047d = r10
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r8 = r2.f435044a
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 != 0) goto L6a
            r7 = r3
            goto L6b
        L6a:
            r7 = r4
        L6b:
            if (r7 != 0) goto L7f
            r7 = -1
            int r8 = r2.f435046c
            if (r7 == r8) goto L7f
            int r10 = r10.length()
            if (r10 <= 0) goto L7a
            r10 = r3
            goto L7b
        L7a:
            r10 = r4
        L7b:
            if (r10 == 0) goto L7f
            r10 = r3
            goto L80
        L7f:
            r10 = r4
        L80:
            if (r10 != 0) goto L8f
            java.lang.String r10 = "convert2PathImpl, flattenInfo is invalid"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r10, r6)
            java.lang.String r10 = r1.o()
            com.tencent.mm.vfs.w6.f(r10)
            goto Lcd
        L8f:
            com.tencent.mm.vfs.r6 r10 = new com.tencent.mm.vfs.r6
            java.lang.String r5 = "config.json"
            r10.<init>(r1, r5)
            java.lang.String r10 = r10.o()
            java.lang.String r5 = "getAbsolutePath(...)"
            kotlin.jvm.internal.o.f(r10, r5)
            org.json.JSONObject r2 = r2.b()     // Catch: java.lang.Exception -> Lbd
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Lbd
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.o.f(r2, r5)     // Catch: java.lang.Exception -> Lbd
            java.nio.charset.Charset r5 = wk5.c.f393260a     // Catch: java.lang.Exception -> Lbd
            byte[] r2 = r2.getBytes(r5)     // Catch: java.lang.Exception -> Lbd
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.o.f(r2, r5)     // Catch: java.lang.Exception -> Lbd
            int r5 = r2.length     // Catch: java.lang.Exception -> Lbd
            com.tencent.mm.vfs.w6.T(r10, r2, r4, r5)     // Catch: java.lang.Exception -> Lbd
            goto Lc5
        Lbd:
            r10 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[r4]
            java.lang.String r5 = "MicroMsg.BaseJsonObject"
            com.tencent.mm.sdk.platformtools.m2.n(r5, r10, r0, r2)
        Lc5:
            java.lang.String r10 = r1.o()
            java.lang.String r6 = com.tencent.mm.vfs.w6.i(r10, r4)
        Lcd:
            if (r6 == 0) goto Ld7
            ff.r r10 = ff.r.MAKEUP_BLUSHER_STICK
            ff.i r0 = r9.f435067b
            r0.b(r10, r6)
            goto Ld8
        Ld7:
            r3 = r4
        Ld8:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ye1.i.e(ff.c):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0084  */
    @Override // ff.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean g(ff.g r10) {
        /*
            r9 = this;
            java.lang.String r0 = "info"
            kotlin.jvm.internal.o.g(r10, r0)
            ye1.j r0 = ye1.j.f435068b
            r0.getClass()
            com.tencent.mm.vfs.r6 r1 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.r6 r2 = r0.a()
            java.lang.String r3 = r0.c(r10)
            r1.<init>(r2, r3)
            boolean r2 = r1.m()
            r3 = 1
            r4 = 0
            java.lang.String r5 = "MicroMsg.AppBrand.MakeupApplyAdapterCoreLogic"
            r6 = 0
            if (r2 != 0) goto L33
            java.lang.String r2 = r1.o()
            boolean r2 = com.tencent.mm.vfs.w6.v(r2)
            if (r2 != 0) goto L33
            java.lang.String r10 = "convert2PathImpl, create resDir fail"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r10, r6)
            goto Lc2
        L33:
            ye1.g r2 = new ye1.g
            r2.<init>()
            int r7 = r10.f228497a
            r2.f435057a = r7
            float r7 = r10.f228498b
            r2.f435058b = r7
            com.tencent.mm.vfs.r6 r7 = new com.tencent.mm.vfs.r6
            java.lang.String r10 = r10.f228499c
            r7.<init>(r10)
            com.tencent.mm.vfs.r6 r10 = r0.b(r1, r7)
            if (r10 == 0) goto L52
            java.lang.String r10 = r10.getName()
            goto L53
        L52:
            r10 = r6
        L53:
            java.lang.String r0 = ""
            if (r10 != 0) goto L58
            r10 = r0
        L58:
            r2.f435059c = r10
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r8 = r2.f435058b
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 != 0) goto L64
            r7 = r3
            goto L65
        L64:
            r7 = r4
        L65:
            if (r7 != 0) goto L74
            int r10 = r10.length()
            if (r10 <= 0) goto L6f
            r10 = r3
            goto L70
        L6f:
            r10 = r4
        L70:
            if (r10 == 0) goto L74
            r10 = r3
            goto L75
        L74:
            r10 = r4
        L75:
            if (r10 != 0) goto L84
            java.lang.String r10 = "convert2PathImpl, flattenInfo is invalid"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r10, r6)
            java.lang.String r10 = r1.o()
            com.tencent.mm.vfs.w6.f(r10)
            goto Lc2
        L84:
            com.tencent.mm.vfs.r6 r10 = new com.tencent.mm.vfs.r6
            java.lang.String r5 = "config.json"
            r10.<init>(r1, r5)
            java.lang.String r10 = r10.o()
            java.lang.String r5 = "getAbsolutePath(...)"
            kotlin.jvm.internal.o.f(r10, r5)
            org.json.JSONObject r2 = r2.b()     // Catch: java.lang.Exception -> Lb2
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Lb2
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.o.f(r2, r5)     // Catch: java.lang.Exception -> Lb2
            java.nio.charset.Charset r5 = wk5.c.f393260a     // Catch: java.lang.Exception -> Lb2
            byte[] r2 = r2.getBytes(r5)     // Catch: java.lang.Exception -> Lb2
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.o.f(r2, r5)     // Catch: java.lang.Exception -> Lb2
            int r5 = r2.length     // Catch: java.lang.Exception -> Lb2
            com.tencent.mm.vfs.w6.T(r10, r2, r4, r5)     // Catch: java.lang.Exception -> Lb2
            goto Lba
        Lb2:
            r10 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[r4]
            java.lang.String r5 = "MicroMsg.BaseJsonObject"
            com.tencent.mm.sdk.platformtools.m2.n(r5, r10, r0, r2)
        Lba:
            java.lang.String r10 = r1.o()
            java.lang.String r6 = com.tencent.mm.vfs.w6.i(r10, r4)
        Lc2:
            if (r6 == 0) goto Lcc
            ff.r r10 = ff.r.MAKEUP_FACE_CONTOUR
            ff.i r0 = r9.f435067b
            r0.b(r10, r6)
            goto Lcd
        Lcc:
            r3 = r4
        Lcd:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ye1.i.g(ff.g):boolean");
    }

    @Override // ff.j
    public boolean i(c0 info) {
        kotlin.jvm.internal.o.g(info, "info");
        j jVar = j.f435068b;
        jVar.getClass();
        r6 r6Var = new r6(jVar.a(), jVar.c(info));
        String strI = null;
        if (r6Var.m() || w6.v(r6Var.o())) {
            h hVar = new h();
            hVar.f435060a = info.f228466a;
            ff.y yVar = info.f228467b;
            hVar.f435061b = yVar.f228617a;
            hVar.f435062c = yVar.f228618b;
            hVar.f435063d = yVar.f228619c;
            hVar.f435064e = info.f228468c.f228440d;
            hVar.f435065f = info.f228469d;
            info.f228470e.getClass();
            hVar.f435066g = 0;
            if (((((-1.0f) > hVar.f435060a ? 1 : ((-1.0f) == hVar.f435060a ? 0 : -1)) == 0) || -1 == hVar.f435061b || -1 == hVar.f435062c || -1 == hVar.f435063d) ? false : true) {
                String strO = new r6(r6Var, "config.json").o();
                kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                try {
                    String string = hVar.b().toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    byte[] bytes = string.getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                    w6.T(strO, bytes, 0, bytes.length);
                } catch (Exception e16) {
                    m2.n("MicroMsg.BaseJsonObject", e16, "", new Object[0]);
                }
                strI = w6.i(r6Var.o(), false);
            } else {
                m2.s("MicroMsg.AppBrand.MakeupApplyAdapterCoreLogic", "convert2PathImpl, flattenInfo is invalid", null);
                w6.f(r6Var.o());
            }
        } else {
            m2.s("MicroMsg.AppBrand.MakeupApplyAdapterCoreLogic", "convert2PathImpl, create resDir fail", null);
        }
        if (strI == null) {
            return false;
        }
        this.f435067b.b(ff.r.MAKEUP_LIP_STICK, strI);
        return true;
    }
}
