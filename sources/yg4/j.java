package yg4;

import android.os.SystemClock;
import com.tencent.mm.jni.utils.UtilsJni;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import nt0.w1;
import rg0.j1;
import rg0.m;
import rj.v;
import wq4.nh5;
import wq4.wt4;
import wq4.xt4;

/* loaded from: classes10.dex */
public abstract class j {
    public static String a(byte[] bArr) {
        StringBuilder sb6 = new StringBuilder();
        for (byte b16 : bArr) {
            String hexString = Integer.toHexString(b16 & 255);
            if (hexString.length() < 2) {
                sb6.append('0');
            }
            sb6.append(hexString);
        }
        return sb6.toString();
    }

    public static void b(l lVar) {
        if (lVar.f436641a == -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j16 = lVar.f436641a;
        if (jElapsedRealtime < j16) {
            lVar.f436641a = jElapsedRealtime;
            lVar.f436642b += jElapsedRealtime;
            String.format("Rebooted, need to add additional %d ms, now elapsed %d ms", Long.valueOf(jElapsedRealtime), Long.valueOf(lVar.f436642b));
        } else {
            lVar.f436642b += jElapsedRealtime - j16;
            lVar.f436641a = jElapsedRealtime;
        }
    }

    public static byte[] c(List list) throws NoSuchAlgorithmException {
        if (list == null) {
            throw new IllegalArgumentException("pattern is null");
        }
        int size = list.size();
        byte[] bArr = new byte[size];
        for (int i16 = 0; i16 < size; i16++) {
            k kVar = (k) list.get(i16);
            bArr[i16] = (byte) ((kVar.f436639a * 3) + kVar.f436640b + 1);
        }
        StringBuilder sb6 = new StringBuilder();
        for (int i17 = 0; i17 < size; i17++) {
            sb6.append((int) bArr[i17]);
        }
        String string = sb6.toString();
        return rj.k.g((rj.k.g((rj.k.g(string.getBytes()) + w1.s()).getBytes()) + string).getBytes()).getBytes();
    }

    public static byte[] d(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i16 = 0; i16 < bArr.length - 1; i16 += 2) {
            byteArrayOutputStream.write(("0123456789abcdef".indexOf(Character.toLowerCase(bArr[i16])) << 4) | "0123456789abcdef".indexOf(Character.toLowerCase(bArr[i16 + 1])));
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static boolean e() throws IOException {
        Object objL;
        l lVar;
        r2 r2VarD = j1.u().d();
        if (r2VarD == null || (objL = r2VarD.l(339971, null)) == null) {
            lVar = new l();
        } else {
            l lVar2 = new l();
            lVar2.a(h((String) objL));
            lVar = lVar2;
        }
        if (lVar.f436641a != -1) {
            b(lVar);
            long j16 = lVar.f436642b;
            if (j16 / 1000 < 600) {
                i.i(lVar.f436641a, j16);
                return true;
            }
            i.f();
        }
        return false;
    }

    public static boolean f() throws IOException {
        l lVarA = i.a();
        if (lVarA.f436641a != -1) {
            b(lVarA);
            long j16 = lVarA.f436642b;
            if (j16 / 1000 < 600) {
                i.h(lVarA.f436641a, j16);
                return true;
            }
            i.e();
        }
        return false;
    }

    public static boolean g() {
        if (!j1.a() || m.s()) {
            m2.s("MicroMsg.GestureUtil", "not login !!", null);
            return false;
        }
        xt4 xt4VarC = i.c();
        wt4 wt4VarB = i.b();
        boolean z16 = xt4VarC == null;
        boolean z17 = wt4VarB == null;
        boolean zJ = !z16 ? j(xt4VarC) : false;
        Object[] objArr = new Object[3];
        objArr[0] = xt4VarC;
        objArr[1] = Integer.valueOf(xt4VarC == null ? -1 : xt4VarC.f414635f);
        objArr[2] = Boolean.valueOf(zJ);
        m2.j("MicroMsg.GestureUtil", "tom isUserSetWalletLock serverInfo:%s status:%d  svrinfoValid:%s", objArr);
        boolean zI = !z17 ? i(wt4VarB) : false;
        Object[] objArr2 = new Object[3];
        objArr2[0] = wt4VarB;
        objArr2[1] = Integer.valueOf(wt4VarB != null ? wt4VarB.f413719g : -1);
        objArr2[2] = Boolean.valueOf(zI);
        m2.j("MicroMsg.GestureUtil", "tom isUserSetWalletLock localBuff:%s status:%d  localBuffValid:%s", objArr2);
        try {
            if (!zJ) {
                if (zI) {
                    m2.j("MicroMsg.GestureUtil", "Info is invalid but buff is valid, we trust buff this time.", null);
                    return wt4VarB.f413719g == 1;
                }
                m2.s("MicroMsg.GestureUtil", "Both buff & info are invalid, do not activate this time and wait for next sync.", null);
                return false;
            }
            if (!zI) {
                m2.j("MicroMsg.GestureUtil", "Info is valid but buf is invalid, we trust info this time.", null);
                return xt4VarC.f414635f == 1;
            }
            m2.j("MicroMsg.GestureUtil", "Both info & buff are valid, choose one to trust.", null);
            int i16 = xt4VarC.f414633d;
            int i17 = wt4VarB.f413717e;
            if (i16 > i17) {
                m2.j("MicroMsg.GestureUtil", "srvInfoVer:%d, localBuffVer:%d, srvInfo wins.", Integer.valueOf(i16), Integer.valueOf(wt4VarB.f413717e));
                return xt4VarC.f414635f == 1;
            }
            if (i16 == i17) {
                m2.j("MicroMsg.GestureUtil", "srvInfoVer:%d, localBuffVer:%d, draw.", Integer.valueOf(i16), Integer.valueOf(wt4VarB.f413717e));
                return xt4VarC.f414635f == 1;
            }
            m2.j("MicroMsg.GestureUtil", "srvInfoVer:%d, localBuffVer:%d, localBuff wins.", Integer.valueOf(i16), Integer.valueOf(wt4VarB.f413717e));
            return wt4VarB.f413719g == 1;
        } catch (Exception e16) {
            m2.n("MicroMsg.GestureUtil", e16, "isUserSetWalletLock throw an exception.", new Object[0]);
            return false;
        }
    }

    public static byte[] h(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i16 = 0;
        while (i16 < str.length()) {
            int i17 = i16 + 2;
            byteArrayOutputStream.write(Integer.parseInt(str.substring(i16, i17), 16));
            i16 = i17;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static boolean i(wt4 wt4Var) {
        nh5 nh5Var;
        com.tencent.mm.protobuf.g gVar;
        if (wt4Var == null || (nh5Var = wt4Var.f413720h) == null || (gVar = nh5Var.f405660f) == null) {
            return false;
        }
        byte[] bArr = gVar.f181696a;
        if (bArr.length == 0 || (bArr.length & 1) != 0) {
            return false;
        }
        long jLongValue = new v(wt4Var.f413716d).longValue();
        byte[] bArrD = d(bArr);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(wt4Var.f413717e);
        nh5 nh5Var2 = wt4Var.f413718f;
        if (nh5Var2.f405661g) {
            sb6.append(new String(nh5Var2.f405660f.f181696a));
        }
        sb6.append(jLongValue);
        int iDoEcdsaVerify = UtilsJni.doEcdsaVerify(c.f436632b, sb6.toString().getBytes(), bArrD);
        String.format("verifyPatternBuffer, ret:%d", Integer.valueOf(iDoEcdsaVerify));
        return iDoEcdsaVerify == 1;
    }

    public static boolean j(xt4 xt4Var) {
        nh5 nh5Var;
        com.tencent.mm.protobuf.g gVar;
        boolean z16 = false;
        if (xt4Var != null && (nh5Var = xt4Var.f414634e) != null && (gVar = nh5Var.f405660f) != null) {
            byte[] bArr = gVar.f181696a;
            if (bArr.length != 0 && (bArr.length & 1) == 0) {
                byte[] bArrD = d(bArr);
                long jLongValue = new v(j1.b().h()).longValue();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(xt4Var.f414633d);
                sb6.append(jLongValue);
                int iDoEcdsaVerify = UtilsJni.doEcdsaVerify(c.f436632b, sb6.toString().getBytes(), bArrD);
                if ((iDoEcdsaVerify != 1 && xt4Var.f414635f == 1) || (iDoEcdsaVerify == 1 && xt4Var.f414635f == 0)) {
                    z16 = true;
                }
                String.format("verifyPatternInfo, verifyRes:%d ret:%b", Integer.valueOf(iDoEcdsaVerify), Boolean.valueOf(z16));
            }
        }
        return z16;
    }
}
