package zu4;

import com.tencent.mm.sdk.platformtools.r4;
import nt0.kc;
import ph5.v;
import ph5.z;

/* loaded from: classes7.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public static final k f447594d = new k();

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = n.f447596a;
        ((r4) ((oh5.n) n.f447598c).getValue()).putLong("time", kc.c());
        String[] strArrB = mVar.b().b();
        kotlin.jvm.internal.o.d(strArrB);
        if (strArrB.length > 1) {
            v.z(strArrB, new j());
        }
        z.F(strArrB, n.f447599d);
        mVar.b().S(strArrB);
    }
}
