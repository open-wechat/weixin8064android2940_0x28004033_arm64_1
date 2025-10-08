package yf3;

import android.view.View;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final x9 f436075d = new x9();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/OpenIMKefuProfileSettingUI$onCreate$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a.h(this, "com/tencent/mm/plugin/profile/ui/OpenIMKefuProfileSettingUI$onCreate$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
