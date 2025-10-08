package yf3;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class f5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h5 f435538d;

    public f5(h5 h5Var) {
        this.f435538d = h5Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f435538d.f435612n = true;
    }
}
