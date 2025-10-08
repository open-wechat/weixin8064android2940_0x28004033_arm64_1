package zr0;

import android.content.Context;
import android.widget.Button;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.MaasAIDialogActionReportStruct;
import com.tencent.mm.mj_template.sns.compose.widget.j5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import kotlin.jvm.internal.o;
import q90.t4;
import r90.p4;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f447202a = new d();

    public final void a(j5 snsTemplateListData, Context context, di5.a onClick) {
        o.g(snsTemplateListData, "snsTemplateListData");
        o.g(context, "context");
        o.g(onClick, "onClick");
        String str = snsTemplateListData.f65910k;
        if (str == null || str.length() == 0) {
            onClick.invoke();
            return;
        }
        if (r4.G().i("kv_ai_permission", false)) {
            onClick.invoke();
            return;
        }
        m2.j("MicroMsg.AITemplateUtils", "checkAITemplatePermission :" + str, null);
        o3 o3Var = new o3(context, 1, 0, true);
        o3Var.m(is4.a.r(context, R.string.f46319sg), is4.a.r(context, R.string.hh_));
        Button button = o3Var.f198548t;
        if (button != null) {
            oj.p0(button.getPaint());
        }
        Button button2 = o3Var.f198549u;
        if (button2 != null) {
            oj.p0(button2.getPaint());
        }
        o3Var.i(R.layout.dms);
        b bVar = new b(o3Var);
        c cVar = new c(o3Var, onClick);
        o3Var.D = bVar;
        o3Var.E = cVar;
        o3Var.A();
        b(1);
    }

    public final void b(int i16) {
        String strFa = ((t4) ((p4) n0.c(p4.class))).fa();
        MaasAIDialogActionReportStruct maasAIDialogActionReportStruct = new MaasAIDialogActionReportStruct();
        maasAIDialogActionReportStruct.f56105e = maasAIDialogActionReportStruct.b("sessionid_", strFa, true);
        maasAIDialogActionReportStruct.f56104d = i16;
        m2.j("MicroMsg.AITemplateUtils", "reportDialogAction sessionId:" + strFa + " action:" + i16, null);
        maasAIDialogActionReportStruct.k();
    }
}
