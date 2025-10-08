package zo0;

/* loaded from: classes12.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f446479d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(t tVar) {
        super(1);
        this.f446479d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        this.f446479d.getContentContainer().setTranslationY(-(r0.getPanelTransparentHeight() * fFloatValue));
        return oh5.f0.f319900a;
    }
}
