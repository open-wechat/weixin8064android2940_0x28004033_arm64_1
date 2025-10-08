package zj4;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class a implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f445317d;

    public a(p pVar) {
        this.f445317d = pVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f445317d.b(-1, null);
    }
}
