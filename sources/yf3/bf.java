package yf3;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class bf implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ xp4.d4 f435434d;

    public bf(cf cfVar, xp4.d4 d4Var) {
        this.f435434d = d4Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        xp4.d4 d4Var = this.f435434d;
        if (d4Var.f425940y != null) {
            rg0.j1.d().d(d4Var.f425940y);
        }
    }
}
