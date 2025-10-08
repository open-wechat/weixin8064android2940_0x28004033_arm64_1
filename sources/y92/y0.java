package y92;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes3.dex */
public final class y0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ f1 f433224d;

    public y0(f1 f1Var) {
        this.f433224d = f1Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        if (editable == null || (string = editable.toString()) == null) {
            string = "";
        }
        this.f433224d.x(string);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
