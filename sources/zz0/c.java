package zz0;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final b f448312a;

    /* renamed from: b, reason: collision with root package name */
    public final int f448313b;

    /* renamed from: c, reason: collision with root package name */
    public final String f448314c;

    /* renamed from: d, reason: collision with root package name */
    public final String f448315d;

    /* renamed from: e, reason: collision with root package name */
    public final String f448316e;

    public c(b type, int i16, String customInfo, String ticket, String policyList) {
        o.g(type, "type");
        o.g(customInfo, "customInfo");
        o.g(ticket, "ticket");
        o.g(policyList, "policyList");
        this.f448312a = type;
        this.f448313b = i16;
        this.f448314c = customInfo;
        this.f448315d = ticket;
        this.f448316e = policyList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f448312a == cVar.f448312a && this.f448313b == cVar.f448313b && o.b(this.f448314c, cVar.f448314c) && o.b(this.f448315d, cVar.f448315d) && o.b(this.f448316e, cVar.f448316e);
    }

    public int hashCode() {
        return (((((((this.f448312a.hashCode() * 31) + Integer.hashCode(this.f448313b)) * 31) + this.f448314c.hashCode()) * 31) + this.f448315d.hashCode()) * 31) + this.f448316e.hashCode();
    }

    public String toString() {
        return "AccountPolicyAgreeEventObj(type=" + this.f448312a + ", isAgree=" + this.f448313b + ", customInfo=" + this.f448314c + ", ticket=" + this.f448315d + ", policyList=" + this.f448316e + ')';
    }
}
