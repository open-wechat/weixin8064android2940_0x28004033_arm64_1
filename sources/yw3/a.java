package yw3;

import android.os.Vibrator;
import android.util.SparseArray;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.w6;
import pw3.q0;
import pw3.x0;
import wq4.q84;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public q84 f440084a;

    /* renamed from: b, reason: collision with root package name */
    public final String f440085b;

    /* renamed from: c, reason: collision with root package name */
    public String f440086c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f440087d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f440088e;

    /* renamed from: f, reason: collision with root package name */
    public int f440089f;

    /* renamed from: g, reason: collision with root package name */
    public String f440090g;

    /* renamed from: h, reason: collision with root package name */
    public q0 f440091h;

    /* renamed from: i, reason: collision with root package name */
    public String f440092i;

    /* renamed from: j, reason: collision with root package name */
    public String f440093j;

    /* renamed from: k, reason: collision with root package name */
    public String f440094k;

    /* renamed from: l, reason: collision with root package name */
    public w6 f440095l;

    /* renamed from: m, reason: collision with root package name */
    public float f440096m;

    /* renamed from: n, reason: collision with root package name */
    public int f440097n;

    /* renamed from: o, reason: collision with root package name */
    public String f440098o;

    /* renamed from: p, reason: collision with root package name */
    public final SparseArray f440099p;

    /* renamed from: q, reason: collision with root package name */
    public final SparseArray f440100q;

    /* renamed from: r, reason: collision with root package name */
    public final int f440101r;

    /* renamed from: s, reason: collision with root package name */
    public String f440102s;

    /* renamed from: t, reason: collision with root package name */
    public String f440103t;

    public a(String str) {
        this.f440085b = "";
        this.f440086c = "";
        this.f440087d = false;
        this.f440088e = false;
        this.f440089f = 0;
        this.f440090g = "";
        this.f440091h = null;
        this.f440092i = "";
        this.f440093j = "";
        this.f440094k = "";
        this.f440096m = 0.0f;
        this.f440097n = 0;
        this.f440085b = str;
    }

    public int a() {
        SnsMethodCalculate.markStartTimeMs("getEncIdx", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        int i16 = this.f440089f;
        if (i16 == 10) {
            int i17 = this.f440084a.f408111p1;
            SnsMethodCalculate.markEndTimeMs("getEncIdx", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            return i17;
        }
        if (i16 == 11) {
            int i18 = this.f440084a.f408123v1;
            SnsMethodCalculate.markEndTimeMs("getEncIdx", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            return i18;
        }
        int i19 = this.f440087d ? this.f440084a.K : this.f440084a.H;
        SnsMethodCalculate.markEndTimeMs("getEncIdx", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        return i19;
    }

    public String b(String str) {
        SnsMethodCalculate.markStartTimeMs("getMediaDownloadPath", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        String strD = f6.d(l4.ga(), str);
        SnsMethodCalculate.markEndTimeMs("getMediaDownloadPath", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        return strD;
    }

    public String c(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getMediaFileName", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        String strC0 = x0.c0(q84Var);
        SnsMethodCalculate.markEndTimeMs("getMediaFileName", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        return strC0;
    }

    public String d() {
        SnsMethodCalculate.markStartTimeMs("getPath", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        if (!x8.K0(this.f440093j)) {
            String str = this.f440093j;
            SnsMethodCalculate.markEndTimeMs("getPath", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            return str;
        }
        if (x8.K0(this.f440092i)) {
            i();
        }
        String str2 = this.f440092i;
        SnsMethodCalculate.markEndTimeMs("getPath", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        return str2;
    }

    public int e() {
        SnsMethodCalculate.markStartTimeMs("getReqDownType", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        int i16 = this.f440089f;
        SnsMethodCalculate.markEndTimeMs("getReqDownType", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        return i16;
    }

    public String f() {
        SnsMethodCalculate.markStartTimeMs("getReqKey", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        String str = this.f440090g;
        SnsMethodCalculate.markEndTimeMs("getReqKey", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        return str;
    }

    public String g() {
        SnsMethodCalculate.markStartTimeMs("getToken", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        int i16 = this.f440089f;
        if (i16 == 10) {
            String str = this.f440084a.f408105l1;
            SnsMethodCalculate.markEndTimeMs("getToken", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            return str;
        }
        if (i16 == 11) {
            String str2 = this.f440084a.f408121u1;
            SnsMethodCalculate.markEndTimeMs("getToken", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            return str2;
        }
        String str3 = this.f440087d ? this.f440084a.f408098J : this.f440084a.G;
        SnsMethodCalculate.markEndTimeMs("getToken", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        return str3;
    }

    public String h() {
        SnsMethodCalculate.markStartTimeMs("getfileName", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        int i16 = this.f440089f;
        if (i16 != 4) {
            if (i16 != 6) {
                String strC0 = this.f440087d ? x0.c0(this.f440084a) : x0.Y(this.f440084a);
                SnsMethodCalculate.markEndTimeMs("getfileName", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
                return strC0;
            }
            q84 q84Var = this.f440084a;
            Vibrator vibrator = x0.f331597a;
            SnsMethodCalculate.markStartTimeMs("getSnsTmpAdSight", "com.tencent.mm.plugin.sns.data.SnsUtil");
            String strA = "sns_tmpsad_" + x0.s(q84Var.f408099d);
            if (q84Var.D == 1) {
                strA = sv0.c.a(strA + x0.h0(q84Var), q84Var.E);
                SnsMethodCalculate.markEndTimeMs("getSnsTmpAdSight", "com.tencent.mm.plugin.sns.data.SnsUtil");
            } else {
                SnsMethodCalculate.markEndTimeMs("getSnsTmpAdSight", "com.tencent.mm.plugin.sns.data.SnsUtil");
            }
            SnsMethodCalculate.markEndTimeMs("getfileName", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            return strA;
        }
        String str = this.f440085b;
        if (x8.K0(str) || !str.contains("SlideFullCardAd_")) {
            String strA0 = x0.a0(this.f440084a);
            SnsMethodCalculate.markEndTimeMs("getfileName", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            return strA0;
        }
        m2.j("ParamsToLocalId", "preload, mediaId = " + str, null);
        q84 q84Var2 = this.f440084a;
        Vibrator vibrator2 = x0.f331597a;
        SnsMethodCalculate.markStartTimeMs("getSlideFullCardAdSnsTmpSight", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String strA2 = "sns_slide_full_card_ad_tmps_" + x0.s(q84Var2.f408099d);
        if (q84Var2.D == 1) {
            strA2 = sv0.c.a(strA2 + x0.h0(q84Var2), q84Var2.E);
            SnsMethodCalculate.markEndTimeMs("getSlideFullCardAdSnsTmpSight", "com.tencent.mm.plugin.sns.data.SnsUtil");
        } else {
            SnsMethodCalculate.markEndTimeMs("getSlideFullCardAdSnsTmpSight", "com.tencent.mm.plugin.sns.data.SnsUtil");
        }
        SnsMethodCalculate.markEndTimeMs("getfileName", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        return strA2;
    }

    public boolean i() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        this.f440092i = f6.d(l4.ga(), this.f440085b);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        return true;
    }

    public a j(q0 q0Var) {
        SnsMethodCalculate.markStartTimeMs("setDecodeInfo", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        this.f440091h = q0Var;
        SnsMethodCalculate.markEndTimeMs("setDecodeInfo", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        return this;
    }

    public a k(int i16) {
        SnsMethodCalculate.markStartTimeMs("setReqDownype", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        this.f440089f = i16;
        SnsMethodCalculate.markEndTimeMs("setReqDownype", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        return this;
    }

    public a l(String str) {
        SnsMethodCalculate.markStartTimeMs("setRequestKey", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        this.f440090g = str;
        SnsMethodCalculate.markEndTimeMs("setRequestKey", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        return this;
    }

    public a m(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("setSpec", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        this.f440093j = str;
        this.f440094k = str2;
        SnsMethodCalculate.markEndTimeMs("setSpec", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
        return this;
    }

    public a(String str, SparseArray sparseArray, SparseArray sparseArray2, int i16) {
        this.f440085b = "";
        this.f440086c = "";
        this.f440087d = false;
        this.f440088e = false;
        this.f440089f = 0;
        this.f440090g = "";
        this.f440091h = null;
        this.f440092i = "";
        this.f440093j = "";
        this.f440094k = "";
        this.f440096m = 0.0f;
        this.f440097n = 0;
        this.f440098o = str;
        this.f440099p = sparseArray;
        this.f440100q = sparseArray2;
        this.f440101r = i16;
    }
}
