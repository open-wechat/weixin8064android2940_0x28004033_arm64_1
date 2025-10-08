package yh4;

import java.util.List;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f436957a;

    /* renamed from: b, reason: collision with root package name */
    public final int f436958b;

    public a(String str, int i16) {
        this.f436957a = str;
        this.f436958b = i16;
    }

    public abstract void a(List list);

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = aVar.f436957a;
        String str2 = this.f436957a;
        return aVar.f436958b == this.f436958b && (str2 == str || (str2 != null && str2.equalsIgnoreCase(str)));
    }

    public int hashCode() {
        return super.hashCode();
    }
}
