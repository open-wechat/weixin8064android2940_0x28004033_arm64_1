package yf3;

import android.content.Intent;
import com.tencent.mm.autogen.events.RecoverAccountFriendEvent;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import dl.kq;
import rz0.a;

/* loaded from: classes7.dex */
public class g9 implements gr.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j9 f435566d;

    public g9(j9 j9Var) {
        this.f435566d = j9Var;
    }

    @Override // gr.e
    public void a(boolean z16, boolean z17, String str, String str2) {
        a aVarG;
        int length;
        j9 j9Var = this.f435566d;
        if (z16) {
            j9Var.f435664f.E1.d("hide_btn");
            NormalUserFooterPreference normalUserFooterPreference = j9Var.f435664f;
            normalUserFooterPreference.E1.c();
            normalUserFooterPreference.A1 = true;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NormalUserFooterPreference", "addContact respUsername is empty", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(931, 21);
            }
            if (((int) normalUserFooterPreference.K.f61774x2) == 0) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    normalUserFooterPreference.K.c2(str);
                }
                ((com.tencent.mm.storage.o3) nt0.n8.b().r()).i0(normalUserFooterPreference.K);
                ((com.tencent.mm.storage.o3) nt0.n8.b().r()).m(normalUserFooterPreference.K.h1());
            }
            com.tencent.mm.storage.d3 d3Var = normalUserFooterPreference.K;
            if (((int) d3Var.f61774x2) <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NormalUserFooterPreference", "addContact : insert contact failed", null);
            } else {
                if (!d3Var.u2() && normalUserFooterPreference.M == 15 && (aVarG = nz0.k.aa().g(normalUserFooterPreference.K.h1())) != null) {
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    String strH1 = normalUserFooterPreference.K.h1();
                    Integer numValueOf = Integer.valueOf(!com.tencent.mm.sdk.platformtools.x8.K0(aVarG.e()) ? 1 : 0);
                    String[] strArrB = com.tencent.mm.contact.a.b(normalUserFooterPreference.K);
                    if (strArrB == null) {
                        length = 0;
                    } else {
                        length = 5;
                        if (strArrB.length < 5) {
                            length = strArrB.length;
                        }
                    }
                    g0Var.c(12040, strH1, 3, numValueOf, Integer.valueOf(length));
                }
                nt0.b2.k0(normalUserFooterPreference.K);
                normalUserFooterPreference.K = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(normalUserFooterPreference.K.h1(), true);
                j9Var.f();
                rz0.y1.c(normalUserFooterPreference.K.Q0(), 0);
                RecoverAccountFriendEvent recoverAccountFriendEvent = new RecoverAccountFriendEvent();
                String strQ0 = normalUserFooterPreference.K.Q0();
                kq kqVar = recoverAccountFriendEvent.f52015g;
                kqVar.f213432a = strQ0;
                kqVar.f213433b = 1;
                recoverAccountFriendEvent.e();
            }
        } else if (z17) {
            yv0.w.aa().m1(str, 2);
            rz0.y1.c(j9Var.f435664f.K.Q0(), 1);
            RecoverAccountFriendEvent recoverAccountFriendEvent2 = new RecoverAccountFriendEvent();
            String strQ02 = j9Var.f435664f.K.Q0();
            kq kqVar2 = recoverAccountFriendEvent2.f52015g;
            kqVar2.f213432a = strQ02;
            kqVar2.f213433b = 1;
            recoverAccountFriendEvent2.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NormalUserFooterPreference", "canAddContact fail, maybe interrupt by IOnNeedSentVerify, username = " + str, null);
        }
        if (z16 || z17) {
            Intent intent = j9Var.f435664f.C1.getIntent();
            int intExtra = intent.getIntExtra("search_kvstat_scene", 0);
            int intExtra2 = intent.getIntExtra("search_kvstat_position", 0);
            if (intExtra <= 0 || intExtra2 <= 0 || com.tencent.mm.plugin.fts.ui.m2.d(6L)) {
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10991, Integer.valueOf(intExtra), 6, Integer.valueOf(intExtra2));
        }
    }
}
