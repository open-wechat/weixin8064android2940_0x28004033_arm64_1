package z1;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public abstract class b {
    public static final long a(float f16, float f17) {
        long jFloatToIntBits = (Float.floatToIntBits(f17) & KeyboardMap.kValueMask) | (Float.floatToIntBits(f16) << 32);
        int i16 = a.f441002b;
        return jFloatToIntBits;
    }

    public static /* synthetic */ long b(float f16, float f17, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            f17 = f16;
        }
        return a(f16, f17);
    }
}
