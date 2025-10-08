package yw3;

import com.tencent.mm.network.f2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import pw3.x0;

/* loaded from: classes4.dex */
public class g extends b {
    public int N;

    public g(e eVar, a aVar) {
        super(eVar, aVar);
        this.N = 0;
    }

    @Override // yw3.f
    public String h(String str) {
        SnsMethodCalculate.markStartTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadAdSight");
        SnsMethodCalculate.markEndTimeMs("appendUrlArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadAdSight");
        return str;
    }

    @Override // yw3.f
    public int l() {
        SnsMethodCalculate.markStartTimeMs("getMediaType", "com.tencent.mm.plugin.sns.model.download.SnsDownloadAdSight");
        SnsMethodCalculate.markEndTimeMs("getMediaType", "com.tencent.mm.plugin.sns.model.download.SnsDownloadAdSight");
        return 4;
    }

    @Override // yw3.b, yw3.f
    public boolean o() {
        SnsMethodCalculate.markStartTimeMs("isDelFileBeforeDownload", "com.tencent.mm.plugin.sns.model.download.SnsDownloadAdSight");
        SnsMethodCalculate.markEndTimeMs("isDelFileBeforeDownload", "com.tencent.mm.plugin.sns.model.download.SnsDownloadAdSight");
        return false;
    }

    @Override // yw3.f
    public boolean q() {
        SnsMethodCalculate.markStartTimeMs("processData", "com.tencent.mm.plugin.sns.model.download.SnsDownloadAdSight");
        StringBuilder sb6 = new StringBuilder();
        a aVar = this.f440107n;
        sb6.append(aVar.d());
        sb6.append(aVar.h());
        long jL = w6.l(sb6.toString());
        m2.j("MicroMsg.SnsDownloadAdSight", "preceeData  downloadLen " + jL + " " + this.f440104J, null);
        if (jL < this.f440104J + 0) {
            SnsMethodCalculate.markEndTimeMs("processData", "com.tencent.mm.plugin.sns.model.download.SnsDownloadAdSight");
            return false;
        }
        w6.Q(aVar.d(), aVar.h(), x0.K(this.f440108o));
        SnsMethodCalculate.markEndTimeMs("processData", "com.tencent.mm.plugin.sns.model.download.SnsDownloadAdSight");
        return true;
    }

    @Override // yw3.b
    public f2 t(f2 f2Var) {
        SnsMethodCalculate.markStartTimeMs("appendHttpArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadAdSight");
        SnsMethodCalculate.markEndTimeMs("appendHttpArg", "com.tencent.mm.plugin.sns.model.download.SnsDownloadAdSight");
        return f2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e2, code lost:
    
        r12.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e5, code lost:
    
        if (r16 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e7, code lost:
    
        v(r21.L, 0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ed, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ee, code lost:
    
        r3 = r0;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f3, code lost:
    
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f5, code lost:
    
        r2 = com.tencent.mm.vfs.w6.l(r3.d() + r3.h());
        r0 = new java.lang.StringBuilder("getdataend2  ");
        r0.append(r2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsDownloadAdSight", r0.toString(), null);
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs("getDataFromNet", "com.tencent.mm.plugin.sns.model.download.SnsDownloadAdSight");
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0126, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x013c, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsDownloadAdSight", r0, "snscdndownload fail : " + r0.getMessage(), new java.lang.Object[0]);
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsDownloadAdSight", r0, "", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x015d, code lost:
    
        if (r10 != null) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x015f, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0163, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0164, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsDownloadAdSight", r0, "", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016a, code lost:
    
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs("getDataFromNet", "com.tencent.mm.plugin.sns.model.download.SnsDownloadAdSight");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x016d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0172, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0176, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0177, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsDownloadAdSight", r0, "", new java.lang.Object[0]);
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // yw3.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean x(java.io.InputStream r22, java.util.Map r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yw3.g.x(java.io.InputStream, java.util.Map):boolean");
    }
}
