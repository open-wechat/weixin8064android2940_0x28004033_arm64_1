package ze4;

import com.tencent.mm.plugin.appbrand.jsapi.g6;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import me4.f1;
import rf4.u1;
import rf4.x1;
import rg0.j1;

/* loaded from: classes10.dex */
public abstract class a {
    public static boolean a(String str, boolean z16) {
        r4 r4VarH = r4.H("mmkv.wallet");
        if (z16) {
            r4VarH.putInt(str, 5);
            return z16;
        }
        int i16 = r4VarH.getInt(str, 0);
        m2.j("MicroMsg.WalletUtil", "soter:  %s supportCount is %s", str, Integer.valueOf(i16));
        if (i16 <= 0) {
            return z16;
        }
        r4VarH.putInt(str, i16 - 1);
        return true;
    }

    public static boolean b() {
        fq2.a aVar = (fq2.a) j1.s(fq2.a.class);
        if (aVar == null) {
            m2.s("MicroMsg.WalletUtil", "no finger mgr!", null);
            return false;
        }
        x1 x1VarDa = f1.aa().da();
        u1 u1VarP = x1VarDa.p();
        g0.INSTANCE.y(g6.CTRL_INDEX, 0);
        m2.j("MicroMsg.WalletUtil", "support faceid: %s, %s, %s", Boolean.valueOf(aVar.i6()), Boolean.valueOf(u1VarP.h()), Boolean.valueOf(x1VarDa.w()));
        return aVar.i6() && u1VarP.h() && x1VarDa.w();
    }

    public static boolean c() {
        fq2.a aVar = (fq2.a) j1.s(fq2.a.class);
        StringBuilder sb6 = new StringBuilder("mgr==null?");
        sb6.append(aVar == null);
        m2.j("MicroMsg.WalletUtil", sb6.toString(), null);
        if (aVar != null) {
            m2.j("MicroMsg.WalletUtil", " mgr.isSupportAndLoadSuccess()=" + aVar.H6(), null);
        }
        x1 x1VarDa = f1.aa().da();
        u1 u1VarP = x1VarDa.p();
        StringBuilder sb7 = new StringBuilder("config==null?");
        sb7.append(u1VarP == null);
        m2.j("MicroMsg.WalletUtil", sb7.toString(), null);
        if (u1VarP != null) {
            m2.j("MicroMsg.WalletUtil", "config.isSupportTouchPay()=" + u1VarP.h(), null);
        }
        m2.j("MicroMsg.WalletUtil", "userInfoManger.isReg()=" + x1VarDa.w(), null);
        return aVar != null && aVar.H6() && u1VarP != null && u1VarP.h() && x1VarDa.w();
    }
}
