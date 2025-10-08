package zj4;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class h implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f445327d;

    public h(p pVar) {
        this.f445327d = pVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        p.a(this.f445327d, 6);
    }
}
