package yf3;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class o6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s6 f435790d;

    public o6(s6 s6Var) {
        this.f435790d = s6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        s6 s6Var = this.f435790d;
        s6Var.a(s6Var.f435932d, false);
    }
}
