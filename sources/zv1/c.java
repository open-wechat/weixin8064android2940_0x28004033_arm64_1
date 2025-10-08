package zv1;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.f0;
import ht4.i0;
import ht4.l0;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class c extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f447616e = {l0.getCreateSQLs(b.f447615q1, "HardDeviceInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f447617d;

    public c(i0 i0Var) {
        super(i0Var, b.f447615q1, "HardDeviceInfo", null);
        this.f447617d = i0Var;
        i0Var.i("HardDeviceInfo", "CREATE INDEX IF NOT EXISTS hardDeviceUsernameIndex ON HardDeviceInfo ( brandName )");
        i0Var.i("HardDeviceInfo", "CREATE INDEX IF NOT EXISTS hardDeviceMacIndex ON HardDeviceInfo ( mac )");
    }

    public List G0() {
        LinkedList linkedList = new LinkedList();
        Cursor all = getAll();
        if (all != null && all.moveToFirst()) {
            do {
                b bVar = new b();
                bVar.convertFrom(all);
                String str = bVar.H;
                if (str != null) {
                    boolean z16 = false;
                    if (x8.K0(str)) {
                        m2.e("MicroMsg.exdevice.HardDeviceInfoStorage", "Ability is null or nil.", null);
                    } else if (str.contains("wxmsg_music") || str.contains("wxmsg_poi") || str.contains("wxmsg_image") || str.contains("wxmsg_file") || str.contains("wxmsg_video") || str.contains("wxmsg_url")) {
                        z16 = true;
                    }
                    if (z16) {
                        linkedList.add(bVar);
                    }
                }
            } while (all.moveToNext());
        }
        if (all != null) {
            all.close();
        }
        return linkedList;
    }

    public LinkedList O0() {
        LinkedList linkedList = new LinkedList();
        Cursor cursorRawQuery = rawQuery("select * from HardDeviceInfo where mac > 0 and connProto like '3'", new String[0]);
        if (cursorRawQuery == null) {
            m2.e("MicroMsg.exdevice.HardDeviceInfoStorage", "get cursor is null", null);
            return linkedList;
        }
        if (cursorRawQuery.moveToFirst()) {
            do {
                b bVar = new b();
                bVar.convertFrom(cursorRawQuery);
                linkedList.add(bVar);
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        return linkedList;
    }

    public LinkedList R0(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.exdevice.HardDeviceInfoStorage", "The given brandName is null or nil.", null);
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Cursor cursorK = this.f447617d.k("HardDeviceInfo", null, "brandName=?", new String[]{str}, null, null, null, 2);
        if (cursorK == null) {
            return linkedList;
        }
        if (cursorK.moveToFirst()) {
            do {
                b bVar = new b();
                bVar.convertFrom(cursorK);
                linkedList.add(bVar);
            } while (cursorK.moveToNext());
        }
        cursorK.close();
        return linkedList;
    }

    public b S0(String str, String str2) {
        if (x8.K0(str2) || x8.K0(str)) {
            m2.e("MicroMsg.exdevice.HardDeviceInfoStorage", "deviceType(%s) or deviceId(%s) is null or nil.", str2, str);
            return null;
        }
        Cursor cursorK = this.f447617d.k("HardDeviceInfo", null, "deviceType=? and deviceID=?", new String[]{str2, str}, null, null, null, 2);
        if (cursorK == null) {
            return null;
        }
        if (!cursorK.moveToFirst()) {
            m2.s("MicroMsg.exdevice.HardDeviceInfoStorage", "get null with deviceType:%s and deviceId:%s", str2, str);
            cursorK.close();
            return null;
        }
        b bVar = new b();
        bVar.convertFrom(cursorK);
        cursorK.close();
        return bVar;
    }

    public b d1(String str) {
        Cursor cursorK;
        if (x8.K0(str) || (cursorK = this.f447617d.k("HardDeviceInfo", null, "deviceID=?", new String[]{str}, null, null, null, 2)) == null) {
            return null;
        }
        if (cursorK.moveToFirst()) {
            b bVar = new b();
            bVar.convertFrom(cursorK);
            cursorK.close();
            return bVar;
        }
        m2.s("MicroMsg.exdevice.HardDeviceInfoStorage", "get null with deviceId:" + str, null);
        cursorK.close();
        return null;
    }

    public b e1(long j16) {
        Cursor cursorL = this.f447617d.l("HardDeviceInfo", null, "mac=?", new String[]{j16 + ""}, null, null, null);
        b bVar = null;
        if (cursorL == null) {
            return null;
        }
        if (cursorL.moveToFirst()) {
            bVar = new b();
            bVar.convertFrom(cursorL);
        } else {
            m2.s("MicroMsg.exdevice.HardDeviceInfoStorage", "get null with mac:" + j16, null);
        }
        cursorL.close();
        return bVar;
    }

    public b g1(String str) {
        Cursor cursorK;
        if (x8.K0(str) || (cursorK = this.f447617d.k("HardDeviceInfo", null, "mac=?", new String[]{str}, null, null, null, 2)) == null) {
            return null;
        }
        if (cursorK.moveToFirst()) {
            b bVar = new b();
            bVar.convertFrom(cursorK);
            cursorK.close();
            return bVar;
        }
        m2.s("MicroMsg.exdevice.HardDeviceInfoStorage", "get null with mac:" + str, null);
        cursorK.close();
        return null;
    }

    public b m1(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            m2.e("MicroMsg.exdevice.HardDeviceInfoStorage", "brandName(%s) or deviceId(%s) is null or nil.", str, str2);
            return null;
        }
        Cursor cursorK = this.f447617d.k("HardDeviceInfo", null, "brandName=? and deviceID=?", new String[]{str, str2}, null, null, null, 2);
        if (cursorK == null) {
            return null;
        }
        if (cursorK.moveToFirst()) {
            b bVar = new b();
            bVar.convertFrom(cursorK);
            cursorK.close();
            return bVar;
        }
        m2.s("MicroMsg.exdevice.HardDeviceInfoStorage", "get null with brandName:" + str, null);
        cursorK.close();
        return null;
    }

    public List r1() {
        LinkedList linkedList = new LinkedList();
        Cursor all = getAll();
        if (all != null && all.moveToFirst()) {
            do {
                b bVar = new b();
                bVar.convertFrom(all);
                String str = bVar.C;
                String str2 = bVar.f248199z;
                String str3 = bVar.D;
                String str4 = bVar.field_brandName;
                if (!x8.K0(str3) && !str3.equals("1") && !str3.equals("0") && !x8.K0(str4) && !x8.K0(str) && !x8.K0(str2)) {
                    linkedList.add(bVar);
                }
            } while (all.moveToNext());
        }
        if (all != null) {
            all.close();
        }
        return linkedList;
    }

    @Override // ht4.l0
    public boolean replace(f0 f0Var) {
        b bVar = (b) f0Var;
        if (bVar == null || x8.K0(bVar.field_brandName) || x8.K0(bVar.field_deviceID)) {
            m2.s("MicroMsg.exdevice.HardDeviceInfoStorage", "wrong argument", null);
        } else {
            z = this.f447617d.d("HardDeviceInfo", b.f447615q1.f264826b, bVar.convertTo()) > 0;
            m2.j("MicroMsg.exdevice.HardDeviceInfoStorage", "replace: brandName=%s, deviceId=%s, ret=%s ", bVar.field_brandName, bVar.field_deviceID, Boolean.valueOf(z));
        }
        return z;
    }

    public int v1(b bVar) {
        int iE = 0;
        if (bVar == null) {
            m2.j("MicroMsg.exdevice.HardDeviceInfoStorage", "harddevice is null.", null);
            return 0;
        }
        ContentValues contentValuesConvertTo = bVar.convertTo();
        if (contentValuesConvertTo.size() > 0) {
            iE = this.f447617d.e("HardDeviceInfo", contentValuesConvertTo, "deviceID = ? and deviceType = ? ", new String[]{bVar.field_deviceID, bVar.field_deviceType});
        }
        m2.j("MicroMsg.exdevice.HardDeviceInfoStorage", "update: deviceId = %s, deviceType = %s, ret = %s ", bVar.field_deviceID, bVar.field_deviceType, Integer.valueOf(iE));
        return iE;
    }

    public boolean x0(String str, String str2) {
        if (x8.K0(str)) {
            return false;
        }
        if (this.f447617d.delete("HardDeviceInfo", "deviceID=? and deviceType=? ", new String[]{str, str2}) <= 0) {
            m2.j("MicroMsg.exdevice.HardDeviceInfoStorage", "delete hardDeviceInfo fail, deviceId = %s", str);
            return false;
        }
        m2.j("MicroMsg.exdevice.HardDeviceInfoStorage", "delete hardDeviceInfo ok, deviceId = %s", str);
        return true;
    }
}
