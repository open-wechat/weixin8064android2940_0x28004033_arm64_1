package zi5;

import java.lang.reflect.Member;

/* loaded from: classes14.dex */
public final class f {

    /* renamed from: a */
    public static final f f445118a = new f();

    /* renamed from: b */
    public static e f445119b;

    public final e a(Member member) throws NoSuchMethodException, SecurityException {
        kotlin.jvm.internal.o.g(member, "member");
        Class<?> cls = member.getClass();
        try {
            return new e(cls.getMethod("getParameters", new Class[0]), i.d(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return new e(null, null);
        }
    }
}
