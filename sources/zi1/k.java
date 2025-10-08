package zi1;

import android.bluetooth.BluetoothAdapter;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;

/* loaded from: classes10.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UUID f444966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f444967e;

    public k(o oVar, UUID uuid) {
        this.f444967e = oVar;
        this.f444966d = uuid;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f444967e;
        UUID uuid = this.f444966d;
        oVar.getClass();
        m2.j("MicroMsg.exdevice.IBeaconServer", "startRanging", null);
        boolean z16 = false;
        if (uuid == null) {
            m2.e("MicroMsg.exdevice.IBeaconServer", "error parameter: aUUID is null", null);
        } else {
            if (!oVar.f444982f.contains(uuid)) {
                oVar.f444982f.add(uuid);
            }
            synchronized (oVar) {
                if (oVar.f444994u.e()) {
                    oVar.f444994u.c(2000L, 2000L);
                }
                if (o.f444979x && oVar.f444993t.e()) {
                    oVar.f444993t.c(10000L, 10000L);
                }
                if (oVar.f444995v.e()) {
                    if (o.f444979x) {
                        oVar.f444995v.c(1800000L, 1800000L);
                    } else {
                        oVar.f444995v.c(120000L, 120000L);
                    }
                }
                if (!o.f444978w) {
                    oVar.f444986m = true;
                    m2.j("MicroMsg.exdevice.IBeaconServer", "[BluetoothTrace] start scan", null);
                    m2.n("MicroMsg.exdevice.IBeaconServer", new Throwable(), "[BluetoothTrace] ble scan stacktrace", new Object[0]);
                    BluetoothAdapter bluetoothAdapter = oVar.f444984h;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(oVar);
                    Collections.reverse(arrayList);
                    Boolean boolValueOf = Boolean.valueOf(((Boolean) ie0.a.k(bluetoothAdapter, arrayList.toArray(), "com/tencent/mm/plugin/bluetooth/sdk/IBeacon/IBeaconServer", "startScan", "()V", "android/bluetooth/BluetoothAdapter", "startLeScan", "(Landroid/bluetooth/BluetoothAdapter$LeScanCallback;)Z")).booleanValue());
                    if (boolValueOf.booleanValue() || o.f444978w) {
                        oVar.f444983g = true;
                        o.f444978w = true;
                        m2.j("MicroMsg.exdevice.IBeaconServer", "[shakezb]start ibeacon range successful", null);
                    } else {
                        int i16 = 0;
                        while (!boolValueOf.booleanValue() && i16 < 3 && !o.f444978w) {
                            i16++;
                            oVar.f444984h.stopLeScan(oVar);
                            m2.e("MicroMsg.exdevice.IBeaconServer", "start IBEACON BLE scan failed,retry no " + i16 + " time", null);
                            m2.j("MicroMsg.exdevice.IBeaconServer", "[BluetoothTrace] start scan", null);
                            m2.n("MicroMsg.exdevice.IBeaconServer", new Throwable(), "[BluetoothTrace] ble scan stacktrace", new Object[0]);
                            BluetoothAdapter bluetoothAdapter2 = oVar.f444984h;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(oVar);
                            Collections.reverse(arrayList2);
                            boolValueOf = Boolean.valueOf(((Boolean) ie0.a.k(bluetoothAdapter2, arrayList2.toArray(), "com/tencent/mm/plugin/bluetooth/sdk/IBeacon/IBeaconServer", "startScan", "()V", "android/bluetooth/BluetoothAdapter", "startLeScan", "(Landroid/bluetooth/BluetoothAdapter$LeScanCallback;)Z")).booleanValue());
                            if (boolValueOf.booleanValue()) {
                                o.f444978w = true;
                                oVar.f444983g = true;
                                m2.j("MicroMsg.exdevice.IBeaconServer", "[shakezb]start ibeacon range successful", null);
                            }
                        }
                    }
                }
            }
            z16 = true;
        }
        if (z16) {
            return;
        }
        m2.e("MicroMsg.exdevice.IBeaconServer", "startRanging failed!!!", null);
    }
}
