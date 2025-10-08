package zq1;

import ym5.l;

/* loaded from: classes14.dex */
public class e {

    /* renamed from: a */
    public int f446974a;

    /* renamed from: b */
    public String f446975b;

    /* renamed from: c */
    public String f446976c;

    public e(f fVar) {
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof e)) {
            e eVar = (e) obj;
            if (this.f446974a == eVar.hashCode() && l.c(this.f446975b, eVar.f446975b)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "SyncSessionPage{pageId=" + this.f446975b + ", sourceViewId='" + this.f446976c + "'}";
    }
}
