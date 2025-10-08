package z04;

import com.tencent.mm.modelscan.ScanCodeInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.jx5;

/* loaded from: classes4.dex */
public abstract class d {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(android.content.Context r14, long r15, android.view.View r17, java.lang.String r18, boolean r19, java.lang.String r20, wq4.q84 r21) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z04.d.a(android.content.Context, long, android.view.View, java.lang.String, boolean, java.lang.String, wq4.q84):void");
    }

    public static final ScanCodeInfo b(jx5 jx5Var) {
        SnsMethodCalculate.markStartTimeMs("toScanCodeInfo", "com.tencent.mm.plugin.sns.util.SnsScanCodeUtils");
        if (jx5Var == null) {
            SnsMethodCalculate.markEndTimeMs("toScanCodeInfo", "com.tencent.mm.plugin.sns.util.SnsScanCodeUtils");
            return null;
        }
        String str = jx5Var.f402740d;
        if (str == null || str.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("toScanCodeInfo", "com.tencent.mm.plugin.sns.util.SnsScanCodeUtils");
            return null;
        }
        String str2 = jx5Var.f402740d;
        if (str2 == null) {
            str2 = "";
        }
        ScanCodeInfo scanCodeInfo = new ScanCodeInfo(str2, jx5Var.f402741e);
        scanCodeInfo.toString();
        SnsMethodCalculate.markEndTimeMs("toScanCodeInfo", "com.tencent.mm.plugin.sns.util.SnsScanCodeUtils");
        return scanCodeInfo;
    }
}
