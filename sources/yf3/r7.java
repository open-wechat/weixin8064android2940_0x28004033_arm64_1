package yf3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class r7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NormalProfileHeaderPreference f435897d;

    public r7(NormalProfileHeaderPreference normalProfileHeaderPreference) {
        this.f435897d = normalProfileHeaderPreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/NormalProfileHeaderPreference$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        NormalProfileHeaderPreference normalProfileHeaderPreference = this.f435897d;
        intent.putExtra("finder_username", normalProfileHeaderPreference.X.getUsername());
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1.f11528a.t(normalProfileHeaderPreference.f186180d, intent);
        a.h(this, "com/tencent/mm/plugin/profile/ui/NormalProfileHeaderPreference$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
