package yf3;

import android.content.Context;
import android.view.View;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class wc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f436055d;

    public wc(ud udVar) {
        this.f436055d = udVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/SayHiPictureUIC$initForSayHiWithSnsPermissionUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "addPhotoLayout onClick called", null);
        ud udVar = this.f436055d;
        udVar.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) udVar.getActivity(), 1, true);
        i1Var.f198461i = new od(udVar);
        i1Var.f198469q = new pd(udVar);
        i1Var.u();
        a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiPictureUIC$initForSayHiWithSnsPermissionUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
