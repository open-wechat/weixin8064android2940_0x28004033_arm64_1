package z0;

/* loaded from: classes12.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final p f440844a = new p();

    /* renamed from: b, reason: collision with root package name */
    public static final d f440845b = new j();

    /* renamed from: c, reason: collision with root package name */
    public static final d f440846c = new c();

    /* renamed from: d, reason: collision with root package name */
    public static final l f440847d = new k();

    /* renamed from: e, reason: collision with root package name */
    public static final l f440848e = new a();

    /* renamed from: f, reason: collision with root package name */
    public static final e f440849f = new b();

    /* renamed from: g, reason: collision with root package name */
    public static final e f440850g;

    static {
        new h();
        f440850g = new g();
        new f();
    }

    public final void a(int i16, int[] size, int[] outPosition, boolean z16) {
        kotlin.jvm.internal.o.g(size, "size");
        kotlin.jvm.internal.o.g(outPosition, "outPosition");
        int i17 = 0;
        int i18 = 0;
        for (int i19 : size) {
            i18 += i19;
        }
        float f16 = (i16 - i18) / 2;
        if (!z16) {
            int length = size.length;
            int i26 = 0;
            while (i17 < length) {
                int i27 = size[i17];
                outPosition[i26] = fi5.d.b(f16);
                f16 += i27;
                i17++;
                i26++;
            }
            return;
        }
        int length2 = size.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i28 = size[length2];
            outPosition[length2] = fi5.d.b(f16);
            f16 += i28;
        }
    }

    public final void b(int[] size, int[] outPosition, boolean z16) {
        kotlin.jvm.internal.o.g(size, "size");
        kotlin.jvm.internal.o.g(outPosition, "outPosition");
        int i16 = 0;
        if (!z16) {
            int length = size.length;
            int i17 = 0;
            int i18 = 0;
            while (i16 < length) {
                int i19 = size[i16];
                outPosition[i17] = i18;
                i18 += i19;
                i16++;
                i17++;
            }
            return;
        }
        int length2 = size.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i26 = size[length2];
            outPosition[length2] = i16;
            i16 += i26;
        }
    }

    public final void c(int i16, int[] size, int[] outPosition, boolean z16) {
        kotlin.jvm.internal.o.g(size, "size");
        kotlin.jvm.internal.o.g(outPosition, "outPosition");
        int i17 = 0;
        int i18 = 0;
        for (int i19 : size) {
            i18 += i19;
        }
        int i26 = i16 - i18;
        if (!z16) {
            int length = size.length;
            int i27 = 0;
            while (i17 < length) {
                int i28 = size[i17];
                outPosition[i27] = i26;
                i26 += i28;
                i17++;
                i27++;
            }
            return;
        }
        int length2 = size.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i29 = size[length2];
            outPosition[length2] = i26;
            i26 += i29;
        }
    }

    public final void d(int i16, int[] size, int[] outPosition, boolean z16) {
        kotlin.jvm.internal.o.g(size, "size");
        kotlin.jvm.internal.o.g(outPosition, "outPosition");
        int i17 = 0;
        int i18 = 0;
        for (int i19 : size) {
            i18 += i19;
        }
        float length = (size.length == 0) ^ true ? (i16 - i18) / size.length : 0.0f;
        float f16 = length / 2;
        if (z16) {
            for (int length2 = size.length - 1; -1 < length2; length2--) {
                int i26 = size[length2];
                outPosition[length2] = fi5.d.b(f16);
                f16 += i26 + length;
            }
            return;
        }
        int length3 = size.length;
        int i27 = 0;
        while (i17 < length3) {
            int i28 = size[i17];
            outPosition[i27] = fi5.d.b(f16);
            f16 += i28 + length;
            i17++;
            i27++;
        }
    }

    public final void e(int i16, int[] size, int[] outPosition, boolean z16) {
        kotlin.jvm.internal.o.g(size, "size");
        kotlin.jvm.internal.o.g(outPosition, "outPosition");
        int i17 = 0;
        int i18 = 0;
        for (int i19 : size) {
            i18 += i19;
        }
        float f16 = 0.0f;
        float length = size.length > 1 ? (i16 - i18) / (size.length - 1) : 0.0f;
        if (z16) {
            for (int length2 = size.length - 1; -1 < length2; length2--) {
                int i26 = size[length2];
                outPosition[length2] = fi5.d.b(f16);
                f16 += i26 + length;
            }
            return;
        }
        int length3 = size.length;
        int i27 = 0;
        while (i17 < length3) {
            int i28 = size[i17];
            outPosition[i27] = fi5.d.b(f16);
            f16 += i28 + length;
            i17++;
            i27++;
        }
    }

    public final void f(int i16, int[] size, int[] outPosition, boolean z16) {
        kotlin.jvm.internal.o.g(size, "size");
        kotlin.jvm.internal.o.g(outPosition, "outPosition");
        int i17 = 0;
        int i18 = 0;
        for (int i19 : size) {
            i18 += i19;
        }
        float length = (i16 - i18) / (size.length + 1);
        if (z16) {
            float f16 = length;
            for (int length2 = size.length - 1; -1 < length2; length2--) {
                int i26 = size[length2];
                outPosition[length2] = fi5.d.b(f16);
                f16 += i26 + length;
            }
            return;
        }
        int length3 = size.length;
        float f17 = length;
        int i27 = 0;
        while (i17 < length3) {
            int i28 = size[i17];
            outPosition[i27] = fi5.d.b(f17);
            f17 += i28 + length;
            i17++;
            i27++;
        }
    }

    public final e g(float f16) {
        return new i(f16, true, m.f440833d, null);
    }
}
