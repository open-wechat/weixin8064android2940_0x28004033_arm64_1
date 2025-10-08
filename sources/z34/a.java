package z34;

import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.mmdata.rpt.AppBrandTaskBar_AppearStruct;
import com.tencent.mm.autogen.mmdata.rpt.AppBrandTaskBar_ClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.AppBrandTaskBar_Feed_AddDeleteStruct;
import com.tencent.mm.autogen.mmdata.rpt.AppBrandTaskBar_Feed_AppearStruct;
import com.tencent.mm.feature.appbrand.support.c0;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandCommonUsedTransferData;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandLocationInfo;
import com.tencent.mm.plugin.appbrand.appusage.j0;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import yr.j;

/* loaded from: classes15.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public long f441393a = 0;

    /* renamed from: b, reason: collision with root package name */
    public String f441394b = "";

    public int a(int i16) {
        if (i16 == 1) {
            return 1;
        }
        if (i16 == 2) {
            return 4;
        }
        if (i16 == 3) {
            return 6;
        }
        if (i16 == 4) {
            return 5;
        }
        if (i16 == 6) {
            return 10;
        }
        if (i16 == 25) {
            return 8;
        }
        if (i16 != 21) {
            return i16 != 22 ? 0 : 8;
        }
        return 9;
    }

    public void b(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37, int i38, int i39, int i46, int i47) {
        AppBrandLocationInfo appBrandLocationInfo;
        m2.j("TaskBarReporter", "reportTaskBarAppear actionType:%d, weappCount:%d, commUsedWeAppCount:%d, myWeAppCount:%d\uff0centerSource:%d\uff0c isRefreshData:%d", Integer.valueOf(i16), Integer.valueOf(i18), Integer.valueOf(i38), Integer.valueOf(i36), Integer.valueOf(i46), Integer.valueOf(i47));
        AppBrandTaskBar_AppearStruct appBrandTaskBar_AppearStruct = new AppBrandTaskBar_AppearStruct();
        appBrandTaskBar_AppearStruct.f52503d = appBrandTaskBar_AppearStruct.b("session_id", this.f441394b, true);
        appBrandTaskBar_AppearStruct.f52504e = i16;
        appBrandTaskBar_AppearStruct.f52505f = i17;
        appBrandTaskBar_AppearStruct.f52506g = i18;
        appBrandTaskBar_AppearStruct.f52507h = i19;
        appBrandTaskBar_AppearStruct.f52508i = i26;
        appBrandTaskBar_AppearStruct.f52509j = i27;
        appBrandTaskBar_AppearStruct.f52510k = i28;
        appBrandTaskBar_AppearStruct.f52511l = i29;
        appBrandTaskBar_AppearStruct.f52512m = i36;
        appBrandTaskBar_AppearStruct.f52513n = i37;
        appBrandTaskBar_AppearStruct.f52518s = i38;
        appBrandTaskBar_AppearStruct.f52514o = i39;
        appBrandTaskBar_AppearStruct.f52515p = 0L;
        appBrandTaskBar_AppearStruct.f52516q = 0L;
        appBrandTaskBar_AppearStruct.f52517r = i46;
        appBrandTaskBar_AppearStruct.f52519t = i47;
        if (i38 > 0) {
            ((c0) ((j) n0.c(j.class))).da();
            AppBrandCommonUsedTransferData appBrandCommonUsedTransferData = j0.f72074m;
            String str = appBrandCommonUsedTransferData.f71936f;
            if (str == null) {
                str = "";
            }
            appBrandTaskBar_AppearStruct.f52525z = appBrandTaskBar_AppearStruct.b("commuse_extra_data", str, true);
            if (appBrandCommonUsedTransferData.f71934d) {
                appBrandTaskBar_AppearStruct.f52524y = appBrandTaskBar_AppearStruct.b("ssid_hash", appBrandCommonUsedTransferData.f71938h, true);
                appBrandTaskBar_AppearStruct.f52523x = appBrandTaskBar_AppearStruct.b("bssid_hash", appBrandCommonUsedTransferData.f71937g, true);
            }
            if (appBrandCommonUsedTransferData.f71935e && (appBrandLocationInfo = appBrandCommonUsedTransferData.f71939i) != null && appBrandLocationInfo.a()) {
                appBrandTaskBar_AppearStruct.f52521v = appBrandTaskBar_AppearStruct.b("latitude", "" + appBrandCommonUsedTransferData.f71939i.f71940d, true);
                appBrandTaskBar_AppearStruct.f52520u = appBrandTaskBar_AppearStruct.b("longitude", "" + appBrandCommonUsedTransferData.f71939i.f71941e, true);
                appBrandTaskBar_AppearStruct.f52522w = appBrandTaskBar_AppearStruct.b("accuracy", "" + appBrandCommonUsedTransferData.f71939i.f71944h, true);
            }
        }
        appBrandTaskBar_AppearStruct.k();
    }

    public void c(int i16, int i17, int i18, String str, int i19, int i26, int i27, int i28, String str2) {
        m2.j("TaskBarReporter", "reportTaskBarFeedAddDelete actionType:%d, actionChannel:%d, contentType:%d, contentId:%s, username:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, str2);
        AppBrandTaskBar_Feed_AddDeleteStruct appBrandTaskBar_Feed_AddDeleteStruct = new AppBrandTaskBar_Feed_AddDeleteStruct();
        appBrandTaskBar_Feed_AddDeleteStruct.f52543d = appBrandTaskBar_Feed_AddDeleteStruct.b("session_id", this.f441394b, true);
        appBrandTaskBar_Feed_AddDeleteStruct.f52544e = appBrandTaskBar_Feed_AddDeleteStruct.b("action_type", String.valueOf(i16), true);
        appBrandTaskBar_Feed_AddDeleteStruct.f52545f = i17;
        appBrandTaskBar_Feed_AddDeleteStruct.f52546g = i18;
        appBrandTaskBar_Feed_AddDeleteStruct.f52547h = appBrandTaskBar_Feed_AddDeleteStruct.b("content_id", str, true);
        appBrandTaskBar_Feed_AddDeleteStruct.f52548i = i19;
        appBrandTaskBar_Feed_AddDeleteStruct.f52549j = i26;
        appBrandTaskBar_Feed_AddDeleteStruct.f52550k = i27;
        appBrandTaskBar_Feed_AddDeleteStruct.f52551l = i28;
        appBrandTaskBar_Feed_AddDeleteStruct.f52553n = appBrandTaskBar_Feed_AddDeleteStruct.b("app_username", str2, true);
        appBrandTaskBar_Feed_AddDeleteStruct.k();
    }

    public void d(int i16, int i17, String str, int i18, String str2, String str3, int i19, int i26, String str4) {
        AppBrandTaskBar_Feed_AppearStruct appBrandTaskBar_Feed_AppearStruct = new AppBrandTaskBar_Feed_AppearStruct();
        appBrandTaskBar_Feed_AppearStruct.f52554d = appBrandTaskBar_Feed_AppearStruct.b("session_id", this.f441394b, true);
        appBrandTaskBar_Feed_AppearStruct.f52555e = i16;
        appBrandTaskBar_Feed_AppearStruct.f52556f = i17;
        appBrandTaskBar_Feed_AppearStruct.f52557g = appBrandTaskBar_Feed_AppearStruct.b("conent_list", str, true);
        appBrandTaskBar_Feed_AppearStruct.f52558h = i18;
        appBrandTaskBar_Feed_AppearStruct.f52562l = appBrandTaskBar_Feed_AppearStruct.b(ConstantsKinda.INTENT_LITEAPP_EXTRA_DATA, str3, true);
        appBrandTaskBar_Feed_AppearStruct.f52561k = i19;
        appBrandTaskBar_Feed_AppearStruct.f52565o = appBrandTaskBar_Feed_AppearStruct.b(d4.COL_USERNAME, str4, true);
        appBrandTaskBar_Feed_AppearStruct.f52563m = this.f441393a;
        if (i17 == 14) {
            appBrandTaskBar_Feed_AppearStruct.f52564n = i26;
        }
        if (str2 != null) {
            appBrandTaskBar_Feed_AppearStruct.f52559i = appBrandTaskBar_Feed_AppearStruct.b("icon_appid", str2, true);
        }
        appBrandTaskBar_Feed_AppearStruct.k();
    }

    public void e(int i16, int i17, String str, int i18, String str2, String str3, int i19, String str4) {
        m2.j("TaskBarReporter", "reportTaskBarFeedClick pageType:%d, pageFeedIndex:%d, contentId:%s, extraData:%s, isRefreshData:%d, username:%s", Integer.valueOf(i16), Integer.valueOf(i17), str, str3, Integer.valueOf(i19), str4);
        AppBrandTaskBar_ClickStruct appBrandTaskBar_ClickStruct = new AppBrandTaskBar_ClickStruct();
        appBrandTaskBar_ClickStruct.f52526d = appBrandTaskBar_ClickStruct.b("session_id", this.f441394b, true);
        appBrandTaskBar_ClickStruct.f52527e = i16;
        appBrandTaskBar_ClickStruct.f52528f = i17;
        appBrandTaskBar_ClickStruct.f52529g = appBrandTaskBar_ClickStruct.b("content_id", str, true);
        appBrandTaskBar_ClickStruct.f52530h = i18;
        appBrandTaskBar_ClickStruct.f52533k = appBrandTaskBar_ClickStruct.b(ConstantsKinda.INTENT_LITEAPP_EXTRA_DATA, str3, true);
        appBrandTaskBar_ClickStruct.f52534l = System.currentTimeMillis();
        if (i16 == 14) {
            appBrandTaskBar_ClickStruct.f52535m = i19;
        }
        appBrandTaskBar_ClickStruct.f52536n = appBrandTaskBar_ClickStruct.b(d4.COL_USERNAME, str4, true);
        if (str2 != null) {
            appBrandTaskBar_ClickStruct.f52531i = appBrandTaskBar_ClickStruct.b("icon_appid", str2, true);
        }
        appBrandTaskBar_ClickStruct.k();
    }
}
