package z1;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public final class k {

    /* renamed from: b */
    public static final long f441025b = l.a(0.0f, 0.0f);

    /* renamed from: c */
    public static final long f441026c = l.a(Float.NaN, Float.NaN);

    /* renamed from: d */
    public static final /* synthetic */ int f441027d = 0;

    /* renamed from: a */
    public final long f441028a;

    public /* synthetic */ k(long j16) {
        this.f441028a = j16;
    }

    public static final boolean a(long j16, long j17) {
        return j16 == j17;
    }

    public static final float b(long j16) {
        if (j16 != f441026c) {
            return Float.intBitsToFloat((int) (j16 & KeyboardMap.kValueMask));
        }
        throw new IllegalStateException("Size is unspecified".toString());
    }

    public static final float c(long j16) {
        return Math.min(Math.abs(d(j16)), Math.abs(b(j16)));
    }

    public static final float d(long j16) {
        if (j16 != f441026c) {
            return Float.intBitsToFloat((int) (j16 >> 32));
        }
        throw new IllegalStateException("Size is unspecified".toString());
    }

    public static final boolean e(long j16) {
        return d(j16) <= 0.0f || b(j16) <= 0.0f;
    }

    public static String f(long j16) {
        if (!(j16 != f441026c)) {
            return "Size.Unspecified";
        }
        return "Size(" + c.a(d(j16), 1) + ", " + c.a(b(j16), 1) + ')';
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f441028a == ((k) obj).f441028a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f441028a);
    }

    public String toString() {
        return f(this.f441028a);
    }
}
