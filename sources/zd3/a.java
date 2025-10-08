package zd3;

import ae3.g;
import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.at4;
import wq4.az;
import wq4.bz;
import wq4.fn4;
import wq4.zy;

/* loaded from: classes13.dex */
public final class a extends i {
    public a(String str, String str2, String str3, at4 reportInfo, String str4, String str5, String str6) {
        o.g(reportInfo, "reportInfo");
        zy zyVar = new zy();
        bz bzVar = new bz();
        fn4 fn4Var = new fn4();
        fn4Var.set(0, str3);
        g gVar = g.f2712a;
        fn4Var.set(1, gVar.f(str2, "0425f42ebcd1f19badf9b41753227383721e2df2a36b36420cda9b46d9f9c72f6025b2bc388defa7cb1c6482b156e7c9c44ffdd5a16a82f007e1e929a178769554"));
        fn4Var.set(2, gVar.f(str, "0425f42ebcd1f19badf9b41753227383721e2df2a36b36420cda9b46d9f9c72f6025b2bc388defa7cb1c6482b156e7c9c44ffdd5a16a82f007e1e929a178769554"));
        fn4Var.set(3, str4);
        fn4Var.set(4, str5);
        fn4Var.set(5, str6);
        m2.j("MicroMsg.CgiOpenPalmOpenResource", "[param] palm_file_id:" + fn4Var.getString(0) + ", aes_key:" + fn4Var.getString(1) + ", encrypt_palm_file_key:" + fn4Var.getString(2) + ", palm_image_md5:" + fn4Var.getString(3) + ",palm_liveness_image_md5:" + fn4Var.getString(4) + ", palm_video_md5:" + fn4Var.getString(5), null);
        az azVar = new az();
        azVar.set(0, str == null ? "" : str);
        azVar.set(4, reportInfo);
        azVar.set(5, 2);
        azVar.set(6, fn4Var);
        m2.j("MicroMsg.CgiOpenPalmOpenResource", "[param] sid:" + azVar.getString(0) + ", cdn_data_format:" + azVar.getInteger(5), null);
        zyVar.set(1, azVar);
        l lVar = new l();
        lVar.f66574a = zyVar;
        lVar.f66575b = bzVar;
        lVar.f66576c = "/cgi-bin/mmpay-bin/industry/checkpalmuseronlineopenresource";
        lVar.f66577d = 5086;
        lVar.f66588o = 2;
        k(lVar.a());
    }
}
