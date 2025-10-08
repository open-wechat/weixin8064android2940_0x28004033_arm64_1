package zr0;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.MaasAIDialogActionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import q90.t4;
import r90.p4;

/* loaded from: classes6.dex */
public final class c implements l3 {

    /* renamed from: a */
    public final /* synthetic */ o3 f447200a;

    /* renamed from: b */
    public final /* synthetic */ di5.a f447201b;

    public c(o3 o3Var, di5.a aVar) {
        this.f447200a = o3Var;
        this.f447201b = aVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        String strFa = ((t4) ((p4) n0.c(p4.class))).fa();
        MaasAIDialogActionReportStruct maasAIDialogActionReportStruct = new MaasAIDialogActionReportStruct();
        maasAIDialogActionReportStruct.f56105e = maasAIDialogActionReportStruct.b("sessionid_", strFa, true);
        maasAIDialogActionReportStruct.f56104d = 3;
        m2.j("MicroMsg.AITemplateUtils", "reportDialogAction sessionId:" + strFa + " action:3", null);
        maasAIDialogActionReportStruct.k();
        r4.G().C("kv_ai_permission", true);
        this.f447200a.z();
        this.f447201b.invoke();
    }
}
