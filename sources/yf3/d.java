package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddDescriptionUI f435473d;

    public d(AddDescriptionUI addDescriptionUI) {
        this.f435473d = addDescriptionUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/AddDescriptionUI$10", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        o55.r rVar = new o55.r(this.f435473d.getContext(), view);
        rVar.f316747u = new b(this);
        rVar.f316750x = new c(this);
        rVar.m();
        a.i(false, this, "com/tencent/mm/plugin/profile/ui/AddDescriptionUI$10", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
