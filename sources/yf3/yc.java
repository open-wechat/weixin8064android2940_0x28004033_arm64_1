package yf3;

import android.view.View;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class yc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f436102d;

    public yc(ud udVar) {
        this.f436102d = udVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/SayHiPictureUIC$initForSayHiWithSnsPermissionUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ud udVar = this.f436102d;
        String string = udVar.F3().getText().toString();
        ud.C3(udVar, 1, !com.tencent.mm.sdk.platformtools.x8.K0(string) ? 1 : 0);
        udVar.L3(string);
        a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiPictureUIC$initForSayHiWithSnsPermissionUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
