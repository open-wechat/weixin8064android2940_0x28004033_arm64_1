package yw3;

import android.graphics.BitmapFactory;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.config.RCSnsDownloadVideoThumbWxam;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.statistics.s;
import com.tencent.mm.plugin.sns.storage.h2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.MMNativeJpeg;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import iw1.e0;
import pw3.q0;
import pw3.x0;
import v55.c1;
import wq4.q84;
import xc3.r;

/* loaded from: classes4.dex */
public class k extends i {

    /* renamed from: l, reason: collision with root package name */
    public boolean f440136l;

    public k(e eVar, a aVar) {
        super(eVar, aVar);
        this.f440136l = false;
        g0.INSTANCE.idkeyStat(150L, 10L, 1L, true);
    }

    @Override // yw3.i, yw3.f
    public String h(String str) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadThumb");
        String strH = super.h(str);
        q84 q84Var = this.f440132g;
        if (q84Var != null && ((i16 = q84Var.f408100e) == 6 || i16 == 4)) {
            fz3.d dVar = fz3.d.f234378a;
            SnsMethodCalculate.markStartTimeMs("enableDownloadThumbWxam", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            RCSnsDownloadVideoThumbWxam rCSnsDownloadVideoThumbWxam = new RCSnsDownloadVideoThumbWxam();
            int iG = c1.f378898a.g(rCSnsDownloadVideoThumbWxam);
            int iTa = iG != 2 ? iG != 3 ? ((oy1.e) ((e0) n0.c(e0.class))).Ta(rCSnsDownloadVideoThumbWxam) : 0 : 1;
            SnsMethodCalculate.markEndTimeMs("enableDownloadThumbWxam", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
            if (!TextUtils.isEmpty(strH) && iTa > 0) {
                strH = t(strH, "picformat=" + iTa);
                m2.j("MicroMsg.SnsDownloadThumb", "media id:%s download wxam thumb,picFormat:%d", q84Var.f408099d, Integer.valueOf(iTa));
            }
        }
        SnsMethodCalculate.markEndTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadThumb");
        return strH;
    }

    @Override // yw3.f
    public int l() {
        SnsMethodCalculate.markStartTimeMs("getMediaType", "com.tencent.mm.plugin.sns.model.download.SnsDownloadThumb");
        SnsMethodCalculate.markEndTimeMs("getMediaType", "com.tencent.mm.plugin.sns.model.download.SnsDownloadThumb");
        return 3;
    }

    @Override // yw3.f
    public boolean q() throws Throwable {
        int iQueryQuality;
        SnsMethodCalculate.markStartTimeMs("processData", "com.tencent.mm.plugin.sns.model.download.SnsDownloadThumb");
        a aVar = this.f440131f;
        if (aVar.f440091h == null) {
            SnsMethodCalculate.markEndTimeMs("processData", "com.tencent.mm.plugin.sns.model.download.SnsDownloadThumb");
            return true;
        }
        q84 q84Var = this.f440132g;
        String strW = x0.W(q84Var);
        this.f440136l = h2.k3(aVar.d() + aVar.h());
        m2.j("MicroMsg.SnsDownloadThumb", "media id:%s processData isWebp:%b isWxam:%b", q84Var.f408099d, Boolean.valueOf(this.f440136l), Boolean.valueOf(h2.p3(aVar.d() + aVar.h())));
        if (this.f440136l) {
            g0.INSTANCE.idkeyStat(22L, 64L, 1L, true);
        }
        String str = aVar.d() + aVar.h();
        aVar.f440097n = x0.D(str);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        x.F(str, options);
        String str2 = options.outMimeType;
        String lowerCase = str2 != null ? str2.toLowerCase() : "";
        String str3 = options.outMimeType;
        if (str3 == null || x8.K0(str3)) {
            g0.INSTANCE.idkeyStat(150L, 35L, 1L, true);
        }
        int i16 = ((lowerCase.contains("jpg") || lowerCase.contains("jpeg")) && (iQueryQuality = MMNativeJpeg.queryQuality(str)) != 0) ? iQueryQuality : -1;
        long jL = w6.l(str);
        if (jL <= 0) {
            m2.e("MicroMsg.SnsDownloadThumb", "processData!!! file err!!! [%s].", str);
            g0.INSTANCE.idkeyStat(150L, 23L, 1L, true);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strW2 = x0.W(q84Var);
        w6.Q(aVar.d(), aVar.h(), strW2);
        w6.k(aVar.d() + strW2);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        if (!h2.e1(aVar.d(), strW2, strW, l4.ob())) {
            m2.e("MicroMsg.SnsDownloadThumb", "decodeInfo createThumb failed", null);
            g0.INSTANCE.idkeyStat(150L, 27L, 1L, true);
        }
        m2.j("MicroMsg.SnsDownloadThumb", "processData execute step1.", null);
        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
        boolean zK = w6.k(aVar.d() + strW2);
        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (!w6.k(aVar.d() + strW)) {
            m2.j("MicroMsg.SnsDownloadThumb", "fileExists is false %s", Long.valueOf(w6.l(aVar.d() + strW)));
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(150L, 31L, 1L, true);
            if (zK) {
                if (!w6.k(aVar.d() + strW)) {
                    boolean zZ9 = r.INSTANCE.z9();
                    m2.j("MicroMsg.SnsDownloadThumb", "let me see Is DuplicatedApp? %s", Boolean.valueOf(zZ9));
                    g0Var.idkeyStat(150L, 32L, 1L, true);
                    if (zZ9) {
                        g0Var.idkeyStat(150L, 33L, 1L, true);
                    }
                }
            }
        }
        g0 g0Var2 = g0.INSTANCE;
        Long lValueOf = Long.valueOf(jElapsedRealtime4);
        Integer numValueOf = Integer.valueOf(this.f440134i);
        String name = Thread.currentThread().getName();
        l4.Ma();
        g0Var2.c(11696, 3, lValueOf, numValueOf, name, "", vj0.b.f0());
        m2.j("MicroMsg.SnsDownloadThumb", "processData execute step2.", null);
        if (aVar.f440091h.a() == 0 || aVar.f440091h.a() == 5) {
            String strG0 = x0.g0(q84Var);
            h2.v1(aVar.d(), strW, strG0, l4.Ra());
            strW = strG0;
        }
        s.c(aVar.d() + strW, aVar.f440086c, 1, options.outMimeType, options.outWidth, options.outHeight, i16, jL, jElapsedRealtime3);
        m2.j("MicroMsg.SnsDownloadThumb", "processData execute step3.", null);
        com.tencent.mm.memory.r rVarN = x0.n(aVar.d() + strW);
        this.f440129d = rVarN;
        boolean zG = x0.g(rVarN);
        m2.j("MicroMsg.SnsDownloadThumb", "download decode bitmap done : succ: " + zG + " isWebp: " + this.f440136l + " srcImgFileSize: " + jL, null);
        if (!zG) {
            g0Var2.idkeyStat(150L, 65L, 1L, true);
            g0Var2.idkeyStat(150L, 51L, 1L, true);
        }
        if (this.f440136l && !zG) {
            g0Var2.idkeyStat(22L, 65L, 1L, true);
        }
        SnsMethodCalculate.markEndTimeMs("processData", "com.tencent.mm.plugin.sns.model.download.SnsDownloadThumb");
        return zG;
    }

    @Override // yw3.f
    public boolean r(int i16) throws Throwable {
        int iQueryQuality;
        SnsMethodCalculate.markStartTimeMs("processGroupDownloadSuccessData", "com.tencent.mm.plugin.sns.model.download.SnsDownloadThumb");
        a aVar = this.f440131f;
        SparseArray sparseArray = aVar.f440100q;
        if (sparseArray == null || sparseArray.size() <= 0) {
            SnsMethodCalculate.markEndTimeMs("processGroupDownloadSuccessData", "com.tencent.mm.plugin.sns.model.download.SnsDownloadThumb");
            return true;
        }
        q0 q0Var = (q0) aVar.f440100q.get(i16);
        q84 q84Var = (q84) aVar.f440099p.get(i16);
        if (q0Var == null || q84Var == null) {
            m2.e("MicroMsg.SnsDownloadThumb", "decodeElement or media is null.", null);
            SnsMethodCalculate.markEndTimeMs("processGroupDownloadSuccessData", "com.tencent.mm.plugin.sns.model.download.SnsDownloadThumb");
            return false;
        }
        m2.j("MicroMsg.SnsDownloadThumb", "In processGroupDownloadSuccessData ing, %d.", Integer.valueOf(i16));
        String str = aVar.b(q84Var.f408099d) + aVar.c(q84Var);
        String strW = x0.W(q84Var);
        boolean zK3 = h2.k3(str);
        this.f440136l = zK3;
        if (zK3) {
            g0.INSTANCE.idkeyStat(22L, 64L, 1L, true);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        x.F(str, options);
        String str2 = options.outMimeType;
        String lowerCase = str2 != null ? str2.toLowerCase() : "";
        String str3 = options.outMimeType;
        if (str3 == null || x8.K0(str3)) {
            g0.INSTANCE.idkeyStat(150L, 35L, 1L, true);
        }
        int i17 = ((lowerCase.contains("jpg") || lowerCase.contains("jpeg")) && (iQueryQuality = MMNativeJpeg.queryQuality(str)) != 0) ? iQueryQuality : -1;
        aVar.f440097n = x0.D(str);
        long jL = w6.l(str);
        if (jL <= 0) {
            m2.e("MicroMsg.SnsDownloadThumb", "processGroupDownloadSuccessData!!! file err!!! [%s].", str);
            g0.INSTANCE.idkeyStat(150L, 23L, 1L, true);
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        SnsMethodCalculate.markStartTimeMs("getSnsSrcName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String strA = "snstblur_src_" + x0.s(q84Var.f408099d);
        if (q84Var.D == 1) {
            strA = sv0.c.a(strA + x0.h0(q84Var), q84Var.E);
            SnsMethodCalculate.markEndTimeMs("getSnsSrcName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        } else {
            SnsMethodCalculate.markEndTimeMs("getSnsSrcName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        }
        w6.c(str, aVar.b(q84Var.f408099d) + strA);
        w6.k(aVar.b(q84Var.f408099d) + strA);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        if (!h2.e1(aVar.b(q84Var.f408099d), aVar.c(q84Var), strW, l4.ob())) {
            m2.e("MicroMsg.SnsDownloadThumb", "decodeInfo createThumb failed", null);
            g0.INSTANCE.idkeyStat(150L, 27L, 1L, true);
        }
        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
        boolean zK = w6.k(str);
        w6.h(str);
        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (!w6.k(aVar.b(q84Var.f408099d) + strW)) {
            m2.j("MicroMsg.SnsDownloadThumb", "fileExists is false %s.", Long.valueOf(w6.l(aVar.d() + strW)));
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(150L, 31L, 1L, true);
            if (zK) {
                if (!w6.k(aVar.b(q84Var.f408099d) + strW)) {
                    boolean zZ9 = r.INSTANCE.z9();
                    m2.j("MicroMsg.SnsDownloadThumb", "let me see Is DuplicatedApp? %s", Boolean.valueOf(zZ9));
                    g0Var.idkeyStat(150L, 32L, 1L, true);
                    if (zZ9) {
                        g0Var.idkeyStat(150L, 33L, 1L, true);
                    }
                }
            }
        }
        g0 g0Var2 = g0.INSTANCE;
        Long lValueOf = Long.valueOf(jElapsedRealtime4);
        Integer numValueOf = Integer.valueOf(this.f440134i);
        String name = Thread.currentThread().getName();
        l4.Ma();
        g0Var2.c(11696, 3, lValueOf, numValueOf, name, "", vj0.b.f0());
        if (q0Var.a() == 0 || aVar.f440091h.a() == 5) {
            String strG0 = x0.g0(q84Var);
            h2.v1(aVar.b(q84Var.f408099d), strW, strG0, l4.Ra());
            strW = strG0;
        }
        s.c(aVar.b(q84Var.f408099d) + strW, q84Var.f408104i, 1, options.outMimeType, options.outWidth, options.outHeight, i17, jL, jElapsedRealtime3);
        com.tencent.mm.memory.r rVarN = x0.n(aVar.b(q84Var.f408099d) + strW);
        this.f440129d = rVarN;
        this.f440130e.put(i16, rVarN);
        boolean zG = x0.g(this.f440129d);
        m2.j("MicroMsg.SnsDownloadThumb", "download decode bitmap done : succ: " + zG + " isWebp: " + this.f440136l + " srcImgFileSize: " + jL + " index: " + i16, null);
        if (!zG) {
            g0Var2.idkeyStat(150L, 65L, 1L, true);
            g0Var2.idkeyStat(150L, 51L, 1L, true);
        }
        if (this.f440136l && !zG) {
            g0Var2.idkeyStat(22L, 65L, 1L, true);
        }
        SnsMethodCalculate.markEndTimeMs("processGroupDownloadSuccessData", "com.tencent.mm.plugin.sns.model.download.SnsDownloadThumb");
        return zG;
    }
}
