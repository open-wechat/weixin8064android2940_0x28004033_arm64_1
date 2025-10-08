package yf3;

import android.view.View;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class e9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j9 f435518d;

    public e9(j9 j9Var) {
        this.f435518d = j9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NormalHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f435518d.c();
        a.h(this, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NormalHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
