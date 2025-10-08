package yt4;

import android.graphics.Bitmap;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final p f439667a = new p();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f439668b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f439669c = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r11, java.lang.String r12, java.lang.Object r13, java.lang.Object[] r14, java.lang.Boolean r15) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r10 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[invokeMethod] enter, methodName:"
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r1 = ", caller:"
            r0.append(r1)
            r0.append(r13)
            java.lang.String r1 = ", args:"
            r0.append(r1)
            r0.append(r14)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ExportFileHooker"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "[invokeMethod]  clazz:"
            r0.<init>(r3)
            java.lang.Class<com.tencent.mm.platformtools.ExportFileUtil> r3 = com.tencent.mm.platformtools.ExportFileUtil.class
            r0.append(r3)
            java.lang.String r4 = ", inputClassName:"
            r0.append(r4)
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r2)
            int r11 = r12.hashCode()
            r0 = -924832793(0xffffffffc8e02be7, float:-459103.22)
            r4 = 3
            r5 = 2
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            r7 = 1
            r8 = 0
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            if (r11 == r0) goto L7d
            r0 = -806469907(0xffffffffcfee3eed, float:-7.9942026E9)
            if (r11 == r0) goto L6d
            r0 = 1159024839(0x451550c7, float:2389.0486)
            if (r11 == r0) goto L5b
            goto L85
        L5b:
            java.lang.String r11 = "exportImageImpl"
            boolean r11 = r12.equals(r11)
            if (r11 != 0) goto L64
            goto L85
        L64:
            java.lang.Class[] r11 = new java.lang.Class[r4]
            r11[r8] = r6
            r11[r7] = r9
            r11[r5] = r9
            goto L90
        L6d:
            java.lang.String r11 = "exportToPublicDownloadDirImpl"
            boolean r11 = r12.equals(r11)
            if (r11 != 0) goto L76
            goto L85
        L76:
            java.lang.Class[] r11 = new java.lang.Class[r5]
            r11[r8] = r6
            r11[r7] = r9
            goto L90
        L7d:
            java.lang.String r11 = "exportVideoImpl"
            boolean r11 = r12.equals(r11)
            if (r11 != 0) goto L88
        L85:
            java.lang.Class[] r11 = new java.lang.Class[r8]
            goto L90
        L88:
            java.lang.Class[] r11 = new java.lang.Class[r4]
            r11[r8] = r6
            r11[r7] = r9
            r11[r5] = r9
        L90:
            int r0 = r11.length
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r0)
            java.lang.Class[] r11 = (java.lang.Class[]) r11
            java.lang.reflect.Method r11 = r3.getDeclaredMethod(r12, r11)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "[invokeMethod]  method:"
            r12.<init>(r0)
            r12.append(r11)
            java.lang.String r12 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r12, r2)
            if (r11 != 0) goto Laf
            goto Lb2
        Laf:
            r11.setAccessible(r7)
        Lb2:
            if (r11 == 0) goto Lbd
            int r12 = r14.length
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r14, r12)
            java.lang.Object r2 = r11.invoke(r13, r12)
        Lbd:
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            boolean r11 = kotlin.jvm.internal.o.b(r15, r11)
            if (r11 == 0) goto Lcd
            yt4.j r11 = new yt4.j
            r11.<init>(r2)
            ah0.v.V(r11)
        Lcd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: yt4.p.a(java.lang.String, java.lang.String, java.lang.Object, java.lang.Object[], java.lang.Boolean):java.lang.Object");
    }

    public final Object b(String str, String str2, Object obj, Object[] objArr, Boolean bool) throws NoSuchMethodException, SecurityException {
        Class cls = Integer.TYPE;
        Method declaredMethod = com.tencent.mm.sdk.platformtools.x.class.getDeclaredMethod(str2, (Class[]) Arrays.copyOf(new Class[]{Bitmap.class, cls, cls, String.class, Boolean.TYPE}, 5));
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
        }
        Object objInvoke = declaredMethod != null ? declaredMethod.invoke(obj, Arrays.copyOf(objArr, objArr.length)) : null;
        if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
            ah0.v.V(new k(objInvoke));
        }
        return objInvoke;
    }
}
