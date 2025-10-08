package zh3;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f444925d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f444926e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, long j16) {
        super(0);
        this.f444925d = a0Var;
        this.f444926e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        a0 a0Var = this.f444925d;
        gm0.d0 d0Var = a0Var.f444838t;
        if (d0Var != null) {
            d0Var.n();
        }
        StringBuilder sb6 = new StringBuilder("mix audio used ");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - this.f444926e);
        m2.j(a0Var.f444831m, sb6.toString(), null);
        km0.a aVar = a0Var.f444840v;
        if (aVar != null) {
            aVar.d();
        }
        a0Var.g(false);
        return oh5.f0.f319900a;
    }
}
