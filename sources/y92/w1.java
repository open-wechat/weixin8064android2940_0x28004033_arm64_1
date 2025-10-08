package y92;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* loaded from: classes3.dex */
public final class w1 implements DialogInterface.OnKeyListener {

    /* renamed from: d */
    public final /* synthetic */ z1 f433215d;

    public w1(z1 z1Var) {
        this.f433215d = z1Var;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return false;
        }
        z1 z1Var = this.f433215d;
        v72.m1 m1Var = z1Var.K;
        if (m1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        if (!(m1Var.f379873w.getTranslationY() == 0.0f)) {
            z1Var.S();
        } else if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        return true;
    }
}
