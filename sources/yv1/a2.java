package yv1;

import android.bluetooth.BluetoothAdapter;
import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.wcdb.core.Database;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes10.dex */
public final class a2 extends z implements x, zi1.a, dj1.b {

    /* renamed from: e */
    public final i f439866e;

    /* renamed from: v */
    public aj1.a0 f439880v;

    /* renamed from: f */
    public final RemoteCallbackList f439867f = new RemoteCallbackList();

    /* renamed from: g */
    public final RemoteCallbackList f439868g = new RemoteCallbackList();

    /* renamed from: h */
    public final RemoteCallbackList f439869h = new RemoteCallbackList();

    /* renamed from: i */
    public final RemoteCallbackList f439870i = new RemoteCallbackList();

    /* renamed from: m */
    public final RemoteCallbackList f439871m = new RemoteCallbackList();

    /* renamed from: n */
    public final RemoteCallbackList f439872n = new RemoteCallbackList();

    /* renamed from: o */
    public final z1 f439873o = new z1(null);

    /* renamed from: r */
    public final RemoteCallbackList f439876r = new RemoteCallbackList();

    /* renamed from: s */
    public final RemoteCallbackList f439877s = new RemoteCallbackList();

    /* renamed from: t */
    public final RemoteCallbackList f439878t = new RemoteCallbackList();

    /* renamed from: u */
    public final RemoteCallbackList f439879u = new RemoteCallbackList();

    /* renamed from: p */
    public final q3 f439874p = new o1(this, i1.a().f439917b.getSerialTag());

    /* renamed from: q */
    public final zi1.o f439875q = new zi1.o(this);

    public a2() {
        this.f439866e = null;
        this.f439866e = new i(this);
        new dj1.c(this);
        l1 l1Var = new l1(this);
        if (eo.h.c(18)) {
            this.f439880v = new aj1.a0(l1Var);
        }
    }

