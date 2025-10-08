package yf3;

import android.view.View;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class vc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f436026d;

    public vc(ud udVar) {
        this.f436026d = udVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/SayHiPictureUIC$initForSayHiPictureUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ud udVar = this.f436026d;
        udVar.L3(udVar.F3().getText().toString());
        a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiPictureUIC$initForSayHiPictureUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
