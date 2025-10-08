package yx0;

import com.tencent.mm.openim.ui.dialog.OpenIMConfirmDialogView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class e implements zx0.a {

    /* renamed from: a */
    public final /* synthetic */ OpenIMConfirmDialogView f440193a;

    public e(OpenIMConfirmDialogView openIMConfirmDialogView) {
        this.f440193a = openIMConfirmDialogView;
    }

    @Override // zx0.a
    public void a(int i16) {
        o60.r rVar = this.f440193a.f68113v1;
        if (rVar != null) {
            m2.j("MicroMsg.NewContactWidgetNormal", "confirmDialog onClose exitType:%s", Integer.valueOf(i16));
            ((c) ((com.tencent.mm.plugin.profile.u) rVar).f144878a).dismiss();
        }
    }
}
