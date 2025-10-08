package yp3;

import com.tencent.mm.autogen.mmdata.rpt.NewPersionalQRCodeReportStruct;
import nt0.kc;
import nt0.w1;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: a */
    public static final d f438354a = new d();

    public static void a(d dVar, int i16, int i17, String qrUrl, String str, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            qrUrl = "";
        }
        if ((i18 & 8) != 0) {
            str = null;
        }
        dVar.getClass();
        kotlin.jvm.internal.o.g(qrUrl, "qrUrl");
        NewPersionalQRCodeReportStruct newPersionalQRCodeReportStruct = new NewPersionalQRCodeReportStruct();
        newPersionalQRCodeReportStruct.f56792d = i16;
        newPersionalQRCodeReportStruct.f56793e = kc.c();
        newPersionalQRCodeReportStruct.f56794f = i17;
        newPersionalQRCodeReportStruct.f56795g = newPersionalQRCodeReportStruct.b("QRCodeUrl", qrUrl, true);
        newPersionalQRCodeReportStruct.f56796h = newPersionalQRCodeReportStruct.b("Username", w1.s(), true);
        newPersionalQRCodeReportStruct.f56797i = newPersionalQRCodeReportStruct.b("QRCodeUrlWithStyle", str != null ? str : "", true);
        newPersionalQRCodeReportStruct.k();
    }
}
