package z95;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes10.dex */
public class a0 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public boolean f442963d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletFormView f442964e;

    public a0(WalletFormView walletFormView) {
        this.f442964e = walletFormView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string = editable.toString();
        boolean zStartsWith = string.startsWith(".");
        WalletFormView walletFormView = this.f442964e;
        if (zStartsWith) {
            editable.insert(0, "0");
        } else if (walletFormView.U && WalletFormView.f(string, walletFormView.f200804h)) {
            return;
        }
        boolean zN = walletFormView.n();
        i0 i0Var = walletFormView.f200808n;
        if (i0Var != null) {
            if (zN != this.f442963d) {
                i0Var.onInputValidChange(zN);
                this.f442963d = walletFormView.n();
            }
            i0 i0Var2 = walletFormView.f200808n;
        }
        walletFormView.s();
        if (walletFormView.f200816t) {
            WalletFormView.a(walletFormView, editable);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        k0 k0Var = this.f442964e.f200800d;
        if (k0Var != null) {
            k0Var.a(charSequence);
        }
    }
}
