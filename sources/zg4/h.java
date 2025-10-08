package zg4;

import com.tencent.mm.autogen.mmdata.rpt.WCPaySaftyClickReportStruct;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.on4;

/* loaded from: classes10.dex */
public class h implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f444736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GestureGuardLogicUI f444737e;

    public h(GestureGuardLogicUI gestureGuardLogicUI, h3 h3Var) {
        this.f444737e = gestureGuardLogicUI;
        this.f444736d = h3Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        m2.j("MicroMsg.GestureGuardLogicUI", String.format("Scene doModify, errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str), null);
        int i18 = GestureGuardLogicUI.f171275z;
        GestureGuardLogicUI gestureGuardLogicUI = this.f444737e;
        gestureGuardLogicUI.L6();
        if (i16 == 0 && i17 == 0) {
            yg4.i.j(((on4) oVar.f66621b.f66604a).f406688d);
            GestureGuardLogicUI.K6(gestureGuardLogicUI);
            if (gestureGuardLogicUI.f171278g == 0) {
                int i19 = gestureGuardLogicUI.f171293y;
                if (i19 == 1) {
                    WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct = new WCPaySaftyClickReportStruct();
                    wCPaySaftyClickReportStruct.f59182d = 8L;
                    wCPaySaftyClickReportStruct.f59183e = 2L;
                    wCPaySaftyClickReportStruct.k();
                } else if (i19 == 2) {
                    WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct2 = new WCPaySaftyClickReportStruct();
                    wCPaySaftyClickReportStruct2.f59182d = 10L;
                    wCPaySaftyClickReportStruct2.f59183e = 2L;
                    wCPaySaftyClickReportStruct2.k();
                }
            } else {
                String stringExtra = gestureGuardLogicUI.getIntent().getStringExtra("next_action");
                if ("next_action.modify_pattern".equals(stringExtra)) {
                    WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct3 = new WCPaySaftyClickReportStruct();
                    wCPaySaftyClickReportStruct3.f59182d = 5L;
                    wCPaySaftyClickReportStruct3.f59183e = 2L;
                    wCPaySaftyClickReportStruct3.k();
                } else if ("next_action.switch_on_pattern".equals(stringExtra)) {
                    WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct4 = new WCPaySaftyClickReportStruct();
                    wCPaySaftyClickReportStruct4.f59182d = 4L;
                    wCPaySaftyClickReportStruct4.f59183e = 2L;
                    wCPaySaftyClickReportStruct4.k();
                } else {
                    WCPaySaftyClickReportStruct wCPaySaftyClickReportStruct5 = new WCPaySaftyClickReportStruct();
                    wCPaySaftyClickReportStruct5.f59182d = 5L;
                    wCPaySaftyClickReportStruct5.f59183e = 2L;
                    wCPaySaftyClickReportStruct5.k();
                }
            }
        }
        com.tencent.mm.plugin.walletlock.model.n.INSTANCE.i();
        h3 h3Var = this.f444736d;
        if (h3Var != null) {
            return h3Var.callback(i16, i17, str, oVar, n1Var);
        }
        return 0;
    }
}
