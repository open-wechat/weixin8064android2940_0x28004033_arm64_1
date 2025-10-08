package yq2;

import a10.s0;
import b10.y;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.FlutterAnrReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import io.flutter.plugin.report.FlutterAnrReport;
import qq2.h;
import rg0.j1;

/* loaded from: classes11.dex */
public class a implements FlutterAnrReport.ReportCallback {
    @Override // io.flutter.plugin.report.FlutterAnrReport.ReportCallback
    public void onReport(String str, long j16, String str2) {
        int iDa;
        if (j1.a() && (iDa = ((s0) ((y) n0.c(y.class))).da()) != 0) {
            FlutterAnrReportStruct flutterAnrReportStruct = new FlutterAnrReportStruct();
            flutterAnrReportStruct.f55293d = flutterAnrReportStruct.b("StackTrace", str, true);
            flutterAnrReportStruct.f55294e = j16;
            flutterAnrReportStruct.f55295f = iDa;
            flutterAnrReportStruct.f55296g = flutterAnrReportStruct.b("Revision", h.a(), true);
            flutterAnrReportStruct.f55297h = flutterAnrReportStruct.b("Phase", str2, true);
            flutterAnrReportStruct.f55298i = flutterAnrReportStruct.b("rev", z.f182620e, true);
            flutterAnrReportStruct.k();
            m2.e("MicroMsg.FlutterAnrReport", "ANR happened\n" + flutterAnrReportStruct.n(), null);
        }
    }
}
