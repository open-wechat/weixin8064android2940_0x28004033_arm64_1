package yv1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import c70.r3;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.plugin.exdevice.service.ExDeviceService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class r implements ServiceConnection {

    /* renamed from: d */
    public q f439963d;

    /* renamed from: e */
    public volatile boolean f439964e;

    /* renamed from: f */
    public final List f439965f = new LinkedList();

    public void a(Context context) {
        if (!s.a(context)) {
            m2.j("MicroMsg.exdevice.ExDeviceServiceConnection", "ensureServiceInstance return false", null);
        } else if (gu4.f0.a(new Intent(context, (Class<?>) ExDeviceService.class), this, 1, "exdevice", true, oq4.l.e("exdevice"))) {
            m2.j("MicroMsg.exdevice.ExDeviceServiceConnection", "bind exdeviceservice success", null);
        } else {
            m2.e("MicroMsg.exdevice.ExDeviceServiceConnection", "bind exdeviceservice failed", null);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a0 yVar;
        boolean zYg;
        ArrayList arrayList;
        m2.j("MicroMsg.exdevice.ExDeviceServiceConnection", "onServiceConnected", null);
        int i16 = z.f440008d;
        if (iBinder == null) {
            yVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.mm.plugin.exdevice.service.IBTDeviceManager_AIDL");
            yVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a0)) ? new y(iBinder) : (a0) iInterfaceQueryLocalInterface;
        }
        k1 k1Var = new k1(yVar);
        h1.c().f93461a = k1Var;
        a3.n();
        mv1.b bVar = mv1.b.f307295d;
        if (bVar == null) {
            bVar = new mv1.b();
            mv1.b.f307295d = bVar;
        }
        try {
            yVar.t4(bVar);
        } catch (RemoteException e16) {
            m2.e("MicroMsg.exdevice.RDeviceTaskDispatcher", "registOnDeviceRequest failed!!! %s", e16.getMessage());
            m2.n("MicroMsg.exdevice.RDeviceTaskDispatcher", e16, "", new Object[0]);
        }
        try {
            k1Var.f439925a.T5(com.tencent.mm.plugin.exdevice.model.a.f93297d);
        } catch (RemoteException e17) {
            m2.e("MicroMsg.exdevice.RDeviceTaskDispatcher", "mDispatcher.registExDeviceInvokerHandler failed!!, %s", e17.getMessage());
            m2.n("MicroMsg.exdevice.RDeviceTaskDispatcher", e17, "", new Object[0]);
        }
        try {
            zYg = k1Var.f439925a.Yg(l3.ma());
        } catch (RemoteException e18) {
            m2.n("MicroMsg.exdevice.RDeviceTaskDispatcher", e18, "", new Object[0]);
            zYg = false;
        }
        if (!zYg) {
            m2.e("MicroMsg.exdevice.ExDeviceServiceConnection", "simpleBluetoothRegistOnRecv error", null);
        }
        q qVar = this.f439963d;
        if (qVar != null) {
            qVar.a();
        }
        this.f439964e = true;
        synchronized (this.f439965f) {
            arrayList = new ArrayList(this.f439965f);
            ((LinkedList) this.f439965f).clear();
        }
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            Runnable runnable = (Runnable) arrayList.get(i17);
            if (runnable != null) {
                runnable.run();
            }
        }
        arrayList.clear();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        m2.j("MicroMsg.exdevice.ExDeviceServiceConnection", "onServiceDisconnected", null);
        this.f439964e = false;
        h1.c().f93461a = null;
        a3.n();
        if (r3.b()) {
            if (!rg0.j1.b().n() || rg0.m.s()) {
                m2.j("MicroMsg.exdevice.ExDeviceServiceConnection", "no user login, ignore this disconnection", null);
            } else {
                a(a3.f181960a);
            }
        }
    }
}
