package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class pf implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SayHiWithSnsPermissionUI3 f435834d;

    public pf(SayHiWithSnsPermissionUI3 sayHiWithSnsPermissionUI3) {
        this.f435834d = sayHiWithSnsPermissionUI3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f435834d.hideVKB();
        a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiWithSnsPermissionUI3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
