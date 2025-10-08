package yx0;

import android.view.View;
import com.tencent.mm.openim.ui.dialog.OpenIMKefuConfirmDialogView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import ox0.c1;

/* loaded from: classes7.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OpenIMKefuConfirmDialogView f440207d;

    public k(OpenIMKefuConfirmDialogView openIMKefuConfirmDialogView) {
        this.f440207d = openIMKefuConfirmDialogView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/openim/ui/dialog/OpenIMKefuConfirmDialogView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xx0.r rVar = this.f440207d.f68121w1;
        if (rVar != null) {
            xx0.h hVar = (xx0.h) rVar;
            m2.j("MicroMsg.OpenIMKefuConfirmDialogUIModelImpl", "showConfirmDialog onConfirmClick", null);
            ox0.m mVar = hVar.f428182a.f428175e;
            if (mVar != null) {
                ((c1) mVar).c(hVar.f428183b);
            }
        }
        ie0.a.h(this, "com/tencent/mm/openim/ui/dialog/OpenIMKefuConfirmDialogView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
