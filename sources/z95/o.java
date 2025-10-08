package z95;

import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes10.dex */
public abstract class o implements aa5.b {
    public o(b bVar) {
    }

    @Override // aa5.b
    public boolean a(WalletFormView walletFormView, String str) {
        return false;
    }

    @Override // aa5.b
    public boolean b() {
        return this instanceof b;
    }

    @Override // aa5.b
    public boolean c(WalletFormView walletFormView) {
        return true;
    }

    @Override // aa5.b
    public boolean d(WalletFormView walletFormView, String str) {
        return false;
    }

    @Override // aa5.b
    public String e(WalletFormView walletFormView, String str) {
        return null;
    }
}
