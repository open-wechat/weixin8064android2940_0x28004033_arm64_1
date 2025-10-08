package zj4;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class b implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f445318d;

    public b(p pVar) {
        this.f445318d = pVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        p.a(this.f445318d, 4);
    }
}
