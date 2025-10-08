package yo;

import kotlinx.coroutines.p1;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f437993d;

    /* renamed from: e */
    public final /* synthetic */ boolean f437994e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar, boolean z16) {
        super(0);
        this.f437993d = nVar;
        this.f437994e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f437993d;
        int i16 = nVar.f438011c + 1;
        nVar.f438011c = i16;
        boolean z16 = this.f437994e;
        if (i16 == 2 || !z16) {
            int i17 = nVar.f438012d + 2;
            nVar.f438012d = i17;
            nVar.f438011c = 0;
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), p1.f293216c, null, new j(nVar, i17, !z16, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
