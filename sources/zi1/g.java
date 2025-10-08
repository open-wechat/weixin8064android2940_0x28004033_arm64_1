package zi1;

import android.bluetooth.BluetoothAdapter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class g implements d4 {

    /* renamed from: d */
    public final /* synthetic */ o f444963d;

    public g(o oVar) {
        this.f444963d = oVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        Boolean boolValueOf;
        o oVar = this.f444963d;
        if (oVar.f444982f.size() > 0) {
            if (oVar.f444984h != null) {
                m2.j("MicroMsg.exdevice.IBeaconServer", "[BluetoothTrace] start scan", null);
                m2.n("MicroMsg.exdevice.IBeaconServer", new Throwable(), "[BluetoothTrace] ble scan stacktrace", new Object[0]);
                BluetoothAdapter bluetoothAdapter = oVar.f444984h;
                ArrayList arrayList = new ArrayList();
                arrayList.add(oVar);
                Collections.reverse(arrayList);
                boolValueOf = Boolean.valueOf(((Boolean) ie0.a.k(bluetoothAdapter, arrayList.toArray(), "com/tencent/mm/plugin/bluetooth/sdk/IBeacon/IBeaconServer", "startScan4SelfAdaption", "()Ljava/lang/Boolean;", "android/bluetooth/BluetoothAdapter", "startLeScan", "(Landroid/bluetooth/BluetoothAdapter$LeScanCallback;)Z")).booleanValue());
            } else {
                boolValueOf = Boolean.FALSE;
            }
            boolValueOf.booleanValue();
            boolean z16 = a3.f181960a.getSharedPreferences("com.tencent.mm_exdevice_ibeacon_isNewScanning", 4).getBoolean("isNewScanning", false);
            o.f444979x = z16;
            if (!z16) {
                if (!oVar.f444993t.e()) {
                    oVar.f444993t.d();
                }
                if (!oVar.f444992s.e()) {
                    oVar.f444992s.d();
                }
            }
        }
        return false;
    }
}
