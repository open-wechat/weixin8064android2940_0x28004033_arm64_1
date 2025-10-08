package z95;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;

/* loaded from: classes10.dex */
public class s implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f442982d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditHintPasswdView f442983e;

    public s(EditHintPasswdView editHintPasswdView, Context context) {
        this.f442983e = editHintPasswdView;
        this.f442982d = context;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        m2.j("MicroMsg.EditHintPasswdView", "after textchange", null);
        EditHintPasswdView editHintPasswdView = this.f442983e;
        if (editHintPasswdView.f200798s) {
            m2.j("MicroMsg.EditHintPasswdView", "afterTextChanged accessibilitySecuritySwitchSvrOpen", null);
            editHintPasswdView.f200797r = editHintPasswdView.f200786d.getInputLength();
        } else {
            editHintPasswdView.setContentDescription(this.f442982d.getString(R.string.l3p, editHintPasswdView.f200786d.getText().toString().length() + ""));
        }
        t tVar = editHintPasswdView.f200792m;
        if (tVar != null) {
            tVar.onInputValidChange(editHintPasswdView.c());
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
