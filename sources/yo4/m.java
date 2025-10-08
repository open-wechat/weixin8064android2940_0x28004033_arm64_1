package yo4;

/* loaded from: classes7.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final float f438234a;

    /* renamed from: b, reason: collision with root package name */
    public final float f438235b;

    /* renamed from: c, reason: collision with root package name */
    public final int f438236c;

    /* renamed from: d, reason: collision with root package name */
    public final long f438237d;

    public m(long j16, float f16, float f17, int i16, int i17) {
        this.f438234a = f16;
        this.f438235b = f17;
        this.f438236c = i16;
        this.f438237d = j16;
    }

    public String toString() {
        return String.format("%d-%d-%d", Integer.valueOf((int) (this.f438234a * 1000000.0f)), Integer.valueOf((int) (this.f438235b * 1000000.0f)), Integer.valueOf(this.f438236c));
    }
}
