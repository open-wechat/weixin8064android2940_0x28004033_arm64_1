package zb;

import java.lang.reflect.Field;
import ki5.v;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f443253a;

    public j(Class clazz, String name) {
        o.g(clazz, "clazz");
        o.g(name, "name");
        this.f443253a = oh5.h.a(new i(clazz, name));
    }

    public final Object a(Object thisRef, v property) {
        o.g(thisRef, "thisRef");
        o.g(property, "property");
        return ((Field) ((n) this.f443253a).getValue()).get(thisRef);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(String className, String name) {
        this(Class.forName(className), name);
        o.g(className, "className");
        o.g(name, "name");
    }
}
