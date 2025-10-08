package yg;

import java.util.Objects;

/* loaded from: classes11.dex */
public abstract class s2 extends z2 {

    /* renamed from: b, reason: collision with root package name */
    public static final s2 f436495b = new r2(null);

    /* renamed from: a, reason: collision with root package name */
    public final Object f436496a;

    public s2(Object obj) {
        this.f436496a = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return String.valueOf(this.f436496a).equals(String.valueOf(((s2) obj).f436496a));
    }

    public int hashCode() {
        return Objects.hash(this.f436496a);
    }

    public String toString() {
        return String.valueOf(this.f436496a);
    }
}
