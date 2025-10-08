package zl2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f446097d;

    public k(l lVar) {
        this.f446097d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uic/FinderMixCellSearchUIC$onCreate$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppCompatActivity activity = this.f446097d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((p) d05.z.f207384a.a(activity).a(p.class)).getActiveFragment().b0();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uic/FinderMixCellSearchUIC$onCreate$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
