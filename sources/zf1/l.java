package zf1;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.StatFs;
import android.text.TextUtils;
import com.tencent.mm.pointers.PLong;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.b2;
import nt0.n8;
import org.apache.http.conn.util.InetAddressUtils;
import qg1.a0;
import rg0.j1;
import rj.u;
import tq4.lf;
import vn.w0;
import wq4.gc;
import wq4.nh5;
import wq4.oh5;
import wq4.ph5;

/* loaded from: classes13.dex */
public abstract class l {

    /* renamed from: a */
    public static boolean f444561a;

    /* renamed from: b */
    public static volatile List f444562b;

    public static String A(Context context) {
        int iIntValue;
        String str = "wifi";
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        if (wifiManager.getWifiState() == 3) {
            try {
                String strE = v0.f182545a.e(false);
                if (!x8.K0(strE)) {
                    str = strE;
                }
                m2.j("MicroMsg.BackupUtil", "getWifiName: result\uff1a%s ssid:%s", str, strE);
                return (str.length() >= 2 && str.startsWith("\"") && str.endsWith("\"")) ? str.substring(1, str.length() - 1) : str;
            } catch (Exception e16) {
                m2.n("MicroMsg.BackupUtil", e16, "getConnectionInfo error", new Object[0]);
                m2.n("MicroMsg.BackupUtil", e16, "", new Object[0]);
                return "";
            }
        }
        int iIntValue2 = 13;
        try {
            iIntValue2 = ((Integer) wifiManager.getClass().getField("WIFI_AP_STATE_ENABLED").get(wifiManager)).intValue();
            iIntValue = ((Integer) wifiManager.getClass().getMethod("getWifiApState", new Class[0]).invoke(wifiManager, new Object[0])).intValue();
        } catch (Exception e17) {
            m2.n("MicroMsg.BackupUtil", e17, "getWifiApState error", new Object[0]);
            m2.n("MicroMsg.BackupUtil", e17, "", new Object[0]);
            iIntValue = 0;
        }
        if (iIntValue != iIntValue2) {
            return "";
        }
        m2.j("MicroMsg.BackupUtil", "getWifiName apmode", null);
        try {
            return ((WifiConfiguration) wifiManager.getClass().getMethod("getWifiApConfiguration", new Class[0]).invoke(wifiManager, new Object[0])).SSID;
        } catch (Exception e18) {
            m2.n("MicroMsg.BackupUtil", e18, "getWifiApConfiguration error", new Object[0]);
            m2.n("MicroMsg.BackupUtil", e18, "", new Object[0]);
            return "wifiap";
        }
    }

    public static boolean B(String str) {
        int iIntValue;
        String[] strArrSplit = str.split("\\.");
        int iC = u.c(new byte[]{(byte) (x8.O(strArrSplit[0], 0) & 255), (byte) (x8.O(strArrSplit[1], 0) & 255), (byte) (x8.O(strArrSplit[2], 0) & 255), (byte) (x8.O(strArrSplit[3], 0) & 255)});
        int iC2 = u.c(new byte[]{-1, -1, -1, 0});
        WifiManager wifiManager = (WifiManager) a3.f181960a.getSystemService("wifi");
        if (wifiManager.getWifiState() == 3) {
            int iG = v0.f182545a.g(false);
            m2.j("MicroMsg.BackupUtil", "oldIpStr:%s, localIp:%s", str, (iG & 255) + "." + ((iG >> 8) & 255) + "." + ((iG >> 16) & 255) + "." + ((iG >> 24) & 255));
            return (iC2 & iC) == (iC2 & iG);
        }
        int iIntValue2 = 13;
        try {
            iIntValue2 = ((Integer) wifiManager.getClass().getField("WIFI_AP_STATE_ENABLED").get(wifiManager)).intValue();
            iIntValue = ((Integer) wifiManager.getClass().getMethod("getWifiApState", new Class[0]).invoke(wifiManager, new Object[0])).intValue();
        } catch (Exception e16) {
            m2.e("MicroMsg.BackupUtil", "getWifiApState %s", e16);
            m2.n("MicroMsg.BackupUtil", e16, "", new Object[0]);
            iIntValue = 0;
        }
        if (iIntValue != iIntValue2) {
            m2.j("MicroMsg.BackupUtil", "apState:%d", Integer.valueOf(iIntValue));
            return false;
        }
        m2.j("MicroMsg.BackupUtil", "matchip in apmode", null);
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        String upperCase = inetAddress.getHostAddress().toUpperCase();
                        boolean zIsIPv4Address = InetAddressUtils.isIPv4Address(upperCase);
                        m2.j("MicroMsg.BackupUtil", "check ip:%s, isIPv4:%b", upperCase, Boolean.valueOf(zIsIPv4Address));
                        if (zIsIPv4Address && (iC2 & iC) == (v(upperCase) & iC2)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static com.tencent.mm.protobuf.f C(com.tencent.mm.protobuf.f fVar, byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                fVar.parseFrom(bArr);
                return fVar;
            } catch (Exception e16) {
                String message = e16.getMessage();
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.BackupUtil", "ERROR: parseProBuf [%s] [%s]", message, c4.c(e16));
            }
        }
        return null;
    }

