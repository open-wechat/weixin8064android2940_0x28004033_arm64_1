package z1;

/* loaded from: classes12.dex */
public abstract class c {
    public static final String a(float f16, int i16) {
        int iMax = Math.max(i16, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f17 = f16 * fPow;
        int i17 = (int) f17;
        if (f17 - i17 >= 0.5f) {
            i17++;
        }
        float f18 = i17 / fPow;
        return iMax > 0 ? String.valueOf(f18) : String.valueOf((int) f18);
    }
}
