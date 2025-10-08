package y65;

/* loaded from: classes12.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f432643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f432644e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f432645f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f432646g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(int i16, kotlin.jvm.internal.f0 f0Var, long j16, long j17) {
        super(1);
        this.f432643d = i16;
        this.f432644e = f0Var;
        this.f432645f = j16;
        this.f432646g = j17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2.i Canvas = (c2.i) obj;
        kotlin.jvm.internal.o.g(Canvas, "$this$Canvas");
        c2.h.b(Canvas, this.f432643d + 1 == this.f432644e.f292775d ? this.f432645f : this.f432646g, 0.0f, 0L, 0.0f, null, null, 0, 126, null);
        return oh5.f0.f319900a;
    }
}
