package yt4;

/* loaded from: classes8.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f439583d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(m0 m0Var) {
        super(1);
        this.f439583d = m0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f439583d.a(((Boolean) obj).booleanValue() ? i0.GRANTED : i0.BUSINESS_REFUSE);
        return oh5.f0.f319900a;
    }
}
