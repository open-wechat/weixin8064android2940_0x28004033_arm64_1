package yt4;

/* loaded from: classes8.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f439649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f439650e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f439651f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object[] f439652g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, String str2, Object obj, Object[] objArr) {
        super(1);
        this.f439649d = str;
        this.f439650e = str2;
        this.f439651f = obj;
        this.f439652g = objArr;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws NoSuchMethodException, SecurityException {
        if (((Boolean) obj).booleanValue()) {
            p pVar = p.f439667a;
            String innerClassName = this.f439649d;
            kotlin.jvm.internal.o.f(innerClassName, "$innerClassName");
            String methodName = this.f439650e;
            kotlin.jvm.internal.o.f(methodName, "$methodName");
            Object obj2 = this.f439651f;
            Object[] args = this.f439652g;
            kotlin.jvm.internal.o.f(args, "$args");
            pVar.a(innerClassName, methodName, obj2, args, Boolean.TRUE);
        }
        return oh5.f0.f319900a;
    }
}
