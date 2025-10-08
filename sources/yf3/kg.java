package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class kg implements i80.p {

    /* renamed from: a */
    public final /* synthetic */ CharSequence f435707a;

    /* renamed from: b */
    public final /* synthetic */ lg f435708b;

    public kg(lg lgVar, CharSequence charSequence) {
        this.f435708b = lgVar;
        this.f435707a = charSequence;
    }

    @Override // i80.p
    public void a(String str) {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        lg lgVar = this.f435708b;
        if (!zK0) {
            SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = lgVar.f435735e;
            sayHiWithSnsPermissionUI3.F[3] = 1;
            sayHiWithSnsPermissionUI3.getClass();
        }
        lgVar.f435735e.f145088i.setText(((Object) this.f435707a) + str);
        lgVar.f435735e.f145088i.clearFocus();
        View view = lgVar.f435735e.f145090m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3$WriteRemarkSpan$1", "onClick", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3$WriteRemarkSpan$1", "onClick", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
