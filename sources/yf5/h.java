package yf5;

import android.view.View;
import com.tencent.xweb.n1;

/* loaded from: classes14.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436243d;

    public h(a1 a1Var) {
        this.f436243d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        n1 n1Var = gg5.t0.f247072c;
        if (n1Var != null) {
            n1Var.b(1749L, 11L, 1L);
        }
        this.f436243d.A(1.0d);
    }
}
