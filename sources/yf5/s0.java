package yf5;

import android.view.View;
import com.tencent.xweb.n1;

/* loaded from: classes14.dex */
public class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436264d;

    public s0(a1 a1Var) {
        this.f436264d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        n1 n1Var = gg5.t0.f247072c;
        if (n1Var != null) {
            n1Var.b(1749L, 8L, 1L);
        }
        a1 a1Var = this.f436264d;
        a1Var.getClass();
        a1Var.w(new x(a1Var));
        a1Var.w(new a0(a1Var));
    }
}
