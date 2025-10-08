package zr;

import com.tencent.mm.plugin.appbrand.floatball.AppBrandFloatBallHelper$AppBrandContentFloatBallEvent;
import com.tencent.mm.plugin.appbrand.jsapi.openvoice.AppBrandVoIP1v1FloatBallEvent;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class a5 extends zh1.h0 {
    @Override // zh1.h0, zh1.a0
    public void M(BallInfo ballInfo) {
    }

    @Override // zh1.h0, zh1.a0
    public void M0(BallInfo ballInfo) {
        int i16;
        if (ballInfo != null && (i16 = ballInfo.f87634d) == 1 && i16 == 1 && ballInfo.G != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFloatBallHelper", "handleBallInfoAdded, appbrand content float ball", null);
            String string = ballInfo.G.getString("appId");
            AppBrandFloatBallHelper$AppBrandContentFloatBallEvent appBrandFloatBallHelper$AppBrandContentFloatBallEvent = new AppBrandFloatBallHelper$AppBrandContentFloatBallEvent();
            appBrandFloatBallHelper$AppBrandContentFloatBallEvent.f73632d = 2;
            com.tencent.mm.plugin.appbrand.ipc.j0.b(string, appBrandFloatBallHelper$AppBrandContentFloatBallEvent);
        }
    }

    @Override // zh1.a0
    public void k0(BallInfo ballInfo) {
        com.tencent.mm.plugin.appbrand.service.b5 b5Var;
        com.tencent.mm.plugin.appbrand.service.b5 b5Var2;
        com.tencent.mm.plugin.appbrand.service.b5 b5Var3;
        com.tencent.mm.plugin.appbrand.service.b5 b5Var4;
        com.tencent.mm.plugin.appbrand.service.b5 b5Var5;
        if (ballInfo == null) {
            return;
        }
        int i16 = ballInfo.f87634d;
        if (i16 == 1 || (i16 == 20 && ballInfo.f87635e == 1)) {
            if (ballInfo.G != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFloatBallHelper", "handleBallInfoClicked, openAppBrand ballInfo:%s", ballInfo);
                String string = ballInfo.G.getString("appId");
                String string2 = ballInfo.G.getString(gl.d4.COL_USERNAME);
                int i17 = ballInfo.G.getInt("versionType");
                if ((x8.K0(string2) && x8.K0(string)) || (b5Var = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class)) == null) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFloatBallHelper", "openAppBrand, launch:%s#%s", string, Integer.valueOf(i17));
                if (!fa1.b.a()) {
                    AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
                    appBrandStatObject.f82713f = 1131;
                    ((oc) b5Var).Fa(com.tencent.mm.sdk.platformtools.a3.f181960a, string2, string, i17, -1, null, appBrandStatObject);
                    return;
                }
                j11.w0 w0Var = new j11.w0();
                w0Var.f275950a = string2;
                w0Var.f275952b = string;
                w0Var.f275954c = i17;
                w0Var.f275956d = -1;
                w0Var.f275960f = null;
                w0Var.f275967k = 1131;
                w0Var.f275955c0 = true;
                ((oc) b5Var).Ia(com.tencent.mm.sdk.platformtools.a3.f181960a, w0Var);
                return;
            }
            return;
        }
        if (i16 == 17) {
            if (i16 == 17) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "handleBallInfoClicked, appbrand voip float ball", null);
                String string3 = ballInfo.G.getString("appId");
                String string4 = ballInfo.G.getString(gl.d4.COL_USERNAME);
                int i18 = ballInfo.G.getInt("versionType");
                AppBrandStatObject appBrandStatObject2 = new AppBrandStatObject();
                appBrandStatObject2.f82713f = 1131;
                if ((x8.K0(string4) && x8.K0(string3)) || (b5Var5 = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class)) == null) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "openAppBrand, launch:%s#%s", string3, Integer.valueOf(i18));
                ((oc) b5Var5).Fa(com.tencent.mm.sdk.platformtools.a3.f181960a, string4, string3, i18, -1, null, appBrandStatObject2);
                return;
            }
            return;
        }
        if (i16 == 19) {
            if (i16 == 19) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "handleBallInfoClicked, appbrand voip float ball", null);
                String string5 = ballInfo.G.getString("appId");
                String string6 = ballInfo.G.getString(gl.d4.COL_USERNAME);
                int i19 = ballInfo.G.getInt("versionType");
                AppBrandStatObject appBrandStatObject3 = new AppBrandStatObject();
                appBrandStatObject3.f82713f = 1131;
                if ((x8.K0(string6) && x8.K0(string5)) || (b5Var4 = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class)) == null) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "openAppBrand, launch:%s#%s", string5, Integer.valueOf(i19));
                ((oc) b5Var4).Fa(com.tencent.mm.sdk.platformtools.a3.f181960a, string6, string5, i19, -1, null, appBrandStatObject3);
                return;
            }
            return;
        }
        if (i16 == 40) {
            com.tencent.mm.plugin.appbrand.floatball.c1.z2(ballInfo);
            return;
        }
        if (i16 == 7) {
            if (fa1.b.a() && ballInfo.f87634d == 7) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "handleBallInfoClicked, appbrand voip float ball", null);
                String string7 = ballInfo.G.getString("appId");
                String string8 = ballInfo.G.getString(gl.d4.COL_USERNAME);
                int i26 = ballInfo.G.getInt("versionType");
                AppBrandStatObject appBrandStatObject4 = new AppBrandStatObject();
                appBrandStatObject4.f82713f = 1131;
                if ((x8.K0(string8) && x8.K0(string7)) || (b5Var3 = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class)) == null) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "openAppBrand, launch:%s#%s", string7, Integer.valueOf(i26));
                ((oc) b5Var3).Fa(com.tencent.mm.sdk.platformtools.a3.f181960a, string8, string7, i26, -1, null, appBrandStatObject4);
                return;
            }
            return;
        }
        if (i16 == 33 && fa1.b.a() && ballInfo.f87634d == 33) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandBluetoothFloatBallHelper", "handleBallInfoClicked, appbrand voip float ball", null);
            String string9 = ballInfo.G.getString("appId");
            String string10 = ballInfo.G.getString(gl.d4.COL_USERNAME);
            int i27 = ballInfo.G.getInt("versionType");
            AppBrandStatObject appBrandStatObject5 = new AppBrandStatObject();
            appBrandStatObject5.f82713f = 1131;
            if ((x8.K0(string10) && x8.K0(string9)) || (b5Var2 = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class)) == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandBluetoothFloatBallHelper", "openAppBrand, launch:%s#%s", string9, Integer.valueOf(i27));
            ((oc) b5Var2).Fa(com.tencent.mm.sdk.platformtools.a3.f181960a, string10, string9, i27, -1, null, appBrandStatObject5);
        }
    }

    @Override // zh1.a0
    public void w0(BallInfo ballInfo) {
        if (ballInfo == null) {
            return;
        }
        int i16 = ballInfo.f87634d;
        if (i16 == 19) {
            if (i16 != 19 || ballInfo.G == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "handleBallInfoClicked, appbrand voip float ball", null);
            String string = ballInfo.G.getString("appId");
            AppBrandVoIP1v1FloatBallEvent appBrandVoIP1v1FloatBallEvent = new AppBrandVoIP1v1FloatBallEvent();
            appBrandVoIP1v1FloatBallEvent.f77607d = 1;
            com.tencent.mm.plugin.appbrand.ipc.j0.b(string, appBrandVoIP1v1FloatBallEvent);
            return;
        }
        if (i16 == 1 && i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFloatBallHelper", "handleBallInfoRemoved, appbrand content float ball", null);
            String string2 = ballInfo.G.getString("appId");
            AppBrandFloatBallHelper$AppBrandContentFloatBallEvent appBrandFloatBallHelper$AppBrandContentFloatBallEvent = new AppBrandFloatBallHelper$AppBrandContentFloatBallEvent();
            appBrandFloatBallHelper$AppBrandContentFloatBallEvent.f73632d = 1;
            com.tencent.mm.plugin.appbrand.ipc.j0.b(string2, appBrandFloatBallHelper$AppBrandContentFloatBallEvent);
        }
    }
}
