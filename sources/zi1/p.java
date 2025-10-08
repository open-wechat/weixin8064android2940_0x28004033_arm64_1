package zi1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class p extends s {
    @Override // zi1.s
    public boolean b(byte[] bArr) {
        if (x8.M0(bArr)) {
            m2.e("MicroMsg.exdevice.IBeaconTLVSectionA", "valueByte is null or nil", null);
            return false;
        }
        if (2 != this.f445001a) {
            return false;
        }
        byte b16 = bArr[0];
        return true;
    }
}