    @Override // yv1.a0
    public boolean Fe(long j16, int i16, j0 j0Var) {
        if (j0Var == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "callback is null", null);
            return false;
        }
        if (j16 < 0) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "Invalid device id = %d", Long.valueOf(j16));
            return false;
        }
        if (i16 != 0) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "Invalid bluetooth version = %d", Integer.valueOf(i16));
            return false;
        }
        s1 s1Var = new s1(null);
        s1Var.f439972a = j16;
        s1Var.f439973b = j0Var;
        q3 q3Var = this.f439874p;
        if (q3Var.sendMessage(q3Var.obtainMessage(7, s1Var))) {
            kv1.c.c(kv1.b.SIMPLE_BLUETOOTH_CONNECT);
            return true;
        }
        m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mHandler.sendMessage failed!!!, message what = %d", 7);
        return false;
    }

    @Override // yv1.a0
    public boolean Q7(int i16, g0 g0Var) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "---scan--- aBluetoothVersion = " + i16, null);
        if (g0Var == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "Error parameter: null == aCallback !!!", null);
            return false;
        }
        boolean zPost = this.f439874p.post(new m1(this, i16, g0Var));
        if (zPost) {
            kv1.c.c(kv1.b.SCANNING);
        }
        if (!zPost) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "scan: mHandler.post failed!!!", null);
        }
        return zPost;
    }

    @Override // yv1.a0
    public boolean Qb(long j16, int i16, j0 j0Var) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "startChannel deviceId = %d, bluetoothVersion = %d", Long.valueOf(j16), Integer.valueOf(i16));
        if (j0Var == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "null == callback", null);
            return false;
        }
        if (j16 < 0) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "Invalid device id = %d", Long.valueOf(j16));
            return false;
        }
        if (1 != i16 && i16 != 0) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "Invalid bluetooth version = %d", Integer.valueOf(i16));
            return false;
        }
        x1 x1Var = new x1(j16, i16, j0Var);
        q3 q3Var = this.f439874p;
        if (q3Var.sendMessage(q3Var.obtainMessage(3, x1Var))) {
            kv1.c.c(kv1.b.START_CHANNEL_SERVICE);
            return true;
        }
        m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mHandler.sendMessage failed!!! message what = %d", 3);
        return false;
    }

    @Override // yv1.a0
    public boolean Rd(long j16) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "stopChannel deviceId = %d", Long.valueOf(j16));
        if (j16 < 0) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "Invalid device id = %d", Long.valueOf(j16));
            return false;
        }
        q3 q3Var = this.f439874p;
        if (q3Var.sendMessage(q3Var.obtainMessage(4, Long.valueOf(j16)))) {
            kv1.c.c(kv1.b.STOP_CHANNEL_SERVICE);
            return true;
        }
        m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mHandler.sendMessage failed!!! message what = %d", 4);
        return false;
    }

    @Override // yv1.a0
    public void T5(q0 q0Var) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "registExDeviceInvokerHandler", null);
        if (!this.f439872n.register(q0Var)) {
            m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mCBListIExDeviceInvoker.register failed!!!", null);
        }
        kv1.c.c(kv1.b.INVOKE_ONCE);
    }

    @Override // yv1.a0
    public boolean W2(int i16, g0 g0Var) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "---stopScan--- aBluetoothVersion = " + i16, null);
        if (g0Var == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "Error parameter: null == aCallback", null);
            return false;
        }
        boolean zPost = this.f439874p.post(new n1(this, i16, g0Var));
        if (zPost) {
            kv1.c.c(kv1.b.STOP_SCANNING);
        }
        if (!zPost) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "stopScan: mHandler.post failed!!!", null);
        }
        return zPost;
    }

    @Override // yv1.a0
    public long Xg(w0 w0Var) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "startTask", null);
        if (w0Var == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "null == aTask", null);
            return -1L;
        }
        z1 z1Var = this.f439873o;
        if (Database.DictDefaultMatchValue == z1Var.f440009a) {
            m2.s("MicroMsg.TaskId", "TaskId Data-overrun!!!", null);
            z1Var.f440009a = 0L;
        }
        long j16 = z1Var.f440009a;
        z1Var.f440009a = 1 + j16;
        y1 y1Var = new y1(j16, w0Var);
        q3 q3Var = this.f439874p;
        if (q3Var.sendMessage(q3Var.obtainMessage(0, y1Var))) {
            kv1.c.c(kv1.b.INVOKE_ONCE);
            return j16;
        }
        m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mHandler.sendMessage failed!!! messsage what  = %d", 0);
        return -1L;
    }

    @Override // yv1.a0
    public boolean Yg(d1 d1Var) {
        if (d1Var == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "callback is null", null);
            return false;
        }
        boolean zRegister = this.f439878t.register(d1Var);
        if (!zRegister) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "simpleBluetoothRegistOnRecv error", null);
        }
        kv1.c.c(kv1.b.INVOKE_ONCE);
        return zRegister;
    }

    public final IInterface c(long j16, RemoteCallbackList remoteCallbackList, int i16) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "findCallbackbyId, Id = %d, count = %d", Long.valueOf(j16), Integer.valueOf(i16));
        for (int i17 = 0; i17 < i16; i17++) {
            HashMap map = (HashMap) remoteCallbackList.getBroadcastCookie(i17);
            if (map.containsKey(Long.valueOf(j16))) {
                return (IInterface) map.get(Long.valueOf(j16));
            }
        }
        m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "Can not find id in the callback list", null);
        return null;
    }

    @Override // yv1.a0
    public boolean c9(long j16, byte[] bArr, g1 g1Var) {
        if (0 > j16) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mac < 0", null);
            return false;
        }
        if (bArr == null || bArr.length <= 0) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "data is empty", null);
            return false;
        }
        if (g1Var == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "callback is null", null);
            return false;
        }
        w1 w1Var = new w1(null);
        w1Var.f439998a = j16;
        w1Var.f439999b = bArr;
        w1Var.f440000c = g1Var;
        q3 q3Var = this.f439874p;
        if (q3Var.sendMessage(q3Var.obtainMessage(10, w1Var))) {
            kv1.c.c(kv1.b.INVOKE_ONCE);
            return true;
        }
        m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mHandler.sendMessage failed!!!, message what = %d", 10);
        return false;
    }

    @Override // zi1.a
    public void d(double d16, zi1.b bVar) {
        RemoteCallbackList remoteCallbackList = this.f439871m;
        if (bVar == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "aContext is null", null);
            return;
        }
        zi1.q qVar = bVar.f444954a.f444960b;
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "onRangingCallback, distance = %f, uuid = %s, major = %d, minor = %d ,minor&0xFFFF = %d", Double.valueOf(d16), ew1.i.a(qVar.f444997c), Short.valueOf(qVar.f444998d), Short.valueOf(qVar.f444999e), Integer.valueOf(qVar.f444999e & 65535));
        try {
            try {
                int iBeginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i16 = 0; i16 < iBeginBroadcast; i16++) {
                    try {
                        ((z0) remoteCallbackList.getBroadcastItem(i16)).xg(d16, qVar.f444998d, qVar.f444999e, qVar.f444997c, bVar.f444955b, bVar.f444954a.f444960b.f445000f, bVar.f444956c);
                    } catch (RemoteException e16) {
                        m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mCBListIBeaconCallback.getBroadcastItem failed!!!, i = %d, (%s)", Integer.valueOf(i16), e16.toString());
                        m2.n("MicroMsg.exdevice.RemoteBTDeviceAdapter", e16, "", new Object[0]);
                    }
                }
            } catch (Exception e17) {
                m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "[shakezb] beginBroadcast fail!", e17.toString());
                m2.n("MicroMsg.exdevice.RemoteBTDeviceAdapter", e17, "", new Object[0]);
            }
        } finally {
            remoteCallbackList.finishBroadcast();
        }
    }

    @Override // yv1.a0
    public boolean df(long j16) {
        if (j16 < 0) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "Invalid device id = %d", Long.valueOf(j16));
            return false;
        }
        q3 q3Var = this.f439874p;
        if (q3Var.sendMessage(q3Var.obtainMessage(8, Long.valueOf(j16)))) {
            kv1.c.c(kv1.b.SIMPLE_BLUETOOTH_DISCONNECT);
            return true;
        }
        m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mHandler.sendMessage failed!!!, message what = %d", 8);
        return false;
    }

    public void e(long j16, int i16, int i17, int i18) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "onStateChange deviceId = " + j16 + " oldState" + i16 + " newState = " + i17 + " errCode = " + i18, null);
        q1 q1Var = new q1(null);
        q1Var.f439958a = j16;
        q1Var.f439959b = i16;
        q1Var.f439960c = i17;
        q1Var.f439961d = i18;
        q3 q3Var = this.f439874p;
        if (q3Var.sendMessage(q3Var.obtainMessage(5, q1Var))) {
            return;
        }
        m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mHandler.sendMessage failed!!!, messagewhat = %d", 5);
    }

    public void g(long j16, int i16, int i17, String str) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "onTaskEnd taskId = %d, errTpye = %d, errCode = %d, errMsg = %s", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), str);
        r1 r1Var = new r1();
        r1Var.f439967a = j16;
        r1Var.f439968b = i16;
        r1Var.f439969c = i17;
        r1Var.f439970d = str;
        q3 q3Var = this.f439874p;
        if (q3Var.sendMessage(q3Var.obtainMessage(2, r1Var))) {
            return;
        }
        m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mHandler.sendMessage failed!!!, MessageWhat = %d", 2);
    }

    public final void h(long j16, int i16, int i17, String str) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "onTaskEndImp taskId = %d, errType = %d, errCode =%d, errMsg = %s", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), str);
        RemoteCallbackList remoteCallbackList = this.f439868g;
        int iBeginBroadcast = remoteCallbackList.beginBroadcast();
        w0 w0Var = (w0) c(j16, remoteCallbackList, iBeginBroadcast);
        if (w0Var == null) {
            m2.s("MicroMsg.exdevice.RemoteBTDeviceAdapter", "Cannot find Callback By taskId = " + j16, null);
            remoteCallbackList.finishBroadcast();
            return;
        }
        try {
            w0Var.A9().Te(j16, i16, i17, str, w0Var);
        } catch (RemoteException e16) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "callback.onTaskEnd Error!!!", null);
            m2.n("MicroMsg.exdevice.RemoteBTDeviceAdapter", e16, "", new Object[0]);
        }
        if (!k(remoteCallbackList, j16, w0Var, iBeginBroadcast)) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "unRegisterRemoteCB failed!!!", null);
        }
        remoteCallbackList.finishBroadcast();
    }

    @Override // yv1.a0
    public long[] h3() {
        kv1.c.c(kv1.b.INVOKE_ONCE);
        this.f439866e.getClass();
        return zv1.a.b("conneted_device");
    }

    public final boolean i(RemoteCallbackList remoteCallbackList, long j16, IInterface iInterface) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "registerRemoteCB, ID = %d", Long.valueOf(j16));
        if (remoteCallbackList == null || iInterface == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "null == aCallbackList || null == aCallback", null);
            return false;
        }
        int iBeginBroadcast = remoteCallbackList.beginBroadcast();
        do {
            iBeginBroadcast--;
            if (iBeginBroadcast < 0) {
                break;
            }
        } while (!remoteCallbackList.getBroadcastItem(iBeginBroadcast).asBinder().equals(iInterface.asBinder()));
        if (iBeginBroadcast < 0) {
            m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "Register a new process in callback list.", null);
            HashMap map = new HashMap();
            map.put(Long.valueOf(j16), iInterface);
            remoteCallbackList.register(iInterface, map);
            remoteCallbackList.finishBroadcast();
            return true;
        }
        HashMap map2 = (HashMap) remoteCallbackList.getBroadcastCookie(iBeginBroadcast);
        if (map2 == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "null == map", null);
            remoteCallbackList.finishBroadcast();
            return false;
        }
        map2.put(Long.valueOf(j16), iInterface);
        remoteCallbackList.finishBroadcast();
        return true;
    }

    public void i6(int i16, int i17, String str, String str2, String str3, int i18, byte[] bArr) {
        RemoteCallbackList remoteCallbackList = this.f439869h;
        int iBeginBroadcast = remoteCallbackList.beginBroadcast();
        for (int i19 = 0; i19 < iBeginBroadcast; i19++) {
            try {
                ((g0) remoteCallbackList.getBroadcastItem(i19)).i6(i16, i17, str, str2, str3, i18, bArr);
                if (2 == i16) {
                    try {
                        if (!remoteCallbackList.unregister((g0) remoteCallbackList.getBroadcastItem(i19))) {
                            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "onScanCallback: mCBListOnScanCallback.unregister failed!!!", null);
                        }
                    } catch (RemoteException e16) {
                        e = e16;
                        m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "onScanCallback Exception i = " + i19, null);
                        m2.n("MicroMsg.exdevice.RemoteBTDeviceAdapter", e, "", new Object[0]);
                    }
                }
            } catch (RemoteException e17) {
                e = e17;
            }
        }
        remoteCallbackList.finishBroadcast();
    }

    public final boolean j(g0 g0Var) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "unRegistOnscanCallback", null);
        boolean zUnregister = this.f439869h.unregister(g0Var);
        if (!zUnregister) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mCBListOnScanCallback.unregister Failed!!!", null);
        }
        return zUnregister;
    }

    public final boolean k(RemoteCallbackList remoteCallbackList, long j16, IInterface iInterface, int i16) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "unRegisterRemoteCB, device id = %d, aCount = %d", Long.valueOf(j16), Integer.valueOf(i16));
        if (remoteCallbackList == null || iInterface == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "null == aCallbackList || null == aCallback", null);
            return false;
        }
        do {
            i16--;
            if (i16 < 0) {
                break;
            }
        } while (!remoteCallbackList.getBroadcastItem(i16).asBinder().equals(iInterface.asBinder()));
        if (i16 < 0) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "Can not find callback in callback list", null);
            return false;
        }
        HashMap map = (HashMap) remoteCallbackList.getBroadcastCookie(i16);
        if (map == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "null == map", null);
            return false;
        }
        if (((IInterface) map.remove(Long.valueOf(j16))) == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "Cannot find id in the map", null);
            return false;
        }
        if (!map.isEmpty()) {
            return true;
        }
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "No id is in the map, unregister this process", null);
        boolean zUnregister = remoteCallbackList.unregister(iInterface);
        if (!zUnregister) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "aCallbackList.unregister failed!!!", null);
        }
        return zUnregister;
    }

    @Override // yv1.a0
    public void m9(long j16, byte[] bArr) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "---setChannelSessionKey--- deviceId = %d", Long.valueOf(j16));
        i iVar = this.f439866e;
        iVar.getClass();
        m2.j("MicroMsg.exdevice.BTDeviceManager", "------setChannelSessionKey------ deviceId = %d", Long.valueOf(j16));
        g gVar = new g(j16, bArr);
        q3 q3Var = iVar.f439913f;
        if (!q3Var.sendMessage(q3Var.obtainMessage(10, gVar))) {
            m2.e("MicroMsg.exdevice.BTDeviceManager", "mHandler.sendMessage failed!!! messageWhat = %d", 10);
        }
        kv1.c.c(kv1.b.INVOKE_ONCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0064  */
    @Override // yv1.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean pe(int r14, yv1.g0 r15) {
        /*
            r13 = this;
            r0 = 0
            r1 = 0
            java.lang.String r2 = "MicroMsg.exdevice.RemoteBTDeviceAdapter"
            if (r15 != 0) goto Ld
            java.lang.String r14 = "scan callback is null. just return"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r14, r1)
            return r0
        Ld:
            if (r14 == 0) goto L16
            java.lang.String r14 = "this is not ble scan cmd"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r14, r1)
            return r0
        L16:
            android.os.RemoteCallbackList r14 = r13.f439876r
            boolean r3 = r14.register(r15)
            if (r3 == 0) goto L1f
            goto L25
        L1f:
            java.lang.String r4 = "regist simple ble scan callback fail"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r4, r1)
        L25:
            aj1.a0 r4 = r13.f439880v
            r5 = 1
            if (r4 == 0) goto L96
            aj1.n r6 = r4.f3854a
            if (r6 == 0) goto L30
            r7 = r5
            goto L31
        L30:
            r7 = r0
        L31:
            nh5.a.g(r1, r7)
            boolean r7 = r4.a()
            java.lang.String r8 = "MicroMsg.exdevice.BluetoothLESimpleManager"
            if (r7 != 0) goto L43
            java.lang.String r4 = "BLE Unsupport"
            com.tencent.mm.sdk.platformtools.m2.e(r8, r4, r1)
        L41:
            r6 = r0
            goto L62
        L43:
            boolean r7 = ej1.a.a()
            if (r7 != 0) goto L55
            int r7 = android.os.Build.VERSION.SDK_INT
            r9 = 31
            if (r7 < r9) goto L55
            java.lang.String r4 = "BLE connect and scan permission is disabled"
            com.tencent.mm.sdk.platformtools.m2.e(r8, r4, r1)
            goto L41
        L55:
            aj1.m r7 = r4.f3860g
            boolean r6 = r6.b(r5, r7)
            if (r6 == 0) goto L62
            java.util.HashSet r4 = r4.f3861h
            r4.clear()
        L62:
            if (r6 != 0) goto L96
            java.lang.String r4 = "simple ble scan fail"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r4, r1)
            r6 = 0
            r7 = -1
            java.lang.String r8 = "simpleBLE.scan failed!!!"
            java.lang.String r9 = ""
            java.lang.String r10 = ""
            r11 = 0
            r12 = 0
            r5 = r15
            r5.i6(r6, r7, r8, r9, r10, r11, r12)     // Catch: android.os.RemoteException -> L7a
            goto L90
        L7a:
            r1 = move-exception
            java.lang.String r4 = r1.getMessage()
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r5 = "simpleBLE.scan callback failed!!!, %s"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r5, r4)
            java.lang.String r4 = ""
            java.lang.Object[] r5 = new java.lang.Object[r0]
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r4, r5)
        L90:
            if (r3 == 0) goto L95
            r14.unregister(r15)
        L95:
            return r0
        L96:
            kv1.b r14 = kv1.b.SIMPLE_BLUETOOTH_SCAN
            kv1.c.c(r14)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: yv1.a2.pe(int, yv1.g0):boolean");
    }

    @Override // yv1.a0
    public boolean r7(String str, boolean z16, z0 z0Var) {
        boolean zPost;
        zi1.o oVar = this.f439875q;
        if (oVar == null) {
            return false;
        }
        boolean zHasSystemFeature = a3.f181960a.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (zHasSystemFeature && defaultAdapter != null) {
            m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "ranging, uuid = %s, op = %s", str, String.valueOf(z16));
            RemoteCallbackList remoteCallbackList = this.f439871m;
            if (!remoteCallbackList.register(z0Var)) {
                m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mCBListIBeaconCallback.register failed!!!", null);
                return false;
            }
            try {
                UUID uuidFromString = UUID.fromString(str);
                oVar.getClass();
                zi1.o.f444979x = a3.f181960a.getSharedPreferences("com.tencent.mm_exdevice_ibeacon_isNewScanning", 4).getBoolean("isNewScanning", false);
                if (uuidFromString != null) {
                    uuidFromString.toString();
                }
                String.valueOf(z16);
                if (uuidFromString == null) {
                    m2.e("MicroMsg.exdevice.IBeaconServer", "error parameter: aUUID is null", null);
                    zPost = false;
                } else {
                    q3 q3Var = oVar.f444985i;
                    zPost = z16 ? q3Var.post(new zi1.k(oVar, uuidFromString)) : q3Var.post(new zi1.l(oVar, uuidFromString));
                }
                if (zPost) {
                    return true;
                }
                m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mIBeaconServer.ranging failed!!!", null);
                if (!remoteCallbackList.unregister(z0Var)) {
                    m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mCBListIBeaconCallback.unregister failed!!!", null);
                }
                return false;
            } catch (Exception e16) {
                m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "UUID.fromString failed!!!, (%s)", e16.getMessage());
            }
        }
        return false;
    }

    @Override // yv1.a0
    public boolean sd(int i16, g0 g0Var) {
        boolean zB;
        if (g0Var == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "stop scan callback is null. just return", null);
            return false;
        }
        aj1.a0 a0Var = this.f439880v;
        if (a0Var == null) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "stop scan mBLESimpleMgr is null. just return", null);
            return false;
        }
        aj1.n nVar = a0Var.f3854a;
        nh5.a.g(null, nVar != null);
        if (a0Var.a()) {
            a0Var.f3858e.removeCallbacks(a0Var.f3859f);
            zB = nVar.b(false, a0Var.f3860g);
        } else {
            m2.e("MicroMsg.exdevice.BluetoothLESimpleManager", "BLE Unsupport", null);
            zB = false;
        }
        if (!zB) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mBTDeviceMrg.stopScan Failed!!!", null);
            try {
                g0Var.i6(0, -1, "simpleBLE.stopScan failed!!!", "", "", 0, null);
            } catch (RemoteException e16) {
                m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "simpleBLE.onScanCallback failed!!!, %s", e16.getMessage());
                m2.n("MicroMsg.exdevice.RemoteBTDeviceAdapter", e16, "", new Object[0]);
            }
        }
        kv1.c.c(kv1.b.SIMPLE_BLUETOOTH_STOP_SCAN);
        return zB;
    }

    @Override // yv1.a0
    public boolean t4(d0 d0Var) {
        m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "registOnDeviceRequest", null);
        boolean zRegister = this.f439870i.register(d0Var);
        if (!zRegister) {
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mCBListOnDeviceReq.register Failed!!!", null);
        }
        kv1.c.c(kv1.b.INVOKE_ONCE);
        return zRegister;
    }
}
