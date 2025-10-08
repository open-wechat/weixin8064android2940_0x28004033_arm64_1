package yy0;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.nh5;
import wq4.oh5;

/* loaded from: classes4.dex */
public abstract class j1 {
    public static nh5 a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        return nh5Var;
    }

    public static String b(com.tencent.mm.protobuf.g gVar) {
        if (gVar == null) {
            return null;
        }
        return gVar.i();
    }

    public static boolean c(oh5... oh5VarArr) {
        if (oh5VarArr == null) {
            return false;
        }
        for (oh5 oh5Var : oh5VarArr) {
            if (oh5Var == null || x8.K0(g(oh5Var))) {
                return false;
            }
        }
        return true;
    }

    public static byte[] d(nh5 nh5Var) {
        com.tencent.mm.protobuf.g gVar;
        if (nh5Var == null || (gVar = nh5Var.f405660f) == null) {
            return null;
        }
        return gVar.g();
    }

    public static byte[] e(nh5 nh5Var, byte[] bArr) {
        com.tencent.mm.protobuf.g gVar;
        return (nh5Var == null || (gVar = nh5Var.f405660f) == null) ? bArr : gVar.g();
    }

    public static String f(nh5 nh5Var) {
        com.tencent.mm.protobuf.g gVar;
        if (nh5Var == null || (gVar = nh5Var.f405660f) == null) {
            return null;
        }
        return gVar.i();
    }

    public static String g(oh5 oh5Var) {
        if (oh5Var == null) {
            return null;
        }
        return oh5Var.f406577d;
    }

    public static nh5 h(String str, boolean z16) {
        if (str == null) {
            return null;
        }
        byte[] bArrDecode = z16 ? Base64.decode(str, 0) : str.getBytes();
        if (bArrDecode == null) {
            return null;
        }
        nh5 nh5Var = new nh5();
        nh5Var.d(bArrDecode);
        return nh5Var;
    }

    public static oh5 i(String str) {
        if (str == null) {
            return null;
        }
        oh5 oh5Var = new oh5();
        oh5Var.c(str);
        return oh5Var;
    }
}
