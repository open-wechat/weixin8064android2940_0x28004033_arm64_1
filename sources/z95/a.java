package z95;

import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes10.dex */
public class a extends o {
    public a() {
        super(null);
    }

    @Override // z95.o, aa5.b
    public boolean c(WalletFormView walletFormView) {
        TenpaySecureEditText tenpaySecureEditText = walletFormView.f200804h;
        if (tenpaySecureEditText == null) {
            return false;
        }
        return tenpaySecureEditText.isMoneyAmount();
    }
}
