package yf3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddDescriptionUI f435597d;

    public h(AddDescriptionUI addDescriptionUI) {
        this.f435597d = addDescriptionUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/AddDescriptionUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = AddDescriptionUI.C;
        AddDescriptionUI addDescriptionUI = this.f435597d;
        addDescriptionUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) addDescriptionUI.getContext(), 1, true);
        i1Var.f198461i = new j(addDescriptionUI);
        i1Var.f198469q = new k(addDescriptionUI);
        i1Var.u();
        a.h(this, "com/tencent/mm/plugin/profile/ui/AddDescriptionUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
