package yd0;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f434826a;

    /* renamed from: b, reason: collision with root package name */
    public final String f434827b;

    /* renamed from: c, reason: collision with root package name */
    public final String f434828c;

    public a(int i16, String name, String fileName) {
        o.g(name, "name");
        o.g(fileName, "fileName");
        this.f434826a = i16;
        this.f434827b = name;
        this.f434828c = fileName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f434826a == aVar.f434826a && o.b(this.f434827b, aVar.f434827b) && o.b(this.f434828c, aVar.f434828c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f434826a) * 31) + this.f434827b.hashCode()) * 31) + this.f434828c.hashCode();
    }

    public String toString() {
        return "FilterInfo(type=" + this.f434826a + ", name=" + this.f434827b + ", fileName=" + this.f434828c + ')';
    }
}
