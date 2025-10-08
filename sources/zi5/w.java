package zi5;

import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final /* synthetic */ class w extends kotlin.jvm.internal.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final w f445151d = new w();

    public w() {
        super(1);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "<init>";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return kotlin.jvm.internal.i0.a(g0.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Method;)V";
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Method p06 = (Method) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        return new g0(p06);
    }
}
