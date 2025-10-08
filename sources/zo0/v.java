package zo0;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes12.dex */
public final class v implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ t f446494d;

    /* renamed from: e */
    public final /* synthetic */ i0 f446495e;

    public v(t tVar, i0 i0Var) {
        this.f446494d = tVar;
        this.f446495e = i0Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        if (this.f446494d.getSelectedTabPage() == e.f446465e) {
            this.f446495e.j4(charSequence);
        }
    }
}
