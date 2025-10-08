package yf3;

import android.view.View;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o7 f435697d;

    public k7(o7 o7Var) {
        this.f435697d = o7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/FriendProfilePreference$onBindView$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f435697d.f435798h;
        kotlin.jvm.internal.o.d(view);
        lVar.invoke(view);
        a.h(this, "com/tencent/mm/plugin/profile/ui/FriendProfilePreference$onBindView$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
