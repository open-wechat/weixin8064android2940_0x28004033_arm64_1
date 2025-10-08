package yx0;

import com.tencent.mm.openim.ui.dialog.OpenIMKefuConfirmDialogView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class l implements zx0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OpenIMKefuConfirmDialogView f440208a;

    public l(OpenIMKefuConfirmDialogView openIMKefuConfirmDialogView) {
        this.f440208a = openIMKefuConfirmDialogView;
    }

    @Override // zx0.a
    public void a(int i16) {
        xx0.r rVar = this.f440208a.f68121w1;
        if (rVar != null) {
            m2.j("MicroMsg.OpenIMKefuConfirmDialogUIModelImpl", "showConfirmDialog onClose exitType: " + i16, null);
            xx0.m mVar = ((xx0.h) rVar).f428182a;
            mVar.j(new xx0.g(mVar));
            j jVar = mVar.f428189i;
            if (jVar != null) {
                jVar.dismiss();
            }
        }
    }
}
