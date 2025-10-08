package yf3;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;

/* loaded from: classes13.dex */
public class yf implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI3 f436106d;

    public yf(SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3) {
        this.f436106d = sayHiWithSnsPermissionUI3;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f436106d;
        boolean[] zArr = sayHiWithSnsPermissionUI3.f145115y1;
        boolean z16 = zArr[0];
        xc3.r rVar = xc3.r.INSTANCE;
        if (z16) {
            zArr[0] = false;
            rVar.ta("ie_ver_usr");
        }
        rVar.w5("ie_ver_usr");
        if (!charSequence.equals(sayHiWithSnsPermissionUI3.f145085f) && !sayHiWithSnsPermissionUI3.K) {
            sayHiWithSnsPermissionUI3.f145085f = charSequence.toString();
            sayHiWithSnsPermissionUI3.f145086g.setVisibility(0);
            sayHiWithSnsPermissionUI3.f145087h.setVisibility(8);
        }
        if (sayHiWithSnsPermissionUI3.K) {
            sayHiWithSnsPermissionUI3.K = false;
        }
    }
}