    public static void D(qg1.a aVar) {
        if (aVar == null) {
            m2.e("MicroMsg.BackupUtil", "BackupAnalyseInfo not support", null);
        } else {
            m2.j("MicroMsg.BackupUtil", "backupSendFinishRequest deviceName:%s, sessionCount:%d, msgCount:%d, mediaCount:%d, cost:%d", aVar.f336699d, Integer.valueOf(aVar.f336701f), Long.valueOf(aVar.f336703h), Integer.valueOf(aVar.f336704i), Long.valueOf(aVar.f336700e));
        }
    }

    public static boolean E(String str) {
        try {
            return B(str);
        } catch (Throwable th6) {
            m2.e("MicroMsg.BackupUtil", "tryMatchIp, error : " + th6.getMessage(), null);
            return false;
        }
    }

    public static boolean F(gc gcVar, int i16, String str) {
        m2.j("MicroMsg.BackupUtil", "writeItem, bakitem.BufferType = " + gcVar.f399781u + ", mediaType = " + i16 + ", desPath = " + str, null);
        if (gcVar.f399781u == i16) {
            byte[] bArr = gcVar.f399779s.f405660f.f181696a;
            m2.j("MicroMsg.BackupUtil", "desPath = " + str + ", byte.len = " + bArr.length, null);
            if (bArr.length <= 0) {
                return false;
            }
            w6.T(str, bArr, 0, bArr.length);
            return true;
        }
        String strX = x(gcVar, i16, null);
        m2.j("MicroMsg.BackupUtil", "desPath = " + str + ", mediaId = " + strX, null);
        if (x8.K0(strX)) {
            return false;
        }
        w6.x(o(strX) + strX, str);
        return true;
    }

    public static boolean G(gc gcVar, int i16, String str) {
        if (gcVar.f399781u == i16) {
            byte[] bArr = gcVar.f399779s.f405660f.f181696a;
            if (bArr.length <= 0) {
                return false;
            }
            w6.T(str, bArr, 0, bArr.length);
            return true;
        }
        String strX = x(gcVar, i16, null);
        if (x8.K0(strX)) {
            return false;
        }
        w6.c(o(strX) + strX, str);
        return true;
    }

