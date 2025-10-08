package yf3;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes7.dex */
public class p9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s9 f435827d;

    public p9(s9 s9Var) {
        this.f435827d = s9Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        s9 s9Var = this.f435827d;
        s9Var.o();
        Intent intent = new Intent();
        intent.putExtra("Intro_Switch", true).addFlags(67108864);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.r(intent, s9Var.f435937g.f186180d);
    }
}
