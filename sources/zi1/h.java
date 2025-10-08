package zi1;

import android.bluetooth.BluetoothAdapter;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class h implements d4 {

    /* renamed from: d */
    public final /* synthetic */ o f444964d;

    public h(o oVar) {
        this.f444964d = oVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        o oVar = this.f444964d;
        if (oVar.f444982f.size() <= 0) {
            return false;
        }
        BluetoothAdapter bluetoothAdapter = oVar.f444984h;
        if (bluetoothAdapter != null) {
            bluetoothAdapter.stopLeScan(oVar);
        }
        if (!oVar.f444992s.e()) {
            return true;
        }
        oVar.f444992s.c(2000L, 2000L);
        return true;
    }
}
