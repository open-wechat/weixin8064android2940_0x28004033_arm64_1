package z13;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKReceiveUI;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.plugin.luckymoney.ui.uo;
import com.tencent.mm.plugin.wallet_core.utils.a0;
import com.tencent.mm.plugin.wallet_core.utils.k0;
import com.tencent.mm.plugin.wallet_core.utils.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.p0;
import qf4.q;
import tw4.e1;
import wq4.k75;
import wq4.nt3;
import wq4.pv2;

/* loaded from: classes10.dex */
public class h implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyHKReceiveUI f441046a;

    public h(LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI) {
        this.f441046a = luckyMoneyHKReceiveUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI = this.f441046a;
        luckyMoneyHKReceiveUI.f136478p.setVisibility(0);
        z4.H(luckyMoneyHKReceiveUI.f136479q);
        luckyMoneyHKReceiveUI.f136478p.setClickable(true);
        luckyMoneyHKReceiveUI.N6();
        m2.j("MicroMsg.LuckyMoneyHKReceiveUI", "do open hb, errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            String str = LuckyMoneyHKReceiveUI.C;
            if (!x8.K0(fVar.f66522c)) {
                str = fVar.f66522c;
            }
            e1.S(luckyMoneyHKReceiveUI.getContext(), str);
            luckyMoneyHKReceiveUI.finish();
            return null;
        }
        pv2 pv2Var = (pv2) fVar.f66523d;
        m2.j("MicroMsg.LuckyMoneyHKReceiveUI", "do open hb, retcode: %s, retmsg: %s", Integer.valueOf(pv2Var.f407668d), pv2Var.f407669e);
        int i16 = pv2Var.f407668d;
        if (i16 == 0) {
            uo.a(luckyMoneyHKReceiveUI.getContext(), R.string.f48248gj5);
            nt3 nt3Var = pv2Var.I;
            if (nt3Var != null) {
                p0.d(nt3Var).g(luckyMoneyHKReceiveUI.getContext(), new g(this, pv2Var));
                return Boolean.TRUE;
            }
            n nVarB = n.b(pv2Var.L);
            if (!k0.d(nVarB)) {
                LuckyMoneyHKReceiveUI.M6(luckyMoneyHKReceiveUI, pv2Var);
                return null;
            }
            luckyMoneyHKReceiveUI.setContentViewVisibility(4);
            k0 k0Var = new k0(luckyMoneyHKReceiveUI);
            k0Var.f170877a = true;
            k0Var.b(nVarB, new a0(k0Var));
            return Boolean.TRUE;
        }
        if (i16 != 416) {
            String str2 = LuckyMoneyHKReceiveUI.C;
            if (!x8.K0(pv2Var.f407669e)) {
                str2 = pv2Var.f407669e;
            }
            e1.S(luckyMoneyHKReceiveUI.getContext(), str2);
            luckyMoneyHKReceiveUI.finish();
            return null;
        }
        m2.j("MicroMsg.LuckyMoneyHKReceiveUI", "need verify realname", null);
        k75 k75Var = pv2Var.D;
        if (k75Var == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("realname_verify_process_jump_activity", ".hk.ui.LuckyMoneyHKReceiveUI");
        bundle.putString("realname_verify_process_jump_plugin", "luckymoney");
        luckyMoneyHKReceiveUI.f136478p.setBackgroundResource(R.drawable.c3t);
        int i17 = k75Var.f402954d;
        if (i17 == 1) {
            m2.j("MicroMsg.LuckyMoneyHKReceiveUI", "showRealnameDialog", null);
            q.g(luckyMoneyHKReceiveUI.getContext(), k75Var.f402955e, 0, k75Var.f402956f, k75Var.f402957g, bundle, false, null, null, 1003, 2);
            return null;
        }
        if (i17 != 2 || x8.K0(k75Var.f402958h)) {
            return null;
        }
        m2.j("MicroMsg.LuckyMoneyHKReceiveUI", "showUploadCreditDialog", null);
        q.h(luckyMoneyHKReceiveUI.getContext(), k75Var.f402955e, k75Var.f402958h, k75Var.f402956f, k75Var.f402957g, false, null);
        return null;
    }
}
