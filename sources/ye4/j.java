package ye4;

import android.content.Intent;
import com.tencent.mm.plugin.wallet.ui.WalletJsApiAdapterUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class j implements mq4.i {

    /* renamed from: a */
    public final /* synthetic */ WalletJsApiAdapterUI f435258a;

    public j(WalletJsApiAdapterUI walletJsApiAdapterUI) {
        this.f435258a = walletJsApiAdapterUI;
    }

    @Override // mq4.i
    public void onKindaBusinessCallback(Intent intent) {
        int intExtra = intent.getIntExtra("retcode", 0);
        m2.j("MicroMsg.WalletJsApiAdapterUI", "startGetEncryptHKPasswd callback, retcode is %s", Integer.valueOf(intExtra));
        WalletJsApiAdapterUI walletJsApiAdapterUI = this.f435258a;
        if (intExtra == 1) {
            walletJsApiAdapterUI.setResult(-1, intent);
        } else {
            walletJsApiAdapterUI.setResult(0, intent);
        }
        walletJsApiAdapterUI.finish();
    }
}
