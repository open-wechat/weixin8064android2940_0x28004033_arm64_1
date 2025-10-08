package zh3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a0 f444923d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(a0 a0Var) {
        super(0);
        this.f444923d = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        a0 a0Var = this.f444923d;
        m2.j(a0Var.f444831m, "onEncodeEnd: " + a0Var.I, null);
        jm0.b bVar = a0Var.f444836r;
        if (bVar != null) {
            bVar.e();
        }
        a0Var.g(true);
        return oh5.f0.f319900a;
    }
}
