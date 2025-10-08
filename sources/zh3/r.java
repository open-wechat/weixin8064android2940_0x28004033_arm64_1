package zh3;

/* loaded from: classes13.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f444914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f444915e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(di5.p pVar, di5.a aVar) {
        super(1);
        this.f444914d = pVar;
        this.f444915e = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jm0.b $receiver = (jm0.b) obj;
        kotlin.jvm.internal.o.g($receiver, "$this$$receiver");
        $receiver.f280957c = this.f444914d;
        $receiver.f280958d = this.f444915e;
        $receiver.f280960f = true;
        return oh5.f0.f319900a;
    }
}
