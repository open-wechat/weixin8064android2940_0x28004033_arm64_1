package z75;

import android.content.Context;
import android.net.ConnectivityManager;
import android.telephony.TelephonyManager;
import android.util.Base64;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPTestEncodeBitrate;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPTestEncodeFps;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPTestEncodeIPeriod;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPTestEncodeInterval;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPTestEncodeParam;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPTestEncodeRsLevel;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUse1080P;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUse264;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUse320P;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUse480P;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUse640P;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUse720P;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUseVcodec;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUseVcodec2;
import com.tencent.mm.repairer.config.voip.encode.RepairerConfigVoIPUseVcodecMix;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.r1;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import r53.i3;
import rg0.j1;
import tw4.e1;
import v55.c1;

/* loaded from: classes10.dex */
public final class u {

    /* renamed from: a */
    public static final u f442664a = new u();

    /* renamed from: b */
    public static long f442665b;

    public static final u75.a d(byte[] bArr) {
        int i16 = 0;
        for (int i17 = 0; i17 < 4; i17++) {
            i16 |= (bArr[i17 + 8] & 255) << (i17 * 8);
        }
        return new u75.a(bArr[2], bArr[3], bArr[4], bArr[5], bArr[6], bArr[7], i16);
    }

    public static final void g(di5.l lVar, de4.c cVar) {
        m2.j("MicroMsg.ILinkVoIPHelper", "sendRudpMsg: " + cVar.f210635d, null);
        byte[] byteArray = cVar.toByteArray();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteArray.length);
        byteBufferAllocateDirect.put(byteArray);
        lVar.invoke(byteBufferAllocateDirect);
    }

    public final boolean a(Context context, String toUser) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(toUser, "toUser");
        m2.j("MicroMsg.ILinkVoIPHelper", "checkFreqAndBlackList() called with: context = " + context + ", toUser = " + toUser, null);
        if (!x8.K0(toUser)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - f442665b;
            if (!(1 <= jCurrentTimeMillis && jCurrentTimeMillis < 2000)) {
                f442665b = System.currentTimeMillis();
                if (((u1) ((i3) j1.s(i3.class))).fa().n(toUser, true) == null) {
                    return false;
                }
                if (!((u1) ((i3) j1.s(i3.class))).fa().n(toUser, true).r2()) {
                    return true;
                }
                r1 r1Var = new r1(a3.f181960a);
                r1Var.g(context.getString(R.string.kcq));
                r1Var.n(context.getString(R.string.vi));
                r1Var.l(t.f442660a);
                r1Var.o();
                return false;
            }
        }
        return false;
    }

    public final boolean b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        int iO = j1.d().o();
        m2.j("MicroMsg.ILinkVoIPHelper", "startVoipVideoCall getNowStatus " + iO, null);
        if (iO == 4 || iO == 6) {
            return true;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.q(11518, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 4, 0);
        e1.i(context, R.string.wu, R.string.kcn);
        return false;
    }

    public final List c() {
        int i16;
        c1 c1Var = c1.f378898a;
        int iG = c1Var.g(new RepairerConfigVoIPTestEncodeParam());
        if (iG == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iG2 = c1Var.g(new RepairerConfigVoIPUse264());
        int iG3 = c1Var.g(new RepairerConfigVoIPUseVcodec2());
        int iG4 = c1Var.g(new RepairerConfigVoIPUseVcodec());
        int iG5 = c1Var.g(new RepairerConfigVoIPUseVcodecMix());
        ArrayList arrayList2 = new ArrayList();
        if (iG2 == 1) {
            arrayList2.add(8);
        }
        if (iG3 == 1) {
            arrayList2.add(16);
        }
        if (iG4 == 1) {
            arrayList2.add(2);
        }
        if (iG5 == 1) {
            arrayList2.add(32);
        }
        int iG6 = c1Var.g(new RepairerConfigVoIPUse1080P());
        int iG7 = c1Var.g(new RepairerConfigVoIPUse720P());
        int iG8 = c1Var.g(new RepairerConfigVoIPUse640P());
        int iG9 = c1Var.g(new RepairerConfigVoIPUse480P());
        int iG10 = c1Var.g(new RepairerConfigVoIPUse320P());
        ArrayList arrayList3 = new ArrayList();
        if (iG6 == 1) {
            arrayList3.add(12);
        }
        if (iG7 == 1) {
            arrayList3.add(10);
        }
        if (iG8 == 1) {
            arrayList3.add(8);
        }
        if (iG9 == 1) {
            arrayList3.add(6);
        }
        if (iG10 == 1) {
            arrayList3.add(4);
        }
        int iG11 = c1Var.g(new RepairerConfigVoIPTestEncodeFps());
        int iG12 = c1Var.g(new RepairerConfigVoIPTestEncodeIPeriod());
        int iG13 = c1Var.g(new RepairerConfigVoIPTestEncodeInterval());
        int iG14 = c1Var.g(new RepairerConfigVoIPTestEncodeRsLevel());
        int iG15 = c1Var.g(new RepairerConfigVoIPTestEncodeBitrate());
        if (iG != 3) {
            byte[] bArr = new byte[12];
            bArr[4] = (byte) iG11;
            bArr[5] = (byte) iG12;
            bArr[6] = (byte) iG13;
            bArr[7] = (byte) iG14;
            bArr[8] = (byte) (iG15 & 65535);
            bArr[9] = (byte) ((iG15 >>> 8) & 65535);
            bArr[10] = (byte) ((iG15 >>> 16) & 65535);
            bArr[11] = (byte) ((iG15 >>> 24) & 65535);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                bArr[2] = (byte) ((Integer) it.next()).intValue();
                Iterator it5 = arrayList3.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        i16 = 1;
                        break;
                    }
                    bArr[3] = (byte) ((Integer) it5.next()).intValue();
                    arrayList.add(d(bArr));
                    i16 = 1;
                    if (iG == 1) {
                        break;
                    }
                }
                if (iG == i16) {
                    break;
                }
            }
        } else {
            try {
                JSONArray jSONArray = new JSONArray(j1.u().d().v(y2.USERINFO_VOIP_QOS_CUSTOM_STRING, ""));
                int length = jSONArray.length();
                for (int i17 = 0; i17 < length; i17++) {
                    byte[] bArrDecode = Base64.decode(jSONArray.getString(i17), 0);
                    kotlin.jvm.internal.o.d(bArrDecode);
                    arrayList.add(d(bArrDecode));
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.ILinkVoIPHelper", "use custom qos config fail:" + e16.getLocalizedMessage(), null);
            }
        }
        return arrayList;
    }

    public final String e() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean zBooleanValue;
        Object systemService = a3.f181960a.getSystemService("connectivity");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(connectivityManager, new Object[0]);
            kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            zBooleanValue = ((Boolean) objInvoke).booleanValue();
        } catch (Exception unused) {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            m2.j("MicroMsg.ILinkVoIPHelper", "mobile network not connectedorconnecting", null);
            return "";
        }
        Object systemService2 = a3.f181960a.getSystemService("phone");
        kotlin.jvm.internal.o.e(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        String simOperator = ((TelephonyManager) systemService2).getSimOperator();
        if (simOperator == null || simOperator.length() < 3) {
            m2.j("MicroMsg.ILinkVoIPHelper", "nic_op NULL", null);
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        String strSubstring = simOperator.substring(0, 3);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        sb6.append(strSubstring);
        sb6.append(':');
        String strSubstring2 = simOperator.substring(3, simOperator.length());
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        sb6.append(strSubstring2);
        return sb6.toString();
    }

    public final int f() {
        String strC = w4.c(a3.f181960a);
        m2.j("MicroMsg.ILinkVoIPHelper", "on network changed: " + strC, null);
        if (strC != null) {
            int iHashCode = strC.hashCode();
            if (iHashCode != 1621) {
                if (iHashCode != 1652) {
                    if (iHashCode != 1683) {
                        if (iHashCode != 1714) {
                            if (iHashCode == 2664213 && strC.equals("WIFI")) {
                                return 4;
                            }
                        } else if (strC.equals("5G")) {
                            return 6;
                        }
                    } else if (strC.equals("4G")) {
                        return 5;
                    }
                } else if (strC.equals("3G")) {
                    return 3;
                }
            } else if (strC.equals("2G")) {
                return 1;
            }
        }
        return 0;
    }
}
