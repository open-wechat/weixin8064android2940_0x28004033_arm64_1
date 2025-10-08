package yd2;

import java.util.ArrayList;
import wq4.yl;

/* loaded from: classes3.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f434920a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f434921b;

    /* renamed from: c, reason: collision with root package name */
    public long f434922c;

    /* renamed from: d, reason: collision with root package name */
    public final yl f434923d;

    /* renamed from: e, reason: collision with root package name */
    public final String f434924e;

    public j0(String boxId, ArrayList dataList, long j16, yl bindBoxContext, String str) {
        kotlin.jvm.internal.o.g(boxId, "boxId");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        kotlin.jvm.internal.o.g(bindBoxContext, "bindBoxContext");
        this.f434920a = boxId;
        this.f434921b = dataList;
        this.f434922c = j16;
        this.f434923d = bindBoxContext;
        this.f434924e = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return kotlin.jvm.internal.o.b(this.f434920a, j0Var.f434920a) && kotlin.jvm.internal.o.b(this.f434921b, j0Var.f434921b) && this.f434922c == j0Var.f434922c && kotlin.jvm.internal.o.b(this.f434923d, j0Var.f434923d) && kotlin.jvm.internal.o.b(this.f434924e, j0Var.f434924e);
    }

    public int hashCode() {
        int iHashCode = ((((((this.f434920a.hashCode() * 31) + this.f434921b.hashCode()) * 31) + Long.hashCode(this.f434922c)) * 31) + this.f434923d.hashCode()) * 31;
        String str = this.f434924e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BoxMsgInfo(boxId=" + this.f434920a + ", dataList=" + this.f434921b + ", lastEnterTimeStamp=" + this.f434922c + ", bindBoxContext=" + this.f434923d + ", boxName=" + this.f434924e + ')';
    }
}
