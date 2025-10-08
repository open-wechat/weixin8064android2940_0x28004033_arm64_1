package yj;

/* loaded from: classes9.dex */
public final class p implements Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public final int f437153d;

    public p(byte[] bArr) {
        int i16 = (bArr[1] << 8) & 65280;
        this.f437153d = i16;
        this.f437153d = i16 + (bArr[0] & 255);
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof p) && this.f437153d == ((p) obj).f437153d;
    }

    public int hashCode() {
        return this.f437153d;
    }

    public p(int i16) {
        this.f437153d = i16;
    }
}
