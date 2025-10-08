package yt4;

import java.lang.reflect.InvocationHandler;

/* loaded from: classes8.dex */
public final class h implements InvocationHandler {

    /* renamed from: a */
    public final Object f439622a;

    public h(Object originObject) {
        kotlin.jvm.internal.o.g(originObject, "originObject");
        this.f439622a = originObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0033  */
    @Override // java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r9, java.lang.reflect.Method r10, java.lang.Object[] r11) {
        /*
            r8 = this;
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "[contentProvider], method:"
            r9.<init>(r0)
            r0 = 0
            if (r10 == 0) goto Lf
            java.lang.String r1 = r10.getName()
            goto L10
        Lf:
            r1 = r0
        L10:
            r9.append(r1)
            java.lang.String r1 = ", args:"
            r9.append(r1)
            r9.append(r11)
            java.lang.String r9 = r9.toString()
            java.lang.String r1 = "Kenneth-methodCall"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r9, r0)
            r9 = 1
            r1 = 0
            if (r11 == 0) goto L33
            int r2 = r11.length
            if (r2 != 0) goto L2d
            r2 = r9
            goto L2e
        L2d:
            r2 = r1
        L2e:
            r2 = r2 ^ r9
            if (r2 != r9) goto L33
            r2 = r9
            goto L34
        L33:
            r2 = r1
        L34:
            if (r2 == 0) goto L38
            r2 = r11
            goto L39
        L38:
            r2 = r0
        L39:
            if (r2 == 0) goto L56
            int r3 = r2.length
            r4 = r1
            r5 = r4
        L3e:
            if (r4 >= r3) goto L57
            r6 = r2[r4]
            boolean r7 = r6 instanceof android.net.Uri
            if (r7 == 0) goto L53
            java.lang.String r7 = "external"
            android.net.Uri r7 = android.provider.MediaStore.Files.getContentUri(r7)
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)
            if (r6 == 0) goto L53
            r5 = r9
        L53:
            int r4 = r4 + 1
            goto L3e
        L56:
            r5 = r1
        L57:
            java.lang.String r9 = "invoke method catch err:"
            java.lang.String r2 = "ContentProviderHooker"
            java.lang.Object r3 = r8.f439622a
            if (r5 == 0) goto L98
            fu4.t r4 = fu4.t.f233727a
            r5 = 2
            java.lang.String r6 = "queryMedia"
            boolean r4 = fu4.t.b(r4, r6, r0, r5, r0)
            if (r4 == 0) goto L6b
            return r0
        L6b:
            if (r11 != 0) goto L78
            if (r10 == 0) goto L97
            java.lang.Object[] r11 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L76
            java.lang.Object r0 = r10.invoke(r3, r11)     // Catch: java.lang.Throwable -> L76
            goto L97
        L76:
            r10 = move-exception
            goto L84
        L78:
            if (r10 == 0) goto L97
            int r1 = r11.length     // Catch: java.lang.Throwable -> L76
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r1)     // Catch: java.lang.Throwable -> L76
            java.lang.Object r0 = r10.invoke(r3, r11)     // Catch: java.lang.Throwable -> L76
            goto L97
        L84:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r9)
            java.lang.String r9 = r10.getMessage()
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r9, r0)
        L97:
            return r0
        L98:
            if (r11 != 0) goto La5
            if (r10 == 0) goto Lc4
            java.lang.Object[] r11 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> La3
            java.lang.Object r0 = r10.invoke(r3, r11)     // Catch: java.lang.Throwable -> La3
            goto Lc4
        La3:
            r10 = move-exception
            goto Lb1
        La5:
            if (r10 == 0) goto Lc4
            int r1 = r11.length     // Catch: java.lang.Throwable -> La3
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r1)     // Catch: java.lang.Throwable -> La3
            java.lang.Object r0 = r10.invoke(r3, r11)     // Catch: java.lang.Throwable -> La3
            goto Lc4
        Lb1:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r9)
            java.lang.String r9 = r10.getMessage()
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r9, r0)
        Lc4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: yt4.h.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
    }
}
