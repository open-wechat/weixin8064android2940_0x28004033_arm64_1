package yf3;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import com.tencent.mm.ui.vj;

/* loaded from: classes.dex */
public class u implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ AddDescriptionUI f435976d;

    public u(AddDescriptionUI addDescriptionUI, h hVar) {
        this.f435976d = addDescriptionUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int iC;
        com.tencent.mm.ui.tools.q3.b(400, editable.toString());
        AddDescriptionUI addDescriptionUI = this.f435976d;
        addDescriptionUI.f144886f.e(this);
        String string = editable.toString();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            int iF = com.tencent.mm.ui.tools.q3.f(string);
            com.tencent.mm.ui.tools.q3.d(400, string);
            if (iF > 400 && (iC = com.tencent.mm.ui.tools.q3.c(400, string)) > 0 && iC < 400 && iC < string.length()) {
                addDescriptionUI.f144886f.setText(string.substring(0, iC + 1));
                MMLimitedClearEditText mMLimitedClearEditText = addDescriptionUI.f144886f;
                mMLimitedClearEditText.setSelection(mMLimitedClearEditText.getText().length());
                vj.a();
            }
        }
        addDescriptionUI.f144886f.b(this);
        addDescriptionUI.O6();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
