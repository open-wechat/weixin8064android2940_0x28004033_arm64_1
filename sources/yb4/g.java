package yb4;

/* loaded from: classes7.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ui3.z f433638d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ui3.z zVar) {
        super(1);
        this.f433638d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ui3.z zVar = this.f433638d;
        if (zBooleanValue) {
            ui3.z.p(zVar, ui3.y.f373233p1, null, 2, null);
            ui3.z.p(zVar, ui3.y.f373240r2, null, 2, null);
        } else {
            ui3.z.p(zVar, ui3.y.f373236q1, null, 2, null);
            ui3.z.p(zVar, ui3.y.f373243s2, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
