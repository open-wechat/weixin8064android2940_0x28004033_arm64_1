package yf5;

import android.view.View;
import com.tencent.xweb.n1;

/* loaded from: classes14.dex */
public class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436248d;

    public i(a1 a1Var) {
        this.f436248d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        n1 n1Var = gg5.t0.f247072c;
        if (n1Var != null) {
            n1Var.b(1749L, 12L, 1L);
        }
        this.f436248d.A(1.5d);
    }
}
