package z95;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import com.tenpay.android.wechat.TenpaySecureEditText;
import v55.c1;

/* loaded from: classes10.dex */
public class q implements TenpaySecureEditText.I993EnvListener {
    public q(EditHintPasswdView editHintPasswdView) {
    }

    @Override // com.tenpay.android.wechat.TenpaySecureEditText.I993EnvListener
    public boolean is993Env() {
        boolean zNa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_sm2_993_abtest, false);
        boolean z16 = c1.f378898a.i(v55.y.RepairerConfig_Pay_993TEST_Int, 0) == 1;
        boolean zA = vs4.c.a();
        boolean z17 = v9.f182562d;
        m2.j("MicroMsg.EditHintPasswdView", "[is993Env] isSvrOpen: %s, isLocalOpen: %s , hasDebugger: %s \uff0cis993WXPayUsed\uff1a%s", Boolean.valueOf(zNa), Boolean.valueOf(z16), Boolean.valueOf(zA), Boolean.valueOf(z17));
        if (zA && z17) {
            m2.j("MicroMsg.EditHintPasswdView", "[is993Env] true\uff1ahasDebugger && is993WXPayUsed", null);
            return true;
        }
        if (zA && z16) {
            m2.j("MicroMsg.EditHintPasswdView", "[is993Env] true\uff1ahasDebugger && isLocalOpen", null);
            return true;
        }
        m2.j("MicroMsg.EditHintPasswdView", "[is993Env] use normal mode\uff1a%s", Boolean.valueOf(zNa));
        return zNa;
    }
}
