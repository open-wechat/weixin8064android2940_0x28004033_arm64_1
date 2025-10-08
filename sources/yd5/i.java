package yd5;

import android.os.Looper;
import java.util.Objects;
import rd5.o;

/* loaded from: classes11.dex */
public class i extends g {
    @Override // yd5.g
    public a d() {
        for (g gVar = this; gVar != null; gVar = gVar.f435032e) {
        }
        return null;
    }

    @Override // yd5.g
    public j e() {
        j jVar = this.f435029b;
        if (jVar != null) {
            return jVar;
        }
        if (ee5.b.d() == null && Looper.myLooper() == null) {
            throw new RuntimeException(String.format("fail to create DefaultScheduler. Current thread[%s-%s] without a Looper or Serial.", Thread.currentThread().getName(), Long.valueOf(Thread.currentThread().getId())));
        }
        return new h(this);
    }

    @Override // yd5.g
    public g f(a aVar) {
        Objects.requireNonNull(aVar);
        i iVar = new i();
        iVar.f435029b = e();
        iVar.f435031d = this;
        this.f435032e = iVar;
        this.f435030c = aVar;
        return iVar;
    }

    @Override // yd5.g
    public Object g() {
        if (this.f435028a == null) {
            ee5.b bVarD = ee5.b.d();
            String strC = bVarD == null ? ee5.b.c(Looper.myLooper()) : bVarD.f220770a;
            for (g gVar = this; gVar.f435031d != null; gVar = gVar.f435031d) {
                if (gVar.f435029b.getTag().equals(strC)) {
                    throw new RuntimeException("this pipeline will happen dead lock in future. please to check it. serialTag=" + strC);
                }
            }
        }
        h();
        return super.g();
    }

    public void h() {
        if (!this.f435035h.compareAndSet(false, true)) {
            o.f344523c.w("Pipeline", "this pipeline has begin.", new Object[0]);
            return;
        }
        g gVar = this;
        while (gVar.f435031d != null) {
            gVar = gVar.f435031d;
        }
        gVar.c(gVar.f435030c);
    }
}
