package y94;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r1;

/* loaded from: classes10.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f433263d;

    public a1(b1 b1Var) {
        this.f433263d = b1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r1 r1Var = new r1(a3.f181960a);
        r1Var.g(this.f433263d.f433267f.f421631g.B().getString(R.string.k1f));
        r1Var.a(true);
        r1Var.m(R.string.l_e);
        r1Var.l(new z0(this));
        r1Var.e(new y0(this));
        r1Var.o();
    }
}
