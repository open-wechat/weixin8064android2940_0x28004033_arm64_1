package ys0;

import java.util.List;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final long f439103a;

    /* renamed from: b, reason: collision with root package name */
    public final List f439104b;

    public e(long j16, List dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f439103a = j16;
        this.f439104b = dataList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f439103a == eVar.f439103a && kotlin.jvm.internal.o.b(this.f439104b, eVar.f439104b);
    }

    public int hashCode() {
        return (Long.hashCode(this.f439103a) * 31) + this.f439104b.hashCode();
    }

    public String toString() {
        return "CachedTemplateListInfo(expireTime=" + this.f439103a + ", dataList=" + this.f439104b + ')';
    }
}
