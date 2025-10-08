package zj4;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class m implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f445334d;

    public m(p pVar) {
        this.f445334d = pVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        p pVar = this.f445334d;
        pVar.b(0, null);
        s.b(pVar.f445338b, 4, pVar.f445340d);
    }
}
