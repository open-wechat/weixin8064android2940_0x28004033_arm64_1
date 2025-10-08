package yv1;

import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f439997a = new HashMap();

    public boolean a(long j16) {
        m2.j("MicroMsg.exdevice.ExdeviceInfoManager", "delDeviceAuthFlag, device id = %d", Long.valueOf(j16));
        v vVarD = d(j16);
        if (vVarD == null) {
            m2.e("MicroMsg.exdevice.ExdeviceInfoManager", "getExDeviceInfo failed!!!", null);
            return false;
        }
        vVarD.f439991f = false;
        return true;
    }

    public final byte[] b(long j16, int i16) {
        if (j16 < 0) {
            m2.e("MicroMsg.exdevice.ExdeviceInfoManager", "device is lower than 0", null);
            return null;
        }
        HashMap map = this.f439997a;
        v vVar = (v) map.get(Long.valueOf(j16));
        if (vVar == null) {
            f(j16);
            vVar = (v) map.get(Long.valueOf(j16));
        }
        if (vVar == null) {
            return null;
        }
        if (i16 == 1) {
            return vVar.f439989d;
        }
        if (i16 == 2) {
            return vVar.f439987b;
        }
        if (i16 != 3) {
            return null;
        }
        return vVar.f439988c;
    }

    public int c(long j16) {
        HashMap map = this.f439997a;
        if (map.containsKey(Long.valueOf(j16))) {
            return ((v) map.get(Long.valueOf(j16))).f439990e;
        }
        return 0;
    }

    public v d(long j16) {
        HashMap map = this.f439997a;
        if (!map.containsKey(Long.valueOf(j16))) {
            f(j16);
        }
        return (v) map.get(Long.valueOf(j16));
    }

    public v e(long j16) {
        HashMap map = this.f439997a;
        if (map.containsKey(Long.valueOf(j16))) {
            return (v) map.get(Long.valueOf(j16));
        }
        v vVar = new v();
        vVar.f439986a = j16;
        vVar.f439989d = null;
        vVar.f439987b = null;
        vVar.f439988c = null;
        vVar.f439990e = 0;
        vVar.f439991f = false;
        vVar.f439992g = 0L;
        map.put(Long.valueOf(j16), vVar);
        return vVar;
    }

    public final void f(long j16) {
        zv1.b bVarG1 = l3.ya().g1(j16 + "");
        if (bVarG1 == null) {
            m2.e("MicroMsg.exdevice.ExdeviceInfoManager", "get harddevice info from db failed : %d", Long.valueOf(j16));
            return;
        }
        v vVar = new v();
        vVar.f439986a = j16;
        vVar.f439989d = bVarG1.field_authBuf;
        vVar.f439987b = bVarG1.field_sessionKey;
        vVar.f439988c = bVarG1.field_sessionBuf;
        vVar.f439990e = 0;
        vVar.f439991f = false;
        this.f439997a.put(Long.valueOf(j16), vVar);
        m2.j("MicroMsg.exdevice.ExdeviceInfoManager", "not contains the device info, device id = %d, load from db", Long.valueOf(j16));
    }

    public boolean g(long j16) {
        m2.j("MicroMsg.exdevice.ExdeviceInfoManager", "isDeviceAuthed, device id = %d", Long.valueOf(j16));
        v vVarD = d(j16);
        if (vVarD != null) {
            return vVarD.f439991f;
        }
        m2.e("MicroMsg.exdevice.ExdeviceInfoManager", "getExDeviceInfo failed!!!", null);
        return false;
    }

    public final void h(long j16, byte[] bArr, int i16) {
        if (j16 < 0 || bArr == null || bArr.length == 0) {
            Object[] objArr = new Object[3];
            objArr[0] = Long.valueOf(j16);
            objArr[1] = Boolean.valueOf(bArr == null);
            objArr[2] = Integer.valueOf(bArr == null ? -1 : bArr.length);
            m2.e("MicroMsg.exdevice.ExdeviceInfoManager", "device id low than 0 or authbuf is null, deviceid = %d, buffer == null : %b, buffer length = %d", objArr);
            return;
        }
        HashMap map = this.f439997a;
        v vVar = (v) map.get(Long.valueOf(j16));
        if (vVar == null) {
            vVar = new v();
            vVar.f439986a = j16;
        }
        if (i16 == 1) {
            vVar.f439989d = bArr;
        } else if (i16 == 2) {
            vVar.f439987b = bArr;
        } else if (i16 != 3) {
            m2.e("MicroMsg.exdevice.ExdeviceInfoManager", "unkown buffer type : %d", Integer.valueOf(i16));
        } else {
            vVar.f439988c = bArr;
        }
        map.put(Long.valueOf(j16), vVar);
    }

    public boolean i(long j16) {
        m2.j("MicroMsg.exdevice.ExdeviceInfoManager", "setDeviceAuthFlag, device id = %d", Long.valueOf(j16));
        v vVarD = d(j16);
        if (vVarD == null) {
            m2.e("MicroMsg.exdevice.ExdeviceInfoManager", "getExDeviceInfo failed!!!", null);
            return false;
        }
        vVarD.f439991f = true;
        return true;
    }
}
