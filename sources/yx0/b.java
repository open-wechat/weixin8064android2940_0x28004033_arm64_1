package yx0;

import android.content.DialogInterface;
import com.tencent.mm.openim.ui.dialog.OpenIMConfirmDialogView;

/* loaded from: classes7.dex */
public final class b implements DialogInterface.OnShowListener {

    /* renamed from: d */
    public final /* synthetic */ c f440187d;

    public b(c cVar) {
        this.f440187d = cVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        OpenIMConfirmDialogView openIMConfirmDialogView = this.f440187d.f440189g;
        if (openIMConfirmDialogView != null) {
            openIMConfirmDialogView.h();
        }
    }
}
