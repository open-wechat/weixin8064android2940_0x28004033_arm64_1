package yq2;

import a10.s0;
import ah0.v;
import b10.y;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.report.FlutterSlowRunnerReport;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes11.dex */
public final class c implements FlutterSlowRunnerReport.ReportCallback {
    public static final String a(c cVar, String str, int i16) {
        cVar.getClass();
        String strS = i0.s(str, ',', ' ', false, 4, null);
        if (strS.length() <= i16) {
            return strS;
        }
        String strSubstring = strS.substring(0, i16);
        o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // io.flutter.plugin.report.FlutterSlowRunnerReport.ReportCallback
    public void onReport(String str, String[] strArr, long j16, String str2) {
        int iDa;
        StringBuilder sb6 = new StringBuilder("onReport, runner:");
        sb6.append(str);
        sb6.append(", duration:");
        sb6.append(j16);
        sb6.append(", stackTraces:");
        sb6.append(strArr != null ? Integer.valueOf(strArr.length) : null);
        m2.j("MicroMsg.FlutterSlowRunnerReport", sb6.toString(), null);
        if (strArr != null) {
            if ((strArr.length == 0) || (iDa = ((s0) ((y) n0.c(y.class))).da()) == 0) {
                return;
            }
            v.J(null, new b(str, j16, this, strArr, str2, iDa));
        }
    }
}
