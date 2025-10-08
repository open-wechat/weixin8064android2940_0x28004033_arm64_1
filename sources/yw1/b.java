package yw1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.io.IOException;
import kw1.i;
import wq4.ge0;
import ym5.l;

/* loaded from: classes4.dex */
public class b {
    public boolean a(String str, int i16, String str2) {
        r4 r4VarF;
        String str3;
        if (l.e(str) || i16 <= 0 || l.e(str2) || (r4VarF = i.f()) == null) {
            return false;
        }
        String strValueOf = String.valueOf(i16);
        if (l.e(str) || l.e(strValueOf)) {
            str3 = null;
        } else {
            str3 = "mmkv_key_realtime_report_cache_" + str + "_" + strValueOf;
        }
        if (l.e(str3)) {
            return false;
        }
        ge0 ge0Var = new ge0();
        byte[] bArrJ = r4VarF.j(str3);
        if (bArrJ == null || bArrJ.length <= 0) {
            ge0Var.f399840d = str;
            ge0Var.f399841e = i16;
        } else {
            try {
                ge0Var.parseFrom(bArrJ);
            } catch (Exception e16) {
                m2.e("EdgeComputingRtReportCache", "[EdgeComputingRtReportCache] save parse rtReportItem throw Exception : " + e16.getMessage(), null);
                return false;
            }
        }
        ge0Var.f399842f.add(str2);
        try {
            m2.j("EdgeComputingRtReportCache", "[EdgeComputingConfigService] rtReportItem encode mmkvEncode : " + r4VarF.D(str3, ge0Var.toByteArray()), null);
            return true;
        } catch (IOException e17) {
            m2.e("EdgeComputingRtReportCache", "[EdgeComputingRtReportCache] rtReportItem encode throw IOException : " + e17.getMessage(), null);
            return false;
        }
    }
}
