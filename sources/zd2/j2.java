package zd2;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class j2 implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final String f443854d;

    /* renamed from: e, reason: collision with root package name */
    public final String f443855e;

    public j2(String giftId, String wishId) {
        kotlin.jvm.internal.o.g(giftId, "giftId");
        kotlin.jvm.internal.o.g(wishId, "wishId");
        this.f443854d = giftId;
        this.f443855e = wishId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) obj;
        return kotlin.jvm.internal.o.b(this.f443854d, j2Var.f443854d) && kotlin.jvm.internal.o.b(this.f443855e, j2Var.f443855e);
    }

    public int hashCode() {
        return (this.f443854d.hashCode() * 31) + this.f443855e.hashCode();
    }

    public String toString() {
        return "SendGiftData(giftId=" + this.f443854d + ", wishId=" + this.f443855e + ')';
    }
}
