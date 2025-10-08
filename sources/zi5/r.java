package zi5;

import java.lang.reflect.Member;

/* loaded from: classes14.dex */
public final /* synthetic */ class r extends kotlin.jvm.internal.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final r f445146d = new r();

    public r() {
        super(1);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "isSynthetic";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return kotlin.jvm.internal.i0.a(Member.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "isSynthetic()Z";
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Member p06 = (Member) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        return Boolean.valueOf(p06.isSynthetic());
    }
}
