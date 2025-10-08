package zi5;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public final class a0 extends f0 implements jj5.k {

    /* renamed from: a, reason: collision with root package name */
    public final Constructor f445106a;

    public a0(Constructor member) {
        kotlin.jvm.internal.o.g(member, "member");
        this.f445106a = member;
    }

    @Override // zi5.f0
    public Member c() {
        return this.f445106a;
    }

    @Override // jj5.w
    public List getTypeParameters() {
        TypeVariable[] typeParameters = this.f445106a.getTypeParameters();
        kotlin.jvm.internal.o.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new l0(typeVariable));
        }
        return arrayList;
    }
}
