package z1;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: b */
    public static final long f441007b = f.a(0.0f, 0.0f);

    /* renamed from: c */
    public static final long f441008c = f.a(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: d */
    public static final long f441009d = f.a(Float.NaN, Float.NaN);

    /* renamed from: e */
    public static final /* synthetic */ int f441010e = 0;

    /* renamed from: a */
    public final long f441011a;

    public /* synthetic */ e(long j16) {
        this.f441011a = j16;
    }

    public static final boolean a(long j16, long j17) {
        return j16 == j17;
    }

    public static final float b(long j16) {
        return (float) Math.sqrt((c(j16) * c(j16)) + (d(j16) * d(j16)));
    }

    public static final float c(long j16) {
        if (j16 != f441009d) {
            return Float.intBitsToFloat((int) (j16 >> 32));
        }
        throw new IllegalStateException("Offset is unspecified".toString());
    }

    public static final float d(long j16) {
        if (j16 != f441009d) {
            return Float.intBitsToFloat((int) (j16 & KeyboardMap.kValueMask));
        }
        throw new IllegalStateException("Offset is unspecified".toString());
    }

    public static final long e(long j16, long j17) {
        return f.a(c(j16) - c(j17), d(j16) - d(j17));
    }

    public static final long f(long j16, long j17) {
        return f.a(c(j16) + c(j17), d(j16) + d(j17));
    }

    public static final long g(long j16, float f16) {
        return f.a(c(j16) * f16, d(j16) * f16);
    }

    public static String h(long j16) {
        if (!f.c(j16)) {
            return "Offset.Unspecified";
        }
        return "Offset(" + c.a(c(j16), 1) + ", " + c.a(d(j16), 1) + ')';
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f441011a == ((e) obj).f441011a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f441011a);
    }

    public String toString() {
        return h(this.f441011a);
    }
}
