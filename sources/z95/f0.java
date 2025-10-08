package z95;

import android.text.method.NumberKeyListener;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes7.dex */
public class f0 extends NumberKeyListener {
    public f0(WalletFormView walletFormView) {
    }

    @Override // android.text.method.NumberKeyListener
    public char[] getAcceptedChars() {
        return new char[]{'1', '2', '3', '4', '5', '6', '7', '8', '9', '0', 'x', 'X'};
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return 1;
    }
}
