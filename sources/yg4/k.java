package yg4;

import java.lang.reflect.Array;

/* loaded from: classes10.dex */
public class k {

    /* renamed from: c, reason: collision with root package name */
    public static final k[][] f436638c = (k[][]) Array.newInstance((Class<?>) k.class, 3, 3);

    /* renamed from: a, reason: collision with root package name */
    public final int f436639a;

    /* renamed from: b, reason: collision with root package name */
    public final int f436640b;

    static {
        for (int i16 = 0; i16 < 3; i16++) {
            for (int i17 = 0; i17 < 3; i17++) {
                f436638c[i16][i17] = new k(i16, i17);
            }
        }
    }

    public k(int i16, int i17) {
        this.f436639a = 0;
        this.f436640b = 0;
        this.f436639a = i16;
        this.f436640b = i17;
    }

    public static synchronized k a(int i16, int i17) {
        if (i16 < 0 || i16 > 2) {
            throw new IllegalArgumentException("row id should be in range [0..2]");
        }
        if (i17 < 0 || i17 > 2) {
            throw new IllegalArgumentException("col id should be in range [0..2]");
        }
        return f436638c[i16][i17];
    }

    public String toString() {
        return String.format("{row: %d, col: %d}", Integer.valueOf(this.f436639a), Integer.valueOf(this.f436640b));
    }
}
