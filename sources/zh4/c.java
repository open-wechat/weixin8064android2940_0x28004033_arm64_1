package zh4;

import com.tencent.mm.autogen.mmdata.rpt.WCTopicSearchVCActionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import mh4.e3;
import nt0.kc;
import wq4.be3;
import wq4.u66;

/* loaded from: classes9.dex */
public final class c implements ai4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ai4.a f444928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f444929e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f444930f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f444931g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f444932h;

    public c(ai4.a aVar, h0 h0Var, int i16, String str, String str2) {
        this.f444928d = aVar;
        this.f444929e = h0Var;
        this.f444930f = i16;
        this.f444931g = str;
        this.f444932h = str2;
    }

    @Override // ai4.a
    public void a(String tag, int i16) {
        o.g(tag, "tag");
        this.f444928d.a(tag, i16);
    }

    @Override // ai4.a
    public void b(be3 shareContent) {
        o.g(shareContent, "shareContent");
        this.f444928d.b(shareContent);
        ((u66) this.f444929e.f292782d).f411382q = 1;
    }

    @Override // ai4.a
    public void onDismiss() {
        this.f444928d.onDismiss();
        WCTopicSearchVCActionReportStruct wCTopicSearchVCActionReportStruct = new WCTopicSearchVCActionReportStruct();
        wCTopicSearchVCActionReportStruct.f59252d = 2L;
        h0 h0Var = this.f444929e;
        if (((u66) h0Var.f292782d).f411382q == 1) {
            wCTopicSearchVCActionReportStruct.f59253e = 1L;
        } else {
            wCTopicSearchVCActionReportStruct.f59253e = 2L;
        }
        wCTopicSearchVCActionReportStruct.f59254f = this.f444930f;
        wCTopicSearchVCActionReportStruct.f59255g = kc.e();
        String str = this.f444931g;
        wCTopicSearchVCActionReportStruct.f59256h = d3.E4(str) ? 2L : 1L;
        wCTopicSearchVCActionReportStruct.f59257i = wCTopicSearchVCActionReportStruct.b("EnterSceneId", str, true);
        wCTopicSearchVCActionReportStruct.f59258j = wCTopicSearchVCActionReportStruct.b("SessionId", this.f444932h, true);
        wCTopicSearchVCActionReportStruct.f59259k = wCTopicSearchVCActionReportStruct.b("QueryKey", ((u66) h0Var.f292782d).f411377i, true);
        wCTopicSearchVCActionReportStruct.k();
        e3.m(wCTopicSearchVCActionReportStruct);
        m2.j("MicroMsg.WebSearch.TagSearchUILogic", "stopTagSearchDialog url:" + ((u66) h0Var.f292782d).f411375g, null);
    }
}
