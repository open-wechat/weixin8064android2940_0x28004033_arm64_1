package yf3;

import android.view.View;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class b9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d9 f435425d;

    public b9(d9 d9Var) {
        this.f435425d = d9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NearByFriendHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f435425d.m();
        a.h(this, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NearByFriendHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
