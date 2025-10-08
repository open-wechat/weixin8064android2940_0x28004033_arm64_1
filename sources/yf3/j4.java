package yf3;

import android.content.Intent;

/* loaded from: classes7.dex */
public class j4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f435658d;

    public j4(b5 b5Var) {
        this.f435658d = b5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b5 b5Var = this.f435658d;
        b5Var.r(4, null);
        if (b5Var.f435395d.getIntent().getIntExtra("Kdel_from", -1) == 1) {
            Intent intent = new Intent();
            intent.addFlags(67108864);
            ((eq3.b0) ((k90.j) bv4.n0.c(k90.j.class))).aa(b5Var.f435395d, intent, false);
        }
    }
}
