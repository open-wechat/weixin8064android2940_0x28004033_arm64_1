package z95;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes10.dex */
public class c extends o {
    public c() {
        super(null);
    }

    @Override // z95.o, aa5.b
    public boolean b() {
        return true;
    }

    @Override // z95.o, aa5.b
    public String e(WalletFormView walletFormView, String str) {
        String str2 = (String) walletFormView.getTag();
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        return str2.replace("/", "");
    }
}
