package yp3;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import nt0.kc;

/* loaded from: classes9.dex */
public final class o0 {

    /* renamed from: a */
    public static final o0 f438379a = new o0();

    /* renamed from: b */
    public static final oh5.g f438380b = oh5.h.a(m0.f438376d);

    /* renamed from: c */
    public static final oh5.g f438381c = oh5.h.a(n0.f438378d);

    public static final String c() {
        try {
            s0 s0Var = s0.f438391a;
            np3.p pVarC = s0Var.c();
            if (pVarC != null) {
                if (s0Var.g(pVarC.k().k())) {
                    lc3.a aVar = lc3.b.f297466a;
                    Context context = a3.f181960a;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    boolean zB = aVar.b(context);
                    return (zB && aVar.c()) ? "" : !zB ? s0Var.d(pVarC.p()) : f438379a.a(pVarC.m());
                }
                if (!s0Var.f(pVarC.k().k())) {
                    return s0Var.d(pVarC.p());
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.SettingsPluginWxkbHelper", "getSettingPluginAdStr, fail, reason:" + e16.getMessage(), null);
        }
        return "";
    }

    public final String a(np3.b enableTipsData) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(enableTipsData, "enableTipsData");
        String strO = k2.l() ? enableTipsData.o() : k2.m() ? enableTipsData.p() : !k2.j() ? enableTipsData.m() : enableTipsData.o();
        if (!x8.K0(strO)) {
            byte[] bytes = strO.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            String strG = rj.k.g(bytes);
            StringBuilder sb6 = new StringBuilder();
            Object value = ((oh5.n) f438380b).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            sb6.append((String) value);
            sb6.append('_');
            sb6.append(strG);
            String string = sb6.toString();
            if (!b().contains(string)) {
                b().putLong(string, kc.c());
                return strO;
            }
            int iK = enableTipsData.k();
            long jO = b().o(string);
            m2.j("MicroMsg.SettingsPluginWxkbHelper", "getEnableTips: days:" + iK + " lastTime:" + jO, null);
            if (!d(jO, iK)) {
                return strO;
            }
        }
        return "";
    }

    public final r4 b() {
        Object value = ((oh5.n) f438381c).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (r4) value;
    }

    public final boolean d(long j16, int i16) {
        long jC = kc.c() - j16;
        m2.j("MicroMsg.SettingsPluginWxkbHelper", "isTimeExpired() called with: lastTime = " + j16 + ", n = " + i16 + ",elapsedTime:" + jC, null);
        return jC > ((long) i16) * 86400000;
    }
}
