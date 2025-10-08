package zi1;

import android.bluetooth.BluetoothDevice;

/* loaded from: classes10.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f444974d;

    /* renamed from: e */
    public final /* synthetic */ BluetoothDevice f444975e;

    /* renamed from: f */
    public final /* synthetic */ d f444976f;

    /* renamed from: g */
    public final /* synthetic */ o f444977g;

    public n(o oVar, int i16, BluetoothDevice bluetoothDevice, d dVar) {
        this.f444977g = oVar;
        this.f444974d = i16;
        this.f444975e = bluetoothDevice;
        this.f444976f = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f444977g.f444980d.a(null, this.f444974d, this.f444975e.getAddress(), this.f444976f);
    }
}
