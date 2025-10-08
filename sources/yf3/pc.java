package yf3;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class pc implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f435830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f435831e;

    public pc(ud udVar, TextView textView) {
        this.f435830d = udVar;
        this.f435831e = textView;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/SayHiPictureUIC$initCommonSayHi$1$1$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        ud udVar = this.f435830d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) udVar.getActivity(), 1, true);
        i1Var.q(udVar.getActivity().getString(R.string.hns), 17, 0);
        i1Var.f198461i = new nc(udVar);
        i1Var.f198469q = new oc(udVar, this.f435831e);
        i1Var.u();
        a.i(false, this, "com/tencent/mm/plugin/profile/ui/SayHiPictureUIC$initCommonSayHi$1$1$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
