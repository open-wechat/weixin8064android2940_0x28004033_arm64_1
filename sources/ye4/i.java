package ye4;

import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.wallet.ui.WalletJsApiAdapterUI;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes10.dex */
public class i implements t1 {

    /* renamed from: a */
    public final /* synthetic */ WalletJsApiAdapterUI f435257a;

    public i(WalletJsApiAdapterUI walletJsApiAdapterUI) {
        this.f435257a = walletJsApiAdapterUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        WalletJsApiAdapterUI walletJsApiAdapterUI = this.f435257a;
        walletJsApiAdapterUI.setResult(TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND);
        walletJsApiAdapterUI.finish();
    }
}
