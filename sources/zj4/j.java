package zj4;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class j implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f445330d;

    public j(p pVar) {
        this.f445330d = pVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        p.a(this.f445330d, 5);
    }
}
