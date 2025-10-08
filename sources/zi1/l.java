package zi1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.UUID;

/* loaded from: classes10.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UUID f444968d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f444969e;

    public l(o oVar, UUID uuid) {
        this.f444969e = oVar;
        this.f444968d = uuid;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        o oVar = this.f444969e;
        oVar.getClass();
        m2.j("MicroMsg.exdevice.IBeaconServer", "stopRanging", null);
        UUID uuid = this.f444968d;
        if (uuid == null) {
            m2.e("MicroMsg.exdevice.IBeaconServer", "error parameter: aUUID is null", null);
            z16 = false;
        } else {
            oVar.f444982f.remove(uuid);
            oVar.e();
            z16 = true;
        }
        if (z16) {
            return;
        }
        m2.e("MicroMsg.exdevice.IBeaconServer", "stopRanging failed!!!", null);
    }
}
