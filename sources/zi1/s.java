package zi1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public int f445001a = -1;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f445002b = null;

    public boolean a(ew1.a aVar) {
        if (aVar != null) {
            aVar.f224347b.position();
            if (aVar.f224347b.position() != 0) {
                byte[] bArr = new byte[1];
                aVar.a(bArr, 0, 1);
                byte b16 = bArr[0];
                int i16 = b16 + 1;
                aVar.f224347b.position();
                if (i16 > aVar.f224347b.position()) {
                    Integer numValueOf = Integer.valueOf(b16);
                    aVar.f224347b.position();
                    m2.s("MicroMsg.exdevice.TLVBase", "lengthInt(%d) + 1 > autoBuffer.getSize()(%d)", numValueOf, Integer.valueOf(aVar.f224347b.position()));
                    return false;
                }
                if (b16 <= 1) {
                    m2.s("MicroMsg.exdevice.TLVBase", "length(%d) <= 1", Integer.valueOf(b16));
                    return false;
                }
                this.f445001a = b16;
                aVar.a(bArr, 0, 1);
                int i17 = this.f445001a - 1;
                byte[] bArr2 = new byte[i17];
                this.f445002b = bArr2;
                aVar.a(bArr2, 0, i17);
                return b(this.f445002b);
            }
        }
        m2.s("MicroMsg.exdevice.TLVBase", "autoBuffer is null or nil", null);
        return false;
    }

    public abstract boolean b(byte[] bArr);
}
