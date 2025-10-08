package zi1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes10.dex */
public class q extends s {

    /* renamed from: g */
    public static final byte[] f444996g = {76, 0, 2, 21};

    /* renamed from: c */
    public byte[] f444997c = null;

    /* renamed from: d */
    public short f444998d = -1;

    /* renamed from: e */
    public short f444999e = -1;

    /* renamed from: f */
    public int f445000f = 0;

    @Override // zi1.s
    public boolean b(byte[] bArr) throws IOException {
        if (x8.M0(bArr)) {
            m2.e("MicroMsg.exdevice.IBeaconTLVSectionB", "valueByte is null or nil", null);
            return false;
        }
        if (26 != this.f445001a) {
            return false;
        }
        ew1.a aVar = new ew1.a(bArr.length);
        aVar.b(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[4];
        aVar.a(bArr2, 0, 4);
        if (!Arrays.equals(bArr2, f444996g)) {
            return false;
        }
        byte[] bArr3 = new byte[16];
        this.f444997c = bArr3;
        aVar.a(bArr3, 0, 16);
        try {
            aVar.f224347b.position();
            if (aVar.f224347b.position() <= 1) {
                throw new IOException("There is only one byte in array");
            }
            this.f444998d = aVar.f224346a.getShort();
            aVar.f224347b.position();
            if (aVar.f224347b.position() <= 1) {
                throw new IOException("There is only one byte in array");
            }
            this.f444999e = aVar.f224346a.getShort();
            byte[] bArr4 = new byte[1];
            aVar.a(bArr4, 0, 1);
            this.f445000f = bArr4[0];
            return true;
        } catch (IOException e16) {
            m2.n("MicroMsg.exdevice.IBeaconTLVSectionB", e16, "", new Object[0]);
            return false;
        }
    }
}
