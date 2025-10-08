package yj;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    public static final long f437122b = -1600969123;

    /* renamed from: a, reason: collision with root package name */
    public final int f437123a;

    public a(int i16) {
        this.f437123a = 0;
        this.f437123a = i16;
    }

    public static a a(byte[] bArr) {
        if (bArr.length == 8) {
            long j16 = 0;
            for (int i16 = 0; i16 < bArr.length; i16++) {
                j16 |= (bArr[i16] & 255) << (i16 * 8);
            }
            if ((j16 >> 32) == f437122b) {
                return new a((int) j16);
            }
        }
        return null;
    }
}
