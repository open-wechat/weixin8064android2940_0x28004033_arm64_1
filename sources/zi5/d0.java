package zi5;

import java.lang.reflect.Field;
import java.lang.reflect.Member;

/* loaded from: classes14.dex */
public final class d0 extends f0 implements jj5.n {

    /* renamed from: a, reason: collision with root package name */
    public final Field f445114a;

    public d0(Field member) {
        kotlin.jvm.internal.o.g(member, "member");
        this.f445114a = member;
    }

    @Override // zi5.f0
    public Member c() {
        return this.f445114a;
    }
}
