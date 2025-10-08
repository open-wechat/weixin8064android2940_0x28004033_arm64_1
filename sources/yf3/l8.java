package yf3;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class l8 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a9 f435722d;

    public l8(a9 a9Var) {
        this.f435722d = a9Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f435722d.f435373d = true;
    }
}
