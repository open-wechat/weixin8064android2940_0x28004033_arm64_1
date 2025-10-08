package zd2;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f444063d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(w wVar) {
        super(2);
        this.f444063d = wVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).longValue();
        long jLongValue = ((Number) obj2).longValue();
        h hVar = this.f444063d.f444285p;
        if (hVar != null) {
            hVar.setVideoTotalTime(jLongValue);
        }
        return oh5.f0.f319900a;
    }
}
