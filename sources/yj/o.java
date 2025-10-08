package yj;

import com.tencent.wxmm.v2encoder;

/* loaded from: classes11.dex */
public final class o implements Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public final long f437152d;

    public o(byte[] bArr) {
        long j16 = (bArr[3] << 24) & 4278190080L;
        this.f437152d = j16;
        long j17 = j16 + ((bArr[2] << v2encoder.enumCODEC_vcodec2) & 16711680);
        this.f437152d = j17;
        long j18 = j17 + ((bArr[1] << 8) & 65280);
        this.f437152d = j18;
        this.f437152d = j18 + (bArr[0] & 255);
    }

    public byte[] a() {
        long j16 = this.f437152d;
        return new byte[]{(byte) (255 & j16), (byte) ((65280 & j16) >> 8), (byte) ((16711680 & j16) >> 16), (byte) ((4278190080L & j16) >> 24)};
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof o) && this.f437152d == ((o) obj).f437152d;
    }

    public int hashCode() {
        return (int) this.f437152d;
    }

    public o(long j16) {
        this.f437152d = j16;
    }
}
