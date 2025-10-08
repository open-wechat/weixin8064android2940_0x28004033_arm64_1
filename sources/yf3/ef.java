package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class ef implements i80.p {

    /* renamed from: a */
    public final /* synthetic */ CharSequence f435525a;

    /* renamed from: b */
    public final /* synthetic */ ff f435526b;

    public ef(ff ffVar, CharSequence charSequence) {
        this.f435526b = ffVar;
        this.f435525a = charSequence;
    }

    @Override // i80.p
    public void a(String str) {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        ff ffVar = this.f435526b;
        if (!zK0) {
            SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI = ffVar.f435554e;
            sayHiWithSnsPermissionUI.A[3] = 1;
            sayHiWithSnsPermissionUI.F = true;
        }
        ffVar.f435554e.f145053i.setText(((Object) this.f435525a) + str);
        ffVar.f435554e.f145053i.clearFocus();
        View view = ffVar.f435554e.f145055m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI$WriteRemarkSpan$1", "onClick", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI$WriteRemarkSpan$1", "onClick", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
