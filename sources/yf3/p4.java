package yf3;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class p4 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f435822d;

    public p4(b5 b5Var) {
        this.f435822d = b5Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f435822d.I = true;
    }
}
