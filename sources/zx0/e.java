package zx0;

import com.tencent.mm.openim.ui.view.BaseDialogView;

/* loaded from: classes7.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseDialogView f447874d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f447875e;

    public e(BaseDialogView baseDialogView, int i16) {
        this.f447874d = baseDialogView;
        this.f447875e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f447874d.f68129i;
        if (bVar != null) {
            bVar.dismissDialog(this.f447875e);
        }
    }
}
