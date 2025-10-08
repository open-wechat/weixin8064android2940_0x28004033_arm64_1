package yx0;

import android.content.DialogInterface;
import com.tencent.mm.openim.ui.dialog.OpenIMKefuConfirmDialogView;

/* loaded from: classes7.dex */
public final class i implements DialogInterface.OnShowListener {

    /* renamed from: d */
    public final /* synthetic */ j f440197d;

    public i(j jVar) {
        this.f440197d = jVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        OpenIMKefuConfirmDialogView openIMKefuConfirmDialogView = this.f440197d.f440200h;
        if (openIMKefuConfirmDialogView != null) {
            openIMKefuConfirmDialogView.h();
        }
    }
}
