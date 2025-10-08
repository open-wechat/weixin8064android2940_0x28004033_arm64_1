package ym5;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: a */
    public static final Object[] f437860a = new Object[0];

    /* renamed from: b */
    public static final String[] f437861b = new String[0];

    /* renamed from: c */
    public static final int[] f437862c = new int[0];

    public static boolean a(int[] iArr, int i16) {
        int i17;
        if (iArr == null) {
            i17 = -1;
        } else {
            i17 = 0;
            while (i17 < iArr.length) {
                if (i16 == iArr[i17]) {
                    break;
                }
                i17++;
            }
            i17 = -1;
        }
        return i17 != -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(java.lang.Object[] r4, java.lang.Object r5) {
        /*
            r0 = 0
            r1 = -1
            if (r4 != 0) goto L5
            goto L32
        L5:
            if (r5 != 0) goto L13
            r5 = r0
        L8:
            int r2 = r4.length
            if (r5 >= r2) goto L32
            r2 = r4[r5]
            if (r2 != 0) goto L10
            goto L33
        L10:
            int r5 = r5 + 1
            goto L8
        L13:
            java.lang.Class r2 = r4.getClass()
            java.lang.Class r2 = r2.getComponentType()
            boolean r2 = r2.isInstance(r5)
            if (r2 == 0) goto L32
            r2 = r0
        L22:
            int r3 = r4.length
            if (r2 >= r3) goto L32
            r3 = r4[r2]
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L2f
            r5 = r2
            goto L33
        L2f:
            int r2 = r2 + 1
            goto L22
        L32:
            r5 = r1
        L33:
            if (r5 == r1) goto L36
            r0 = 1
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ym5.a.b(java.lang.Object[], java.lang.Object):boolean");
    }

    public static String c(Object obj, String str) {
        if (obj == null) {
            return str;
        }
        zm5.a aVar = new zm5.a(obj, zm5.e.f446335p);
        zm5.e eVar = aVar.f446333c;
        boolean z16 = eVar.f446337d;
        StringBuffer stringBuffer = aVar.f446331a;
        eVar.a(stringBuffer, null, obj, true);
        stringBuffer.append(eVar.f446344n);
        return aVar.toString();
    }
}
