package yf3;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.profile.ui.SayHiPictureUI;

/* loaded from: classes.dex */
public final class yb implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ SayHiPictureUI f436101d;

    public yb(SayHiPictureUI sayHiPictureUI) {
        this.f436101d = sayHiPictureUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        int i19 = SayHiPictureUI.f145043i;
        SayHiPictureUI sayHiPictureUI = this.f436101d;
        if (sayHiPictureUI.N6().getVisibility() != 0) {
            ud udVar = (ud) sayHiPictureUI.component(ud.class);
            if (!udVar.f436005r.equals(udVar.F3().getText().toString())) {
                sayHiPictureUI.N6().setVisibility(0);
            }
        }
        if (!sayHiPictureUI.L6().isShowAddPhotoLayout || !wk5.n0.K(sayHiPictureUI.L6().getText())) {
            sayHiPictureUI.M6().setEnabled(true);
        } else {
            sayHiPictureUI.N6().setVisibility(8);
            sayHiPictureUI.M6().setEnabled(false);
        }
    }
}
