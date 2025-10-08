package yj2;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f437313d;

    /* renamed from: e */
    public final /* synthetic */ int f437314e;

    /* renamed from: f */
    public final /* synthetic */ int f437315f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, int i16, int i17) {
        super(0);
        this.f437313d = mVar;
        this.f437314e = i16;
        this.f437315f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f437313d.f437342f;
        if (oVar != null) {
            oVar.f(this.f437314e * 1000, this.f437315f * 1000);
        }
        return oh5.f0.f319900a;
    }
}
