package zd2;

import wq4.d62;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public l f443846a;

    /* renamed from: b, reason: collision with root package name */
    public final d62 f443847b;

    public j(l playState, d62 adVideoInfo) {
        kotlin.jvm.internal.o.g(playState, "playState");
        kotlin.jvm.internal.o.g(adVideoInfo, "adVideoInfo");
        this.f443846a = playState;
        this.f443847b = adVideoInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f443846a == jVar.f443846a && kotlin.jvm.internal.o.b(this.f443847b, jVar.f443847b);
    }

    public int hashCode() {
        return (this.f443846a.hashCode() * 31) + this.f443847b.hashCode();
    }

    public String toString() {
        return "LivingAdVideoInfo(playState=" + this.f443846a + ", adVideoInfo=" + this.f443847b + ')';
    }
}
