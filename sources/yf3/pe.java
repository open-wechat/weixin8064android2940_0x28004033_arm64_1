package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class pe implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI f435833d;

    public pe(SayHiWithSnsPermissionUI sayHiWithSnsPermissionUI) {
        this.f435833d = sayHiWithSnsPermissionUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f435833d.hideVKB();
        a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
