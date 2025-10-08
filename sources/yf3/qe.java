package yf3;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;

/* loaded from: classes13.dex */
public class qe implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI f435880d;

    public qe(SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI) {
        this.f435880d = sayHiWithSnsPermissionUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f435880d;
        boolean[] zArr = sayHiWithSnsPermissionUI.f145068t1;
        boolean z16 = zArr[0];
        xc3.r rVar = xc3.r.INSTANCE;
        if (z16) {
            zArr[0] = false;
            rVar.ta("ie_ver_usr");
        }
        rVar.w5("ie_ver_usr");
        if (!charSequence.equals(sayHiWithSnsPermissionUI.f145050f) && !sayHiWithSnsPermissionUI.G) {
            sayHiWithSnsPermissionUI.f145050f = charSequence.toString();
            sayHiWithSnsPermissionUI.f145051g.setVisibility(0);
            sayHiWithSnsPermissionUI.f145052h.setVisibility(8);
        }
        if (sayHiWithSnsPermissionUI.G) {
            sayHiWithSnsPermissionUI.G = false;
        }
    }
}
