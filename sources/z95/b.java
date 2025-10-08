package z95;

import android.text.InputFilter;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes10.dex */
public class b extends o {
    public b() {
        super(null);
    }

    @Override // z95.o, aa5.b
    public boolean a(WalletFormView walletFormView, String str) {
        if (x8.K0(str) || str.length() > 5) {
            return false;
        }
        walletFormView.setSelection(0);
        walletFormView.set3DesToView(str);
        walletFormView.setMaxInputLength(24 - str.length());
        walletFormView.setFilters(new InputFilter[]{new InputFilter.LengthFilter(walletFormView.getMaxInputLength())});
        return true;
    }

    @Override // z95.o, aa5.b
    public boolean c(WalletFormView walletFormView) {
        TenpaySecureEditText tenpaySecureEditText = walletFormView.f200804h;
        if (tenpaySecureEditText == null) {
            return false;
        }
        return tenpaySecureEditText.isBankcardNum();
    }

    @Override // z95.o, aa5.b
    public boolean d(WalletFormView walletFormView, String str) {
        if (x8.K0(str) || str.length() > 5) {
            return false;
        }
        walletFormView.setSelection(0);
        walletFormView.setBankcardTail(str);
        walletFormView.setMaxInputLength(24 - str.length());
        walletFormView.setFilters(new InputFilter[]{new InputFilter.LengthFilter(walletFormView.getMaxInputLength())});
        return true;
    }

    @Override // z95.o, aa5.b
    public String e(WalletFormView walletFormView, String str) {
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return str.replaceAll(" ", "");
    }
}
