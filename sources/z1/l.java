package z1;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public abstract class l {
    public static final long a(float f16, float f17) {
        long jFloatToIntBits = (Float.floatToIntBits(f17) & KeyboardMap.kValueMask) | (Float.floatToIntBits(f16) << 32);
        int i16 = k.f441027d;
        return jFloatToIntBits;
    }

    public static final long b(long j16) {
        return f.a(k.d(j16) / 2.0f, k.b(j16) / 2.0f);
    }
}