    public static void H(String str, a0 a0Var) throws IOException {
        RandomAccessFile randomAccessFileC = null;
        try {
            try {
                z7 z7VarA = z7.a(str);
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                    z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
                    if (z2VarO2.a()) {
                        z2VarO2.f199952a.t(z2VarO2.f199953b);
                    }
                }
                String str3 = str + a0Var.f336710d;
                r6 r6Var = new r6(str3);
                if (!r6Var.m()) {
                    r6Var.k();
                }
                randomAccessFileC = w6.C(w6.i(str3, true), true);
                randomAccessFileC.setLength(a0Var.f336712f);
                randomAccessFileC.seek(a0Var.f336713g);
                randomAccessFileC.write(a0Var.f336716m.f181696a);
            } catch (Exception e16) {
                m2.n("MicroMsg.BackupUtil", e16, "writeMediaToFile fail with exception", new Object[0]);
                if (randomAccessFileC == null) {
                    return;
                }
            }
            try {
                randomAccessFileC.close();
            } catch (Exception unused) {
            }
        } catch (Throwable th6) {
            if (randomAccessFileC != null) {
                try {
                    randomAccessFileC.close();
                } catch (Exception unused2) {
                }
            }
            throw th6;
        }
    }

    public static long a(String str, int i16) {
        long j16 = i16;
        if (x8.K0(str)) {
            return j16;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupUtil", e16, "", new Object[0]);
            return j16;
        }
    }

    public static int b(String str, String str2, byte[] bArr) {
        try {
            z7 z7VarA = z7.a(str);
            String str3 = z7VarA.f199965f;
            if (str3 != null) {
                String strK = e8.k(str3, false, false);
                if (!str3.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            String str4 = str + "/" + str2;
            r6 r6Var = new r6(str4);
            if (!r6Var.m()) {
                r6Var.k();
            }
            return w6.a(str4, bArr);
        } catch (Exception e16) {
            m2.n("MicroMsg.BackupUtil", e16, "", new Object[0]);
            return -1;
        }
    }

    public static void c(String str, a0 a0Var) {
        Object objValueOf;
        com.tencent.mm.protobuf.g gVar;
        int iA;
        if (TextUtils.isEmpty(str) || a0Var == null) {
            m2.e("MicroMsg.BackupUtil", "appendFile dir:%s req:%s ", str, a0Var);
            return;
        }
        int i16 = 3;
        if (!TextUtils.isEmpty(a0Var.f336710d) && (gVar = a0Var.f336716m) != null) {
            byte[] bArr = gVar.f181696a;
            boolean z16 = x8.f182599a;
            if ((bArr == null ? -1 : bArr.length) > 0) {
                while (true) {
                    int i17 = i16 - 1;
                    if (i16 <= 0) {
                        return;
                    }
                    long jF = f(str + a0Var.f336710d);
                    try {
                        z7 z7VarA = z7.a(str);
                        String str2 = z7VarA.f199965f;
                        if (str2 != null) {
                            String strK = e8.k(str2, false, false);
                            if (!str2.equals(strK)) {
                                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                            }
                        }
                        b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
                        z2 z2VarO = b3Var.o(z7VarA, null);
                        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                            z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                            if (z2VarO2.a()) {
                                z2VarO2.f199952a.t(z2VarO2.f199953b);
                            }
                        }
                        String str3 = str + "/" + a0Var.f336710d;
                        r6 r6Var = new r6(str3);
                        if (!r6Var.m()) {
                            r6Var.k();
                        }
                        iA = w6.a(str3, a0Var.f336716m.f181696a);
                    } catch (Exception e16) {
                        m2.n("MicroMsg.BackupUtil", e16, "", new Object[0]);
                        iA = -1;
                    }
                    long jF2 = f(str + a0Var.f336710d);
                    if (iA == 0 && jF2 >= a0Var.f336716m.f181696a.length) {
                        return;
                    }
                    m2.e("MicroMsg.BackupUtil", "appendFile retry:%d append:%d  old:%d  new:%d  data:%d", Integer.valueOf(i17), Integer.valueOf(iA), Long.valueOf(jF), Long.valueOf(jF2), Integer.valueOf(a0Var.f336716m.f181696a.length));
                    i16 = i17;
                }
            }
        }
        Object[] objArr = new Object[3];
        objArr[0] = a0Var.f336710d;
        com.tencent.mm.protobuf.g gVar2 = a0Var.f336716m;
        objArr[1] = gVar2;
        if (gVar2 == null) {
            objValueOf = "null";
        } else {
            byte[] bArr2 = gVar2.f181696a;
            boolean z17 = x8.f182599a;
            objValueOf = Integer.valueOf(bArr2 != null ? bArr2.length : -1);
        }
        objArr[2] = objValueOf;
        m2.e("MicroMsg.BackupUtil", "appendFile dataid:%s data:%s  %s", objArr);
    }

    public static int d() {
        Intent intentRegisterReceiver = a3.f181960a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int i16 = 100;
        if (intentRegisterReceiver == null) {
            return 100;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        boolean z16 = intExtra == 2 || intExtra == 5;
        m2.j("MicroMsg.BackupUtil", "checkBatteryLevel, battery isCharging[%b]", Boolean.valueOf(z16));
        if (z16) {
            return 100;
        }
        int intExtra2 = intentRegisterReceiver.getIntExtra(oa.b.LEVEL, -1);
        int intExtra3 = intentRegisterReceiver.getIntExtra("scale", -1);
        if (intExtra2 >= 0 && intExtra3 > 0) {
            i16 = (intExtra2 * 100) / intExtra3;
        }
        m2.j("MicroMsg.BackupUtil", "checkBatteryLevel, battery level remaining[%d]", Integer.valueOf(i16));
        return i16;
    }

    public static boolean e(long j16, PLong pLong, PLong pLong2, String str) {
        StatFs statFs = new StatFs(vj0.b.D());
        pLong.value = statFs.getBlockSize() * statFs.getAvailableBlocks();
        r6 r6VarJ = r6.j(eo.m.a());
        StatFs statFs2 = new StatFs(r6VarJ.t());
        long blockCount = statFs2.getBlockCount();
        long availableBlocks = statFs2.getAvailableBlocks();
        pLong2.value = statFs2.getBlockSize() * statFs2.getAvailableBlocks();
        m2.j("MicroMsg.BackupUtil", "checkDataFull, SDAvailSize:%d, DataAvailSize%d, dbSize:%d", Long.valueOf(pLong.value), Long.valueOf(pLong2.value), Long.valueOf(j16));
        if (blockCount <= 0 || blockCount - availableBlocks < 0) {
            return false;
        }
        if (pLong.value == pLong2.value || str.startsWith(r6VarJ.t())) {
            pLong.value = 0L;
        }
        return j16 <= pLong2.value;
    }

    public static long f(String str) {
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m()) {
            return -1L;
        }
        if (!r6Var.h()) {
            return -2L;
        }
        if (r6Var.i()) {
            return r6Var.z();
        }
        return -3L;
    }

    public static boolean g(String str) {
        if (str == null) {
            return false;
        }
        int iIndexOf = str.indexOf(60);
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf);
        }
        return da.c(str, "msg", null) != null;
    }

    public static boolean h(String str) {
        if (str == null) {
            return false;
        }
        int iIndexOf = str.indexOf(60);
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf);
        }
        Map mapC = da.c(str, "msg", null);
        return mapC != null && mapC.containsKey(".msg.emoji");
    }

    public static void i() {
        m2.j("MicroMsg.BackupUtil", "BackupDelete clear MsgListDataId.", null);
        m2.j("MicroMsg.BackupRecoverMsgListDataIdStorage", "deleteAllData, result:%b", Boolean.valueOf(n8.b().i().f183655d.i("BackupRecoverMsgListDataId", "delete from BackupRecoverMsgListDataId")));
        if (f444561a) {
            b(vj0.b.D(), "backupTestInfo.txt", ("\nclear MsgListDataId\ndeleteTime:" + new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date(System.currentTimeMillis())) + "\n").getBytes());
        }
    }

    public static void j() {
        m2.j("MicroMsg.BackupUtil", "BackupDelete clear tempMoveTime.", null);
        m2.j("MicroMsg.BackupTempMoveTimeStorage", "deleteAllData, result:%b", Boolean.valueOf(((xu4.a0) n8.b().j().f183691d).i("BackupTempMoveTime", "delete from BackupTempMoveTime")));
    }

    public static boolean k(gc gcVar, int i16) {
        if (gcVar.f399781u == i16 && gcVar.f399779s != null) {
            return true;
        }
        Iterator it = gcVar.f399778r.iterator();
        while (it.hasNext()) {
            if (((ph5) it.next()).f407379d == i16) {
                return true;
            }
        }
        return false;
    }

    public static void l(String str) {
        m2.j("MicroMsg.BackupUtil", "BackupDelete Dir:%s", str);
        w6.f(str);
        if (f444561a) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss");
            StringBuilder sb6 = new StringBuilder("\ndeleteTime:");
            boolean z16 = x8.f182599a;
            sb6.append(simpleDateFormat.format(new Date(System.currentTimeMillis())));
            sb6.append("\ndeletePath:");
            sb6.append(str);
            sb6.append("\n");
            b(vj0.b.D(), "backupTestInfo.txt", sb6.toString().getBytes());
        }
        m2.j("MicroMsg.BackupUtil", "BackupDelete Finish. Dir:%s", str);
    }

    public static String m(String str) throws NoSuchAlgorithmException {
        String str2;
        String str3 = "";
        if (str == null) {
            return "";
        }
        String strG = rj.k.g(str.getBytes());
        if (strG.length() >= 1) {
            str2 = strG.charAt(0) + "/";
        } else {
            str2 = "";
        }
        if (strG.length() >= 2) {
            str3 = strG.charAt(1) + "/";
        }
        return str2 + str3;
    }

    public static String n(String str) {
        if (str == null || str.equals("")) {
            return "";
        }
        return p() + "backupItem/" + m(str);
    }

    public static String o(String str) {
        if (str == null || str.equals("")) {
            return "";
        }
        return p() + "backupMeida/" + m(str);
    }

    public static String p() {
        StringBuilder sb6 = new StringBuilder();
        j1.i();
        sb6.append(j1.u().e());
        sb6.append("backupRecover/");
        return sb6.toString();
    }

    public static String q() {
        StringBuilder sb6 = new StringBuilder();
        j1.i();
        sb6.append(j1.u().e());
        sb6.append("backupRecoverCopy/");
        return sb6.toString();
    }

    public static LinkedList r(LinkedList linkedList, LinkedList linkedList2) {
        if (linkedList == null || linkedList2 == null || linkedList.isEmpty() || linkedList.size() * 2 != linkedList2.size()) {
            return null;
        }
        LinkedList linkedList3 = new LinkedList();
        HashMap map = new HashMap();
        Iterator it = linkedList2.iterator();
        Iterator it5 = linkedList.iterator();
        long jLongValue = 0;
        long jLongValue2 = 0;
        while (it5.hasNext()) {
            String str = (String) it5.next();
            if (it.hasNext()) {
                jLongValue = ((Long) it.next()).longValue();
                if (it.hasNext()) {
                    jLongValue2 = ((Long) it.next()).longValue();
                }
            }
            int size = map.size();
            if (map.get(str) != null) {
                size = ((Integer) map.get(str)).intValue();
            } else {
                map.put(str, Integer.valueOf(size));
            }
            linkedList3.add(new h(size, str, jLongValue, jLongValue2));
        }
        return linkedList3;
    }

    public static qg1.p s(long j16) {
        qg1.p pVar = new qg1.p();
        String strG = w0.g(false);
        if (TextUtils.isEmpty(strG)) {
            strG = w0.k();
        }
        pVar.f336813d = strG;
        pVar.f336814e = Build.MANUFACTURER;
        pVar.f336815f = w0.m();
        pVar.f336816g = "Android";
        pVar.f336817h = Build.VERSION.RELEASE;
        int i16 = lf.f366626g;
        pVar.f336818i = i16;
        pVar.f336819m = j16;
        m2.j("MicroMsg.BackupUtil", "getBackupStartGeneralInfo WechatVersion[%s], freespace[%d], deviceId[%s]", Integer.valueOf(i16), Long.valueOf(j16), pVar.f336813d);
        return pVar;
    }

    public static List t() {
        LinkedList linkedList;
        if (f444562b != null) {
            return f444562b;
        }
        synchronized (l.class) {
            linkedList = new LinkedList();
            for (String str : b2.f314110p) {
                linkedList.add(str);
            }
            linkedList.add("weixin");
            linkedList.add("weibo");
            linkedList.add("qqmail");
            linkedList.add("fmessage");
            linkedList.add("tmessage");
            linkedList.add("qmessage");
            linkedList.add("qqsync");
            linkedList.add("floatbottle");
            linkedList.add("lbsapp");
            linkedList.add("shakeapp");
            linkedList.add("medianote");
            linkedList.add("qqfriend");
            linkedList.add("readerapp");
            linkedList.add("newsapp");
            linkedList.add("blogapp");
            linkedList.add("facebookapp");
            linkedList.add("masssendapp");
            linkedList.add("meishiapp");
            linkedList.add("feedsapp");
            linkedList.add("voipapp");
            linkedList.add("officialaccounts");
            linkedList.add("helper_entry");
            linkedList.add("pc_share");
            linkedList.add("cardpackage");
            linkedList.add("voicevoipapp");
            linkedList.add("voiceinputapp");
            linkedList.add("linkedinplugin");
            linkedList.add("appbrandcustomerservicemsg");
            linkedList.add("service_officialaccounts");
            linkedList.add("BrandEcsTemplateMsg@fakeuser");
            f444562b = linkedList;
        }
        return linkedList;
    }

    public static LinkedList u(LinkedList linkedList) {
        LinkedList linkedList2 = new LinkedList();
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                linkedList2.add(((i) it.next()).f444555d);
            }
        }
        return linkedList2;
    }

    public static int v(String str) {
        String[] strArrSplit = str.split("\\.");
        return u.c(new byte[]{(byte) (x8.O(strArrSplit[0], 0) & 255), (byte) (x8.O(strArrSplit[1], 0) & 255), (byte) (x8.O(strArrSplit[2], 0) & 255), (byte) (x8.O(strArrSplit[3], 0) & 255)});
    }

    public static String w(float f16) {
        return f16 == 0.0f ? "0" : f16 < 1024.0f ? "< 1 KB" : f16 < 1048576.0f ? String.format("%dKB", Integer.valueOf(Math.round(f16 / 1024.0f))) : f16 < 1.0737418E9f ? String.format("%.1fMB", Float.valueOf((f16 / 1024.0f) / 1024.0f)) : String.format("%.1fGB", Float.valueOf(((f16 / 1024.0f) / 1024.0f) / 1024.0f));
    }

    public static String x(gc gcVar, int i16, String str) {
        LinkedList linkedList;
        nh5 nh5Var;
        if (gcVar.f399781u == i16 && (nh5Var = gcVar.f399779s) != null) {
            return rj.k.g(nh5Var.f405660f.f181696a);
        }
        LinkedList linkedList2 = gcVar.f399778r;
        if (linkedList2 != null && (linkedList = gcVar.f399777q) != null) {
            Iterator it = linkedList2.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                if (((ph5) it.next()).f407379d == i16) {
                    String str2 = ((oh5) linkedList.get(i17)).f406577d;
                    if (x8.K0(str) || str2.endsWith(str)) {
                        if (w6.k(o(str2) + str2)) {
                            return str2;
                        }
                        return null;
                    }
                }
                i17++;
            }
        }
        return null;
    }

    public static int y(gc gcVar, int i16) {
        LinkedList linkedList;
        if (gcVar.f399781u == i16) {
            nh5 nh5Var = gcVar.f399779s;
            if (nh5Var == null) {
                return 0;
            }
            return nh5Var.f405660f.f181696a.length;
        }
        LinkedList linkedList2 = gcVar.f399778r;
        if (linkedList2 != null && (linkedList = gcVar.f399777q) != null) {
            Iterator it = linkedList2.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                if (((ph5) it.next()).f407379d == i16) {
                    String str = ((oh5) linkedList.get(i17)).f406577d;
                    return (int) w6.l(o(str) + str);
                }
                i17++;
            }
        }
        return 0;
    }

    public static byte[] z(gc gcVar, int i16) {
        LinkedList linkedList;
        nh5 nh5Var;
        if (gcVar.f399781u == i16 && (nh5Var = gcVar.f399779s) != null) {
            return nh5Var.f405660f.f181696a;
        }
        LinkedList linkedList2 = gcVar.f399778r;
        if (linkedList2 != null && (linkedList = gcVar.f399777q) != null) {
            Iterator it = linkedList2.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                if (((ph5) it.next()).f407379d == i16) {
                    String str = ((oh5) linkedList.get(i17)).f406577d;
                    String str2 = o(str) + str;
                    int iL = (int) w6.l(str2);
                    if (iL != 0 && iL <= 1048576) {
                        return w6.O(str2, 0, -1);
                    }
                    m2.e("MicroMsg.BackupUtil", "thumb not exist or  too big!", null);
                    return null;
                }
                i17++;
            }
        }
        return null;
    }
}
