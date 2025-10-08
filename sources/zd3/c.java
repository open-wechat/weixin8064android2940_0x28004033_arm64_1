package zd3;

import ae3.g;
import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.at4;
import wq4.fn4;
import wq4.oh6;
import wq4.ph6;
import wq4.qh6;

/* loaded from: classes13.dex */
public final class c extends i {
    public c(String str, String str2, String str3, at4 reportInfo, String str4) {
        o.g(reportInfo, "reportInfo");
        oh6 oh6Var = new oh6();
        qh6 qh6Var = new qh6();
        fn4 fn4Var = new fn4();
        fn4Var.set(0, str3);
        g gVar = g.f2712a;
        fn4Var.set(1, gVar.f(str2, "0425f42ebcd1f19badf9b41753227383721e2df2a36b36420cda9b46d9f9c72f6025b2bc388defa7cb1c6482b156e7c9c44ffdd5a16a82f007e1e929a178769554"));
        fn4Var.set(2, gVar.f(str, "0425f42ebcd1f19badf9b41753227383721e2df2a36b36420cda9b46d9f9c72f6025b2bc388defa7cb1c6482b156e7c9c44ffdd5a16a82f007e1e929a178769554"));
        fn4Var.set(3, "");
        fn4Var.set(4, "");
        fn4Var.set(5, str4);
        m2.j("MicroMsg.CgiUploadOnlineOpenResource", "[param] palm_file_id:" + fn4Var.getString(0) + ", aes_key:" + fn4Var.getString(1) + ", encrypt_palm_file_key:" + fn4Var.getString(2) + ", palm_video_md5:" + fn4Var.getString(5), null);
        ph6 ph6Var = new ph6();
        ph6Var.set(3, str == null ? "" : str);
        ph6Var.set(4, reportInfo);
        ph6Var.set(5, 2);
        ph6Var.set(6, fn4Var);
        m2.j("MicroMsg.CgiUploadOnlineOpenResource", "[param] session_id:" + ph6Var.getString(3) + ", cdn_data_format:" + ph6Var.getInteger(5), null);
        oh6Var.set(1, ph6Var);
        l lVar = new l();
        lVar.f66574a = oh6Var;
        lVar.f66575b = qh6Var;
        lVar.f66576c = "/cgi-bin/mmpay-bin/industry/uploadonlineopenresource";
        lVar.f66577d = 29081;
        lVar.f66588o = 2;
        k(lVar.a());
    }
}
