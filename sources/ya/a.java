package ya;

import com.google.gson.internal.e;
import java.lang.reflect.Type;

/* loaded from: classes11.dex */
public class a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Class f433343a;

    /* renamed from: b, reason: collision with root package name */
    public final Type f433344b;

    /* renamed from: c, reason: collision with root package name */
    public final int f433345c;

    public a(Type type) {
        type.getClass();
        Type typeA = e.a(type);
        this.f433344b = typeA;
        this.f433343a = e.e(typeA);
        this.f433345c = typeA.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (e.c(this.f433344b, ((a) obj).f433344b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f433345c;
    }

    public final String toString() {
        return e.h(this.f433344b);
    }
}
