package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class q implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddDescriptionUI f435836d;

    public q(AddDescriptionUI addDescriptionUI) {
        this.f435836d = addDescriptionUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/AddDescriptionUI$8", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        o55.r rVar = new o55.r(this.f435836d.getContext(), view);
        rVar.f316747u = new o(this);
        rVar.f316750x = new p(this);
        rVar.m();
        a.i(false, this, "com/tencent/mm/plugin/profile/ui/AddDescriptionUI$8", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
