package yf3;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class ig implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ xp4.d4 f435653d;

    public ig(jg jgVar, xp4.d4 d4Var) {
        this.f435653d = d4Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        xp4.d4 d4Var = this.f435653d;
        if (d4Var.f425940y != null) {
            rg0.j1.d().d(d4Var.f425940y);
        }
    }
}
