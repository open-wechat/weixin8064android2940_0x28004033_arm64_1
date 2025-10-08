package z1;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public abstract class f {
    public static final long a(float f16, float f17) {
        long jFloatToIntBits = (Float.floatToIntBits(f17) & KeyboardMap.kValueMask) | (Float.floatToIntBits(f16) << 32);
        int i16 = e.f441010e;
        return jFloatToIntBits;
    }

    public static final boolean b(long j16) {
        float fC = e.c(j16);
        if ((Float.isInfinite(fC) || Float.isNaN(fC)) ? false : true) {
            float fD = e.d(j16);
            if ((Float.isInfinite(fD) || Float.isNaN(fD)) ? false : true) {
                return true;
            }
        }
        return false;
    }

    public static final boolean c(long j16) {
        int i16 = e.f441010e;
        return j16 != e.f441009d;
    }
}
