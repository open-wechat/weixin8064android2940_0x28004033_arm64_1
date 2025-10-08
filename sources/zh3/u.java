package zh3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f444919d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(a0 a0Var) {
        super(0);
        this.f444919d = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j(this.f444919d.f444831m, "onDecodeEnd, encodeFrameCount:" + this.f444919d.I + ", drawFrameCount:" + this.f444919d.f444818J, null);
        this.f444919d.K = true;
        a0.e(this.f444919d);
        return oh5.f0.f319900a;
    }
}
