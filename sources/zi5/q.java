package zi5;

import java.lang.reflect.Constructor;

/* loaded from: classes14.dex */
public final /* synthetic */ class q extends kotlin.jvm.internal.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final q f445145d = new q();

    public q() {
        super(1);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "<init>";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return kotlin.jvm.internal.i0.a(a0.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Constructor;)V";
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Constructor p06 = (Constructor) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        return new a0(p06);
    }
}
