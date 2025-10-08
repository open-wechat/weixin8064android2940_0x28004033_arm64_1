package yv1;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.hardware.input.InputManager;
import android.os.Build;
import android.view.InputDevice;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes10.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f439937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f439938e;

    public n(p pVar, long j16) {
        this.f439937d = pVar;
        this.f439938e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String name;
        boolean zB;
        p pVar = this.f439937d;
        long j16 = this.f439938e;
        nh5.a.g(null, pVar.f439950d.containsKey(Long.valueOf(j16)));
        dj1.n nVar = pVar.f439947a;
        int iIntValue = ((Integer) pVar.f439950d.get(Long.valueOf(j16))).intValue();
        nVar.getClass();
        m2.j("MicroMsg.exdevice.BluetoothSDKManager", "***connect*** aSessionId = " + j16 + " aBluetoothVersion = " + iIntValue, null);
        boolean z16 = true;
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                nh5.a.g(null, false);
            } else {
                cj1.e eVar = nVar.f211906c;
                if (eVar == null) {
                    m2.e("MicroMsg.exdevice.BluetoothSDKManager", "mMrgBC == null", null);
                } else {
                    m2.j("MicroMsg.exdevice.BluetoothChatManager", "connect, session id = %d, secure = %s", Long.valueOf(j16), String.valueOf(true));
                    nh5.a.g(null, eVar.f23999g);
                    if (!eVar.a()) {
                        m2.e("MicroMsg.exdevice.BluetoothChatManager", "BC Unsupport!!!", null);
                    } else if (ej1.a.b() || Build.VERSION.SDK_INT < 31) {
                        cj1.f fVar = (cj1.f) eVar.f23995c.get(Long.valueOf(j16));
                        nh5.a.g(null, fVar != null);
                        fVar.getClass();
                        m2.j("MicroMsg.exdevice.BluetoothChatSession", "connect", null);
                        long j17 = fVar.f24002b;
                        BluetoothDevice bluetoothDevice = fVar.f24006f;
                        if (bluetoothDevice == null) {
                            m2.e("MicroMsg.exdevice.BluetoothChatSession", "Can not found remote device(" + ew1.i.f(fVar.f24001a) + ")", null);
                            eVar.f23993a.b(j17, 7, "Device not found");
                        } else {
                            cj1.h hVar = fVar.f24003c;
                            if (hVar != null) {
                                hVar.a();
                                fVar.f24003c = null;
                            }
                            cj1.h hVar2 = new cj1.h(fVar, eVar, bluetoothDevice, true);
                            fVar.f24003c = hVar2;
                            m2.j("MicroMsg.exdevice.ConnectThread", "------connect------", null);
                            q3 q3Var = hVar2.f24014g;
                            if (!q3Var.sendMessage(q3Var.obtainMessage(0))) {
                                m2.e("MicroMsg.exdevice.ConnectThread", "sendMessage = %d failed!!!", 0);
                                eVar.f23993a.a(j17, false);
                            }
                        }
                    } else {
                        m2.e("MicroMsg.exdevice.BluetoothChatManager", "BC ConnectPermission is disabled", null);
                    }
                }
            }
            z16 = false;
        } else {
            aj1.j jVar = nVar.f211905b;
            if (jVar == null) {
                m2.e("MicroMsg.exdevice.BluetoothSDKManager", "mMrgBLE == null", null);
            } else {
                m2.j("MicroMsg.exdevice.BluetoothLEManager", "------connect------ sessionId = %d ", Long.valueOf(j16));
                nh5.a.g(null, jVar.f3914g);
                if (!jVar.c()) {
                    m2.e("MicroMsg.exdevice.BluetoothLEManager", "BLE Unsupport", null);
                } else if (ej1.a.b() || Build.VERSION.SDK_INT < 31) {
                    aj1.t tVar = (aj1.t) jVar.f3910c.get(String.valueOf(j16));
                    nh5.a.g(null, tVar != null);
                    BluetoothManager bluetoothManager = (BluetoothManager) jVar.f3909b.getSystemService("bluetooth");
                    if (bluetoothManager == null) {
                        m2.e("MicroMsg.exdevice.BluetoothLEManager", "null == bluetoothManager", null);
                    } else {
                        List<BluetoothDevice> connectedDevices = bluetoothManager.getConnectedDevices(8);
                        if (connectedDevices == null) {
                            m2.j("MicroMsg.exdevice.BluetoothLEManager", "null == list, may be no device is connected phone now", null);
                        } else {
                            Iterator<BluetoothDevice> it = connectedDevices.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    BluetoothDevice next = it.next();
                                    long jH = ew1.i.h(next.getAddress());
                                    m2.j("MicroMsg.exdevice.BluetoothLEManager", "get connected device: mac = %s, long of mac =%d, name = %s", next.getAddress(), Long.valueOf(jH), next.getName());
                                    if (j16 == jH) {
                                        m2.j("MicroMsg.exdevice.BluetoothLEManager", "This device is connected to phone now, start connecting without scan...", null);
                                        zB = tVar.b();
                                        break;
                                    }
                                } else {
                                    String str = Build.VERSION.RELEASE;
                                    m2.j("MicroMsg.exdevice.BluetoothLEManager", "Android version realse code: %s", str);
                                    if (!eo.h.c(23) || l2.a() || str.equalsIgnoreCase("6.0") || str.equalsIgnoreCase("6.0.0")) {
                                        Set<BluetoothDevice> bondedDevices = bluetoothManager.getAdapter().getBondedDevices();
                                        if (bondedDevices != null) {
                                            Iterator<BluetoothDevice> it5 = bondedDevices.iterator();
                                            loop1: while (true) {
                                                if (!it5.hasNext()) {
                                                    break;
                                                }
                                                BluetoothDevice next2 = it5.next();
                                                long jH2 = ew1.i.h(next2.getAddress());
                                                m2.j("MicroMsg.exdevice.BluetoothLEManager", "get paired device: mac = %s, long of mac =%d, name = %s", next2.getAddress(), Long.valueOf(jH2), next2.getName());
                                                if (j16 == jH2) {
                                                    m2.j("MicroMsg.exdevice.BluetoothLEManager", "This HID device is paired to phone now, check if it is connected...", null);
                                                    InputManager inputManager = (InputManager) jVar.f3909b.getSystemService("input");
                                                    int[] inputDeviceIds = inputManager.getInputDeviceIds();
                                                    if (inputDeviceIds == null) {
                                                        m2.j("MicroMsg.exdevice.BluetoothLEManager", "get input devices failed", null);
                                                        break;
                                                    }
                                                    for (int i16 : inputDeviceIds) {
                                                        InputDevice inputDevice = inputManager.getInputDevice(i16);
                                                        if (inputDevice != null && (name = inputDevice.getName()) != null && name.equals(next2.getName())) {
                                                            m2.j("MicroMsg.exdevice.BluetoothLEManager", "This HID deivce has connected to phone as a input device", null);
                                                            zB = tVar.b();
                                                            break loop1;
                                                        }
                                                    }
                                                    m2.j("MicroMsg.exdevice.BluetoothLEManager", "This HID device hasn't been connected...", null);
                                                }
                                            }
                                        } else {
                                            m2.j("MicroMsg.exdevice.BluetoothLEManager", "null == pairedDevices,get paired devices failed", null);
                                        }
                                    } else {
                                        zB = tVar.b();
                                    }
                                }
                            }
                            z16 = zB;
                        }
                    }
                    jVar.f3917j.add(Long.valueOf(j16));
                    zB = jVar.d(true, new int[0]);
                    z16 = zB;
                } else {
                    m2.e("MicroMsg.exdevice.BluetoothLEManager", "BLE ConnectPermission is disabled", null);
                }
            }
            z16 = false;
        }
        if (!z16) {
            m2.e("MicroMsg.exdevice.BluetoothSDKAdapter", "mBTSDKMrg.connect failed!!!", null);
            pVar.c(j16, false);
        }
        if (z16) {
            return;
        }
        m2.e("MicroMsg.exdevice.BluetoothSDKAdapter", "instance.connectImp failed!!!", null);
    }
}
