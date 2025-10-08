package zo0;

import android.text.Editable;
import android.view.View;

/* loaded from: classes12.dex */
public final class e0 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ t f446468d;

    public e0(t tVar) {
        this.f446468d = tVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        t tVar = this.f446468d;
        if (z16) {
            Editable text = tVar.getEditText().getText();
            boolean z17 = false;
            if (text != null) {
                if (text.length() > 0) {
                    z17 = true;
                }
            }
            if (z17) {
                tVar.Q();
                return;
            }
        }
        tVar.J();
    }
}
