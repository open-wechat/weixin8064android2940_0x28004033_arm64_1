package zd2;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f443947a;

    /* renamed from: b, reason: collision with root package name */
    public final List f443948b;

    /* renamed from: c, reason: collision with root package name */
    public String f443949c;

    /* renamed from: d, reason: collision with root package name */
    public int f443950d;

    /* renamed from: e, reason: collision with root package name */
    public int f443951e;

    public n0(boolean z16, List cheerIconInfos, String str, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        z16 = (i18 & 1) != 0 ? false : z16;
        if ((i18 & 2) != 0) {
            cheerIconInfos = Collections.synchronizedList(new LinkedList());
            kotlin.jvm.internal.o.f(cheerIconInfos, "synchronizedList(...)");
        }
        str = (i18 & 4) != 0 ? null : str;
        i16 = (i18 & 8) != 0 ? 0 : i16;
        i17 = (i18 & 16) != 0 ? 0 : i17;
        kotlin.jvm.internal.o.g(cheerIconInfos, "cheerIconInfos");
        this.f443947a = z16;
        this.f443948b = cheerIconInfos;
        this.f443949c = str;
        this.f443950d = i16;
        this.f443951e = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.f443947a == n0Var.f443947a && kotlin.jvm.internal.o.b(this.f443948b, n0Var.f443948b) && kotlin.jvm.internal.o.b(this.f443949c, n0Var.f443949c) && this.f443950d == n0Var.f443950d && this.f443951e == n0Var.f443951e;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.f443947a) * 31) + this.f443948b.hashCode()) * 31;
        String str = this.f443949c;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f443950d)) * 31) + Integer.hashCode(this.f443951e);
    }

    public String toString() {
        return "CheerInfo(hasChanged=" + this.f443947a + ", cheerIconInfos=" + this.f443948b + ", cheerIconUrl=" + this.f443949c + ", enable=" + this.f443950d + ", cheerType=" + this.f443951e + ')';
    }
}
