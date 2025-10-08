package yg1;

import android.content.Intent;
import android.hardware.usb.UsbAccessory;
import android.util.SparseIntArray;
import com.tencent.mm.plugin.backup.roambackup.MmAoaManager;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionRegainUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.tc;
import kh1.v;

/* loaded from: classes7.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f436621a = new q();

    public final boolean a(MMFragmentActivity activity, ih1.d device, p requestCallback) {
        int i16;
        boolean zB;
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(device, "device");
        kotlin.jvm.internal.o.g(requestCallback, "requestCallback");
        ih1.g gVar = device.f270022b;
        ih1.g gVar2 = ih1.g.f270036h;
        if (gVar == gVar2) {
            if (device.f270022b != gVar2) {
                zB = true;
            } else {
                ih1.d dVarE = v.f289500a.e(device.f270021a);
                zB = ((dVarE == null || lh1.b.f298093a.h(dVarE)) ? lh1.g.f298105a : mh1.g.f304946a).b(activity, device);
            }
            if (zB) {
                m2.j("MicroMsg.RoamPermissionHelper", "[checkOrRequestPermission] permission granted. device=" + device, null);
                return true;
            }
            m2.j("MicroMsg.RoamPermissionHelper", "[checkOrRequestPermission] permission denied, need reauthorize again. device=" + device, null);
            b(activity, device, requestCallback);
            return false;
        }
        m2.j("MicroMsg.RoamPermissionHelper", "Not usb disk device, try check AOA usb accessory.", null);
        MmAoaManager mmAoaManager = MmAoaManager.f87130a;
        oh5.l lVarA = mmAoaManager.a();
        UsbAccessory usbAccessory = (UsbAccessory) lVarA.f319907d;
        boolean zBooleanValue = ((Boolean) lVarA.f319908e).booleanValue();
        if (usbAccessory == null) {
            return true;
        }
        if (zBooleanValue) {
            m2.j("MicroMsg.MmAoaManager", "openAccessory: " + usbAccessory, null);
            mmAoaManager.c(usbAccessory);
        } else {
            SparseIntArray sparseIntArray = MmAoaManager.f87133d;
            synchronized (sparseIntArray) {
                i16 = sparseIntArray.get(usbAccessory.hashCode());
            }
            if (i16 <= 2) {
                mmAoaManager.f(usbAccessory);
                return false;
            }
            m2.j("MicroMsg.RoamPermissionHelper", "Asked %s more than %s times. Just return true to pass(maybe WiFi is available).", usbAccessory, Integer.valueOf(i16));
        }
        return true;
    }

    public final void b(MMFragmentActivity activity, ih1.d device, p requestCallback) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(device, "device");
        kotlin.jvm.internal.o.g(requestCallback, "requestCallback");
        if (device.f270022b != ih1.g.f270036h) {
            return;
        }
        m2.j("MicroMsg.SAFUDiskDevice", "Try to request saf permission, device=" + device, null);
        Intent intent = new Intent(activity, (Class<?>) PermissionRegainUI.class);
        intent.putExtra("deviceInfo", device.c());
        ((tc) activity.startActivityForResult(intent)).f196675a = new mh1.f(requestCallback);
    }
}
