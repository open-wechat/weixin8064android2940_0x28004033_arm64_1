package z04;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.yk;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import iw1.d0;
import iw1.e0;
import java.util.Locale;
import kotlin.jvm.internal.o;
import rg0.j1;
import vn.w0;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f440987a = new b();

    public final boolean a(yk networkMgr) {
        SnsMethodCalculate.markStartTimeMs("checkAutoPlay", "com.tencent.mm.plugin.sns.util.SnsAutoPlayUtil");
        o.g(networkMgr, "networkMgr");
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_sns_video_autoplay, 0) == 1;
        String strM = w0.m();
        Locale locale = Locale.getDefault();
        o.f(locale, "getDefault(...)");
        String lowerCase = strM.toLowerCase(locale);
        o.f(lowerCase, "toLowerCase(...)");
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_sns_video_autoplay_disable_device, "", true);
        if (!x8.K0(strFa)) {
            o.d(strFa);
            if (wk5.n0.y(strFa, lowerCase, false)) {
                m2.j("MicroMsg.SnsAutoPlayUtil", "model %s is hit, expt:%s", lowerCase, strFa);
                z16 = false;
            }
        }
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("is2GOr3G", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
            int i16 = networkMgr.f161746b;
            boolean z17 = i16 == 2 || i16 == 3;
            SnsMethodCalculate.markEndTimeMs("is2GOr3G", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
            if (z17) {
                m2.j("MicroMsg.SnsAutoPlayUtil", "2G/3G autoplay false", null);
            } else {
                SnsMethodCalculate.markStartTimeMs("isWifi", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
                zBooleanValue = networkMgr.f161746b == 5;
                SnsMethodCalculate.markEndTimeMs("isWifi", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
                if (zBooleanValue) {
                    m2.j("MicroMsg.SnsAutoPlayUtil", "wifi autoplay true", null);
                    zBooleanValue = true;
                } else {
                    Object objM = j1.u().d().m(y2.USERINFO_WEIXIN_SNSAUTOPLAY_AUTOSYNC_BOOLEAN, Boolean.TRUE);
                    o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
                    zBooleanValue = ((Boolean) objM).booleanValue();
                }
            }
        } else {
            m2.j("MicroMsg.SnsAutoPlayUtil", "autoPlay DynamicConfig false", null);
            zBooleanValue = z16;
        }
        m2.j("MicroMsg.SnsAutoPlayUtil", "autoPlay:%s", Boolean.valueOf(zBooleanValue));
        SnsMethodCalculate.markEndTimeMs("checkAutoPlay", "com.tencent.mm.plugin.sns.util.SnsAutoPlayUtil");
        return zBooleanValue;
    }
}
