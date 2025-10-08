package zx0;

import android.view.View;
import com.tencent.mm.openim.ui.view.BaseDialogView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseDialogView f447879d;

    public h(BaseDialogView baseDialogView) {
        this.f447879d = baseDialogView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/openim/ui/view/BaseDialogView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = this.f447879d.f68136r;
        if (aVar != null) {
            aVar.a(4);
        }
        ie0.a.h(this, "com/tencent/mm/openim/ui/view/BaseDialogView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
