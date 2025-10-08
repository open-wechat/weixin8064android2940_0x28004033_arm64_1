package yf3;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class zf implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ ox0.h0 f436155d;

    public zf(bg bgVar, ox0.h0 h0Var) {
        this.f436155d = h0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().d(this.f436155d);
    }
}
