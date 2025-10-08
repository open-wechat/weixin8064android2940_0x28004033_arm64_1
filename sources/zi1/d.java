package zi1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class d {

    /* renamed from: a */
    public final p f444959a = new p();

    /* renamed from: b */
    public final q f444960b = new q();

    public boolean a(byte[] bArr) {
        if (x8.M0(bArr)) {
            m2.e("MicroMsg.exdevice.IBeaconProtocal", "dataIn is null or nil", null);
            return false;
        }
        ew1.a aVar = new ew1.a(bArr.length);
        aVar.b(bArr, 0, bArr.length);
        boolean zA = this.f444959a.a(aVar);
        return !zA ? zA : this.f444960b.a(aVar);
    }
}
