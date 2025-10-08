package yf3;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class we implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI f436059d;

    public we(SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI) {
        this.f436059d = sayHiWithSnsPermissionUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        View view;
        int iF = com.tencent.mm.ui.tools.q3.f(editable.toString());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiWithSnsPermissionUI", "afterTextChanged() MAX_REMARK_NAME_LENGTH:%s curLength:%s", 64, Integer.valueOf(iF));
        SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = this.f436059d;
        if (iF >= 64 && (view = sayHiWithSnsPermissionUI.f145057o) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI$6", "afterTextChanged", "(Landroid/text/Editable;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI$6", "afterTextChanged", "(Landroid/text/Editable;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (sayHiWithSnsPermissionUI.f145053i.c()) {
            sayHiWithSnsPermissionUI.L6();
        } else {
            sayHiWithSnsPermissionUI.M6();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
