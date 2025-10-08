package y91;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public abstract class c implements e {

    /* renamed from: d, reason: collision with root package name */
    public byte[] f432962d;

    /* renamed from: a, reason: collision with root package name */
    public d f432959a = null;

    /* renamed from: b, reason: collision with root package name */
    public int f432960b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f432961c = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f432963e = 0;

    public void b(byte[] bArr, int i16, boolean z16) {
        if (this.f432959a == null) {
            m2.e("MicroMsg.Record.AudioEncoder", "mEncodeListener is null, return", null);
            return;
        }
        int i17 = this.f432961c;
        if (i17 == 0.0d) {
            m2.e("MicroMsg.Record.AudioEncoder", "no frameSize, return", null);
            return;
        }
        if (i16 > i17) {
            m2.s("MicroMsg.Record.AudioEncoder", "buffSize:%d frameSize:%d, buffSize > frameSize ", Integer.valueOf(i16), Integer.valueOf(this.f432961c));
        }
        int i18 = this.f432963e;
        int i19 = i18 + i16;
        if (i19 >= this.f432961c && bArr != null) {
            if (i19 > this.f432962d.length) {
                m2.j("MicroMsg.Record.AudioEncoder", "expand the end codeBuffer:%d", Integer.valueOf(i19));
                byte[] bArr2 = this.f432962d;
                byte[] bArr3 = new byte[i19];
                this.f432962d = bArr3;
                System.arraycopy(bArr2, 0, bArr3, 0, this.f432963e);
            }
            System.arraycopy(bArr, 0, this.f432962d, this.f432963e, i16);
            this.f432959a.a(this.f432962d, i19, false);
            this.f432963e = 0;
        } else if (bArr != null) {
            System.arraycopy(bArr, 0, this.f432962d, i18, i16);
            this.f432963e = i19;
        }
        if (z16) {
            m2.j("MicroMsg.Record.AudioEncoder", "isEnd is true, flush the buffer, bufferedSize:%d", Integer.valueOf(this.f432963e));
            this.f432959a.a(this.f432962d, this.f432963e, z16);
            this.f432963e = 0;
        }
    }

    public void c(double d16) {
        this.f432961c = (int) (1024.0d * d16);
        m2.j("MicroMsg.Record.AudioEncoder", "setEncodeBuffFrameSize frameKbSize:%b frameByteSize:%d", Double.valueOf(d16), Integer.valueOf(this.f432961c));
        this.f432962d = new byte[this.f432961c];
    }

    public void d(int i16) {
        m2.j("MicroMsg.Record.AudioEncoder", "mMinBufferSize:%d", Integer.valueOf(this.f432960b));
        this.f432960b = i16;
    }
}
