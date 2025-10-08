package zt4;

import kotlin.jvm.internal.o;
import yt4.g0;

/* loaded from: classes8.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f447407a;

    /* renamed from: b, reason: collision with root package name */
    public final String f447408b;

    /* renamed from: c, reason: collision with root package name */
    public final String f447409c;

    /* renamed from: d, reason: collision with root package name */
    public final String f447410d;

    /* renamed from: e, reason: collision with root package name */
    public final long f447411e;

    /* renamed from: f, reason: collision with root package name */
    public String f447412f;

    /* renamed from: g, reason: collision with root package name */
    public g0 f447413g;

    public c(String action, String pageName, String pageRef, String process, long j16) {
        o.g(action, "action");
        o.g(pageName, "pageName");
        o.g(pageRef, "pageRef");
        o.g(process, "process");
        this.f447407a = action;
        this.f447408b = pageName;
        this.f447409c = pageRef;
        this.f447410d = process;
        this.f447411e = j16;
        this.f447412f = "";
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof c)) {
            c cVar = (c) obj;
            if (o.b(this.f447408b, cVar.f447408b) && o.b(this.f447410d, cVar.f447410d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((((((this.f447407a.hashCode() * 31) + this.f447408b.hashCode()) * 31) + this.f447409c.hashCode()) * 31) + this.f447410d.hashCode()) * 31) + Long.hashCode(this.f447411e);
    }

    public String toString() {
        return "page:" + this.f447408b + ", action:" + this.f447407a + ", process:" + this.f447410d + ", time:" + this.f447411e;
    }
}
