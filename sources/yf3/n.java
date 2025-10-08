package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddDescriptionUI f435760d;

    public n(AddDescriptionUI addDescriptionUI) {
        this.f435760d = addDescriptionUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/AddDescriptionUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AddDescriptionUI.M6(this.f435760d, 2);
        a.h(this, "com/tencent/mm/plugin/profile/ui/AddDescriptionUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
