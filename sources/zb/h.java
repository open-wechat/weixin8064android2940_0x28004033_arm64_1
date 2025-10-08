package zb;

import dalvik.system.BaseDexClassLoader;
import ki5.v;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.i0;

/* loaded from: classes6.dex */
public abstract class h {

    /* renamed from: a */
    public static final /* synthetic */ v[] f443247a = {i0.e(new a0(h.class, "pathList", "getPathList(Ljava/lang/ClassLoader;)Ljava/lang/Object;", 1)), i0.e(new a0(h.class, "nativeLibraryDirectories", "getNativeLibraryDirectories(Ljava/lang/Object;)Ljava/util/List;", 1)), i0.e(new a0(h.class, "systemNativeLibraryDirectories", "getSystemNativeLibraryDirectories(Ljava/lang/Object;)Ljava/util/List;", 1))};

    /* renamed from: b */
    public static final j f443248b = new j(BaseDexClassLoader.class, "pathList");

    /* renamed from: c */
    public static final j f443249c = new j("dalvik.system.DexPathList", "nativeLibraryDirectories");

    /* renamed from: d */
    public static final j f443250d = new j("dalvik.system.DexPathList", "systemNativeLibraryDirectories");

    /* JADX WARN: Removed duplicated region for block: B:37:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final oh5.l a(android.app.Application r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.ClassLoader r6 = r6.getClassLoader()
            java.lang.String r0 = "getClassLoader(...)"
            kotlin.jvm.internal.o.f(r6, r0)
            ki5.v[] r0 = zb.h.f443247a
            r1 = 0
            r2 = r0[r1]
            zb.j r3 = zb.h.f443248b
            java.lang.Object r6 = r3.a(r6, r2)
            r2 = 1
            r2 = r0[r2]
            zb.j r3 = zb.h.f443249c
            java.lang.Object r2 = r3.a(r6, r2)
            java.util.List r2 = (java.util.List) r2
            r3 = 10
            if (r2 == 0) goto L54
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = ph5.d0.q(r2, r3)
            r4.<init>(r5)
            java.util.Iterator r2 = r2.iterator()
        L35:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L49
            java.lang.Object r5 = r2.next()
            java.io.File r5 = (java.io.File) r5
            java.lang.String r5 = r5.getAbsolutePath()
            r4.add(r5)
            goto L35
        L49:
            java.lang.String[] r2 = new java.lang.String[r1]
            java.lang.Object[] r2 = r4.toArray(r2)
            java.lang.String[] r2 = (java.lang.String[]) r2
            if (r2 == 0) goto L54
            goto L56
        L54:
            java.lang.String[] r2 = new java.lang.String[r1]
        L56:
            r4 = 2
            r0 = r0[r4]
            zb.j r4 = zb.h.f443250d
            java.lang.Object r6 = r4.a(r6, r0)
            java.util.List r6 = (java.util.List) r6
            if (r6 == 0) goto L8f
            java.util.ArrayList r0 = new java.util.ArrayList
            int r3 = ph5.d0.q(r6, r3)
            r0.<init>(r3)
            java.util.Iterator r6 = r6.iterator()
        L70:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L84
            java.lang.Object r3 = r6.next()
            java.io.File r3 = (java.io.File) r3
            java.lang.String r3 = r3.getAbsolutePath()
            r0.add(r3)
            goto L70
        L84:
            java.lang.String[] r6 = new java.lang.String[r1]
            java.lang.Object[] r6 = r0.toArray(r6)
            java.lang.String[] r6 = (java.lang.String[]) r6
            if (r6 == 0) goto L8f
            goto L91
        L8f:
            java.lang.String[] r6 = new java.lang.String[r1]
        L91:
            oh5.l r0 = new oh5.l
            r0.<init>(r2, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: zb.h.a(android.app.Application):oh5.l");
    }
}
