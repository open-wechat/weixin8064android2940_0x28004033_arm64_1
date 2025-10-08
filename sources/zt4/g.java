package zt4;

import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f447417a;

    /* renamed from: b, reason: collision with root package name */
    public final int f447418b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f447419c;

    /* renamed from: d, reason: collision with root package name */
    public final List f447420d;

    public g(int i16, int i17, boolean z16, List list, int i18, kotlin.jvm.internal.i iVar) {
        z16 = (i18 & 4) != 0 ? true : z16;
        list = (i18 & 8) != 0 ? null : list;
        this.f447417a = i16;
        this.f447418b = i17;
        this.f447419c = z16;
        this.f447420d = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f447417a == gVar.f447417a && this.f447418b == gVar.f447418b && this.f447419c == gVar.f447419c && o.b(this.f447420d, gVar.f447420d);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f447417a) * 31) + Integer.hashCode(this.f447418b)) * 31) + Boolean.hashCode(this.f447419c)) * 31;
        List list = this.f447420d;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "BusinessConfigItem(descPrefix=" + this.f447417a + ", descSuffix=" + this.f447418b + ", needCheckSwitch=" + this.f447419c + ", noNeedDialogPageList=" + this.f447420d + ')';
    }
}
