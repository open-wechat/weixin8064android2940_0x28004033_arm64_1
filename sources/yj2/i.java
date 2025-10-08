package yj2;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f437321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f437322e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m mVar, float f16) {
        super(0);
        this.f437321d = mVar;
        this.f437322e = f16;
    }

    @Override // di5.a
    public Object invoke() {
        m mVar = this.f437321d;
        o oVar = mVar.f437342f;
        if (oVar != null) {
            oVar.e(this.f437322e, mVar.f437340d.getResources().getConfiguration().orientation == 2);
        }
        return oh5.f0.f319900a;
    }
}
