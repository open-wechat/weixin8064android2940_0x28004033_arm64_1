package zw3;

import android.content.Context;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w4;
import iw1.d0;
import iw1.e0;
import java.text.DateFormat;
import java.util.Date;
import mu0.b;
import nt4.c;
import nt4.d;
import oy1.e;
import rd5.t0;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a */
    public static int f447786a = 6;

    /* renamed from: b */
    public static int f447787b = 3;

    /* renamed from: c */
    public static int f447788c = 1000;

    /* renamed from: d */
    public static boolean f447789d = true;

    /* renamed from: e */
    public static String f447790e = "";

    /* renamed from: f */
    public static int f447791f = 0;

    /* renamed from: g */
    public static int f447792g = 60;

    /* renamed from: h */
    public static int f447793h = 1200;

    /* renamed from: i */
    public static float f447794i = 4.0f;

    /* renamed from: j */
    public static float f447795j = 8.0f;

    /* renamed from: k */
    public static int f447796k = 1;

    /* renamed from: l */
    public static int f447797l = 3;

    public static boolean a() {
        int iD;
        SnsMethodCalculate.markStartTimeMs("enableTimelinePreload", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
        if (!f447789d) {
            m2.o("MicroMsg.SnsPreloadSwitch", "disable by TIMELINE_MAIN_SWITCH", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("enableTimelinePreload", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
            return false;
        }
        Context context = a3.f181960a;
        if (!d.f314665h) {
            iD = w4.d(context);
        } else if (d.f314662e == -100) {
            iD = w4.d(context);
            d.f314662e = iD;
        } else {
            ((t0) t0.f344539d).h(new c(context), "SystemServiceCallingCache-UpdateNetWorkCache");
            m2.j("NetWorkCache", "getIOSNetTypeFromCache, iosNetworkType = " + d.f314662e, null);
            iD = d.f314662e;
        }
        int i16 = f447791f;
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 != 3) {
                    if (i16 == 4 && iD != 3) {
                        SnsMethodCalculate.markEndTimeMs("enableTimelinePreload", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
                        return false;
                    }
                } else if (iD != 1 && iD != 4) {
                    SnsMethodCalculate.markEndTimeMs("enableTimelinePreload", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
                    return false;
                }
            } else if (iD != 4) {
                SnsMethodCalculate.markEndTimeMs("enableTimelinePreload", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
                return false;
            }
        } else if (iD != 1) {
            SnsMethodCalculate.markEndTimeMs("enableTimelinePreload", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
            return false;
        }
        if (!TextUtils.isEmpty(f447790e) && b.a(f447790e)) {
            m2.o("MicroMsg.SnsPreloadSwitch", "disable by TIMELINE_DAY_UNABLE_PRELOAD_TIME_INTERVAL %s", f447790e);
            SnsMethodCalculate.markEndTimeMs("enableTimelinePreload", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
            return false;
        }
        if (d(0)) {
            SnsMethodCalculate.markEndTimeMs("enableTimelinePreload", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
            return true;
        }
        m2.o("MicroMsg.SnsPreloadSwitch", "disable by TIMELINE_MAX_PRELOAD_COUNT", new Object[0]);
        SnsMethodCalculate.markEndTimeMs("enableTimelinePreload", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
        return false;
    }

    public static int b() {
        SnsMethodCalculate.markStartTimeMs("getSnsPreloadVideoExpiredTime", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
        int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_sns_preload_video_expired_time, 3);
        f447797l = iSa;
        SnsMethodCalculate.markEndTimeMs("getSnsPreloadVideoExpiredTime", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
        return iSa;
    }

    public static int c() {
        SnsMethodCalculate.markStartTimeMs("getSnsRedDotPreload", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
        int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_red_dot_preload, 1);
        f447796k = iSa;
        SnsMethodCalculate.markEndTimeMs("getSnsRedDotPreload", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
        return iSa;
    }

    public static boolean d(int i16) {
        SnsMethodCalculate.markStartTimeMs("updatePreloadCount", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
        String str = DateFormat.getDateInstance().format(new Date());
        r4 r4VarH = r4.H("MicroMsg.SnsPreloadSwitch");
        String strS = r4VarH.s("SnsPreloadSwitch_KEY_DATE");
        if (TextUtils.isEmpty(strS) || !strS.equals(str)) {
            m2.j("MicroMsg.SnsPreloadSwitch", "yesterday preload count:%d", Integer.valueOf(r4VarH.m("SnsPreloadSwitch_KEY_COUNT")));
            r4VarH.A("SnsPreloadSwitch_KEY_DATE", str);
            r4VarH.x("SnsPreloadSwitch_KEY_COUNT", i16);
            SnsMethodCalculate.markEndTimeMs("updatePreloadCount", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
            return true;
        }
        int iN = i16 + r4VarH.n("SnsPreloadSwitch_KEY_COUNT", 0);
        if (iN >= f447788c) {
            SnsMethodCalculate.markEndTimeMs("updatePreloadCount", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
            return false;
        }
        r4VarH.x("SnsPreloadSwitch_KEY_COUNT", iN);
        SnsMethodCalculate.markEndTimeMs("updatePreloadCount", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
        return true;
    }

    public static void e() {
        SnsMethodCalculate.markStartTimeMs("updateSwitch", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
        f447789d = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_timeline_preload_switch, true);
        f447790e = ((e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_timeline_preload_time, "20:00-23:59", true);
        f447791f = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_timeline_preload_nettype, 1);
        f447786a = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_timeline_preload_in_queue, 6);
        f447787b = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_timeline_parallel_in_queue, 3);
        f447788c = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_timeline_max_preload, 1000);
        f447792g = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_timeline_preload_percent, 60);
        f447794i = ((e) ((e0) n0.c(e0.class))).ma(d0.clicfg_timeline_preload_time_min, 4.0f);
        f447795j = ((e) ((e0) n0.c(e0.class))).ma(d0.clicfg_timeline_preload_time_max, 8.0f);
        f447796k = c();
        f447797l = b();
        m2.o("MicroMsg.SnsPreloadSwitch", "TIMELINE_MAIN_SWITCH:%b\nTIMELINE_DAY_UNABLE_PRELOAD_TIME_INTERVAL:%s\nTIMELINE_PRELOAD_NET_TYPE:%d\nTIMELINE_MAX_PRELOAD_IN_QUEUE:%d\nTIMELINE_MAX_PARALLEL_IN_QUEUE:%d\n TIMELINE_MAX_PRELOAD_COUNT:%d\nTIMELINE_PRELOAD_PERCENT:%d\nTIMELINE_OUT_PRELOAD_INTERVAL:%d\nSNS_RED_DOT_PRELOAD:%d\n SNS_PRELOAD_VIDEO_EXPIRED_TIME:%d\nSNS_RED_DOT_PRELOAD_BUSY_TIME:%s", Boolean.valueOf(f447789d), f447790e, Integer.valueOf(f447791f), Integer.valueOf(f447786a), Integer.valueOf(f447787b), Integer.valueOf(f447788c), Integer.valueOf(f447792g), Integer.valueOf(f447793h), Integer.valueOf(f447796k), Integer.valueOf(f447797l), "20:00-23:59");
        SnsMethodCalculate.markEndTimeMs("updateSwitch", "com.tencent.mm.plugin.sns.model.preload.SnsPreloadSwitch");
    }
}
