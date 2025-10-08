package yw3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;
import vn.t;
import vn.v1;
import wq4.q84;
import yy0.o1;

/* loaded from: classes4.dex */
public abstract class i extends f {
    @Override // yw3.f
    public String h(String str) {
        String strT = str;
        SnsMethodCalculate.markStartTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImageBase");
        try {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("SnsCloseDownloadWebp");
            boolean z16 = (!x8.K0(strD) ? x8.D1(strD, 0) : 0) == 0 && v1.f384945m.F != 2 && x8.K0(o1.Q);
            boolean z17 = t.g() && l4.Kd() && x8.K0(o1.Q);
            boolean z18 = t.g() && l4.Jd() && x8.K0(o1.Q);
            SnsMethodCalculate.markStartTimeMs("isNeedTransToWebp", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImageBase");
            SnsMethodCalculate.markEndTimeMs("isNeedTransToWebp", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImageBase");
            boolean z19 = t.g() && l4.Ed() && x8.K0(o1.Q);
            boolean zK0 = x8.K0(o1.P);
            a aVar = this.f440131f;
            if (!zK0 || !x8.K0(o1.Q)) {
                if (!x8.K0(o1.P)) {
                    String[] strArrSplit = strT.split("(//?)");
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(strArrSplit[0]);
                    sb6.append("//");
                    sb6.append(o1.P);
                    for (int i16 = 2; i16 < strArrSplit.length; i16++) {
                        sb6.append("/");
                        sb6.append(strArrSplit[i16]);
                    }
                    strT = sb6.toString();
                    m2.j("MicroMsg.SnsDownloadImageBase", "new url  " + strT, null);
                }
                if (!x8.K0(o1.Q)) {
                    strT = t(strT, "tp=" + o1.Q);
                    m2.j("MicroMsg.SnsDownloadImageBase", "(dbg) new url  " + strT, null);
                }
            } else if (z19) {
                aVar.f440084a.S = 4;
                strT = t(strT, "tp=wxpic");
                m2.j("MicroMsg.SnsDownloadImageBase", "new url  " + strT, null);
            } else if (z17) {
                strT = t(strT, "tp=wxpc");
                m2.j("MicroMsg.SnsDownloadImageBase", "new url  " + strT, null);
            } else if (z18) {
                strT = t(strT, "tp=hevc");
                m2.j("MicroMsg.SnsDownloadImageBase", "new url  " + strT, null);
            } else if (z16) {
                strT = t(strT, "tp=webp");
                m2.j("MicroMsg.SnsDownloadImageBase", "new url  " + strT, null);
            }
            if (aVar != null && aVar.f440084a.D != 0) {
                strT = t(strT, "enc=1");
                m2.j("MicroMsg.SnsDownloadImageBase", "test for enckey " + aVar.f440084a.E + " " + aVar.f440084a.D + " " + strT, null);
                uw3.b.a(136);
            }
            if (aVar != null && aVar.f440084a != null) {
                String strG = aVar.g();
                int iA = aVar.a();
                if (!TextUtils.isEmpty(strG)) {
                    strT = t(strT, "token=" + strG, "idx=" + iA);
                }
            }
            if (!this.f440132g.N) {
                fz3.d dVar = fz3.d.f234378a;
                if (dVar.f()) {
                    strT = t(strT, String.format("exp=%d", Integer.valueOf(dVar.n())));
                }
            }
            SnsMethodCalculate.markEndTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImageBase");
            return strT;
        } catch (Exception e16) {
            m2.e("MicroMsg.SnsDownloadImageBase", "error get dyna by webp " + e16.getMessage(), null);
            SnsMethodCalculate.markEndTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImageBase");
            return strT;
        }
    }

    @Override // yw3.f
    public String i(String str, q84 q84Var) {
        String str2;
        int i16;
        String strT = str;
        a aVar = this.f440131f;
        SnsMethodCalculate.markStartTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImageBase");
        if (q84Var == null) {
            m2.j("MicroMsg.SnsDownloadImageBase", "appendUrlArg, media is null.", null);
            String strH = h(str);
            SnsMethodCalculate.markEndTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImageBase");
            return strH;
        }
        try {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("SnsCloseDownloadWebp");
            boolean z16 = (!x8.K0(strD) ? x8.D1(strD, 0) : 0) == 0 && v1.f384945m.F != 2 && x8.K0(o1.Q);
            boolean z17 = t.g() && l4.Kd() && x8.K0(o1.Q);
            boolean z18 = t.g() && l4.Jd() && x8.K0(o1.Q);
            SnsMethodCalculate.markStartTimeMs("isNeedTransToWebp", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImageBase");
            SnsMethodCalculate.markEndTimeMs("isNeedTransToWebp", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImageBase");
            boolean z19 = t.g() && l4.Ed() && x8.K0(o1.Q);
            if (!x8.K0(o1.P) || !x8.K0(o1.Q)) {
                if (!x8.K0(o1.P)) {
                    String[] strArrSplit = strT.split("(//?)");
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(strArrSplit[0]);
                    sb6.append("//");
                    sb6.append(o1.P);
                    for (int i17 = 2; i17 < strArrSplit.length; i17++) {
                        sb6.append("/");
                        sb6.append(strArrSplit[i17]);
                    }
                    strT = sb6.toString();
                    m2.j("MicroMsg.SnsDownloadImageBase", "new url  " + strT, null);
                }
                if (!x8.K0(o1.Q)) {
                    strT = t(strT, "tp=" + o1.Q);
                    m2.j("MicroMsg.SnsDownloadImageBase", "(dbg) new url  " + strT, null);
                }
            } else if (z19) {
                strT = t(strT, "tp=wxpic");
                m2.j("MicroMsg.SnsDownloadImageBase", "new url  " + strT, null);
            } else if (z17) {
                strT = t(strT, "tp=wxpc");
                m2.j("MicroMsg.SnsDownloadImageBase", "new url  " + strT, null);
            } else if (z18) {
                strT = t(strT, "tp=hevc");
                m2.j("MicroMsg.SnsDownloadImageBase", "new url  " + strT, null);
            } else if (z16) {
                strT = t(strT, "tp=webp");
                m2.j("MicroMsg.SnsDownloadImageBase", "new url  " + strT, null);
            }
            if (q84Var.D != 0) {
                strT = t(strT, "enc=1");
                m2.j("MicroMsg.SnsDownloadImageBase", "test for enckey " + q84Var.E + " " + q84Var.D + " " + strT, null);
                uw3.b.a(136);
            }
            int i18 = aVar.f440089f;
            boolean z26 = aVar.f440087d;
            SnsMethodCalculate.markStartTimeMs("getToken", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            if (i18 == 10) {
                str2 = q84Var.f408105l1;
                SnsMethodCalculate.markEndTimeMs("getToken", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            } else if (i18 == 11) {
                str2 = q84Var.f408121u1;
                SnsMethodCalculate.markEndTimeMs("getToken", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            } else {
                str2 = z26 ? q84Var.f408098J : q84Var.G;
                SnsMethodCalculate.markEndTimeMs("getToken", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            }
            int i19 = aVar.f440089f;
            boolean z27 = aVar.f440087d;
            SnsMethodCalculate.markStartTimeMs("getEncIdx", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            if (i19 == 10) {
                i16 = q84Var.f408111p1;
                SnsMethodCalculate.markEndTimeMs("getEncIdx", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            } else if (i19 == 11) {
                i16 = q84Var.f408123v1;
                SnsMethodCalculate.markEndTimeMs("getEncIdx", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            } else {
                i16 = z27 ? q84Var.K : q84Var.H;
                SnsMethodCalculate.markEndTimeMs("getEncIdx", "com.tencent.mm.plugin.sns.model.download.DownloadItem");
            }
            if (!TextUtils.isEmpty(str2)) {
                strT = t(strT, "token=" + str2, "idx=" + i16);
            }
            SnsMethodCalculate.markEndTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImageBase");
            return strT;
        } catch (Exception e16) {
            m2.e("MicroMsg.SnsDownloadImageBase", "error get dyna by webp " + e16.getMessage(), null);
            SnsMethodCalculate.markEndTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImageBase");
            return strT;
        }
    }

    public String t(String str, String... strArr) {
        SnsMethodCalculate.markStartTimeMs("safelyConcatParam", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImageBase");
        if (strArr == null) {
            SnsMethodCalculate.markEndTimeMs("safelyConcatParam", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImageBase");
            return str;
        }
        StringBuilder sb6 = new StringBuilder(str);
        sb6.append(str.contains("?") ? "&" : "?");
        boolean z16 = true;
        for (String str2 : strArr) {
            if (z16) {
                z16 = false;
            } else {
                sb6.append("&");
            }
            sb6.append(str2);
        }
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("safelyConcatParam", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImageBase");
        return string;
    }
}
