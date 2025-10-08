package zi5;

import java.lang.reflect.Field;

/* loaded from: classes14.dex */
public final /* synthetic */ class s extends kotlin.jvm.internal.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final s f445147d = new s();

    public s() {
        super(1);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "<init>";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return kotlin.jvm.internal.i0.a(d0.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Field;)V";
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Field p06 = (Field) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        return new d0(p06);
    }
}
