package z95;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.WalletEntryChangeAccountEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes10.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k f442975d;

    public i(k kVar) {
        this.f442975d = kVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        String strJ = qy1.d.g().j("clicfg_wcpay_host_change_to_cn_android", "", false, false);
        boolean z16 = (x8.K0(strJ) || x8.O(strJ, 0) == 0) ? false : true;
        k kVar = this.f442975d;
        if (z16) {
            r1.Y(kVar.f442976d, "https://tenpay.wechatpay.cn/cgi-bin/mmpayweb-bin/payunregshow?operation=1", false);
        } else {
            r1.Y(kVar.f442976d, "https://wx.tenpay.com/cgi-bin/mmpayweb-bin/payunregshow?operation=1", false);
        }
        new WalletEntryChangeAccountEvent().e();
    }
}
