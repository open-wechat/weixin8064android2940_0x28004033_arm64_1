package z95;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes10.dex */
public class c0 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletFormView f442966d;

    public c0(WalletFormView walletFormView) {
        this.f442966d = walletFormView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        WalletFormView.a(this.f442966d, editable);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
