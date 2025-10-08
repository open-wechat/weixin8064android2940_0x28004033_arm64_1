package zd2;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f443946d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(w wVar) {
        super(2);
        this.f443946d = wVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).longValue();
        long jLongValue = ((Number) obj2).longValue();
        h hVar = this.f443946d.f444285p;
        if (hVar != null) {
            hVar.setVideoTotalTime(jLongValue);
        }
        return oh5.f0.f319900a;
    }
}
