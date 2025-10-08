package z95;

import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes10.dex */
public class n extends o {

    /* renamed from: a, reason: collision with root package name */
    public int f442978a;

    /* renamed from: b, reason: collision with root package name */
    public final WalletFormView f442979b;

    public n(int i16, WalletFormView walletFormView) {
        super(null);
        this.f442979b = walletFormView;
        this.f442978a = i16;
        if (i16 == 1) {
            if (walletFormView != null) {
                walletFormView.setKeyListener(new m(this));
            }
        } else if (walletFormView != null) {
            walletFormView.setInputType(1);
        }
    }

    @Override // z95.o, aa5.b
    public boolean c(WalletFormView walletFormView) {
        int i16 = this.f442978a;
        TenpaySecureEditText tenpaySecureEditText = walletFormView.f200804h;
        if (tenpaySecureEditText == null) {
            return false;
        }
        return tenpaySecureEditText.isAreaIDCardNum(i16);
    }

    public void f(int i16) {
        this.f442978a = i16;
        WalletFormView walletFormView = this.f442979b;
        if (i16 == 1) {
            if (walletFormView != null) {
                walletFormView.setKeyListener(new m(this));
            }
        } else if (walletFormView != null) {
            walletFormView.setInputType(1);
        }
    }
}
