package zj4;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* loaded from: classes6.dex */
public final class l implements DialogInterface.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dk4.j f445332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f445333e;

    public l(dk4.j jVar, p pVar) {
        this.f445332d = jVar;
        this.f445333e = pVar;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return false;
        }
        this.f445332d.setOnDismissListener(new k(this.f445333e));
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        return true;
    }
}
