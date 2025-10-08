package yf3;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class re implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ ox0.h0 f435910d;

    public re(te teVar, ox0.h0 h0Var) {
        this.f435910d = h0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().d(this.f435910d);
    }
}
