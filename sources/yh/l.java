package yh;

import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import nh.d1;
import nh.w0;
import yg.c1;
import yg.c4;
import yg.k2;
import yg.n3;
import yg.t1;
import yg.t3;
import yg.w1;

/* loaded from: classes11.dex */
public class l extends d1 {
    public l(k kVar, xg.f0 f0Var, String str) {
        super(f0Var, str);
    }

    @Override // nh.d1
    public void a() {
        b(false, false);
        c();
        c1 c1Var = this.f311236a;
        c1Var.F(yg.k.class);
        c1Var.F(t3.class);
        c1Var.F(yg.z.class);
        c1Var.F(c4.class);
        c1Var.F(k2.class);
        c1 c1Var2 = this.f311236a;
        c1Var2.F(yg.v.class);
        c1Var2.F(w1.class);
        c1Var2.F(t1.class);
        c1Var2.F(n3.class);
        c1Var2.F(nh.j.class);
        c1 c1Var3 = this.f311236a;
        if (c1Var3 instanceof w0) {
            w0 w0Var = (w0) c1Var3;
            synchronized (w0Var.f311422x) {
                w0Var.f311420v = new ArrayList();
            }
        }
        if (a3.q()) {
            e();
        }
        d();
        h(nh.d.c());
    }
}
