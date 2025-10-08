package zo0;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes12.dex */
public final class w implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ t f446496d;

    /* renamed from: e */
    public final /* synthetic */ i0 f446497e;

    public w(t tVar, i0 i0Var) {
        this.f446496d = tVar;
        this.f446497e = i0Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        if (this.f446496d.getSelectedTabPage() == e.f446465e) {
            this.f446497e.i4(charSequence);
        }
    }
}
