package yx0;

import android.view.View;
import com.tencent.mm.openim.ui.dialog.OpenIMConfirmDialogView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ OpenIMConfirmDialogView f440192d;

    public d(OpenIMConfirmDialogView openIMConfirmDialogView) {
        this.f440192d = openIMConfirmDialogView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/openim/ui/dialog/OpenIMConfirmDialogView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o60.r rVar = this.f440192d.f68113v1;
        if (rVar != null) {
            com.tencent.mm.plugin.profile.u uVar = (com.tencent.mm.plugin.profile.u) rVar;
            m2.j("MicroMsg.NewContactWidgetNormal", "confirmDialog onConfirmClick", null);
            uVar.f144882e.g(uVar.f144879b, uVar.f144880c, uVar.f144881d, true, "");
            ((c) uVar.f144878a).dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/openim/ui/dialog/OpenIMConfirmDialogView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
