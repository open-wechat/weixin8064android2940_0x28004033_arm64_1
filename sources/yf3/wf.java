package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class wf implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI3 f436060d;

    public wf(SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3) {
        this.f436060d = sayHiWithSnsPermissionUI3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SayHiWithSnsPermissionUI3.K1;
        SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3 = this.f436060d;
        if (!sayHiWithSnsPermissionUI3.X6()) {
            Boolean bool = Boolean.FALSE;
            sayHiWithSnsPermissionUI3.V = bool;
            sayHiWithSnsPermissionUI3.b7(bool.booleanValue());
            sayHiWithSnsPermissionUI3.M6();
        }
        sayHiWithSnsPermissionUI3.c7();
        a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
