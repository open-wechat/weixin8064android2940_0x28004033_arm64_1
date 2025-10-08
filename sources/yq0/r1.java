package yq0;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class r1 {

    /* renamed from: g, reason: collision with root package name */
    public static final r1 f438611g;

    /* renamed from: a, reason: collision with root package name */
    public final String f438612a;

    /* renamed from: b, reason: collision with root package name */
    public final String f438613b;

    /* renamed from: c, reason: collision with root package name */
    public final String f438614c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f438615d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f438616e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f438617f;

    static {
        String strJ = com.tencent.mm.sdk.platformtools.a3.j(R.string.n1f);
        kotlin.jvm.internal.o.f(strJ, "getString(...)");
        f438611g = new r1("", strJ, "", false, false, true, 24, null);
    }

    public r1(String id6, String name, String thumbnailURL, boolean z16, boolean z17, boolean z18, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 8) != 0 ? false : z16;
        z17 = (i16 & 16) != 0 ? false : z17;
        z18 = (i16 & 32) != 0 ? false : z18;
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(thumbnailURL, "thumbnailURL");
        this.f438612a = id6;
        this.f438613b = name;
        this.f438614c = thumbnailURL;
        this.f438615d = z16;
        this.f438616e = z17;
        this.f438617f = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        return kotlin.jvm.internal.o.b(this.f438612a, r1Var.f438612a) && kotlin.jvm.internal.o.b(this.f438613b, r1Var.f438613b) && kotlin.jvm.internal.o.b(this.f438614c, r1Var.f438614c) && this.f438615d == r1Var.f438615d && this.f438616e == r1Var.f438616e && this.f438617f == r1Var.f438617f;
    }

    public int hashCode() {
        return (((((((((this.f438612a.hashCode() * 31) + this.f438613b.hashCode()) * 31) + this.f438614c.hashCode()) * 31) + Boolean.hashCode(this.f438615d)) * 31) + Boolean.hashCode(this.f438616e)) * 31) + Boolean.hashCode(this.f438617f);
    }

    public String toString() {
        return "FaceEffectGroup(id=" + this.f438612a + ", name=" + this.f438613b + ", thumbnailURL=" + this.f438614c + ", isSelected=" + this.f438615d + ", isLoading=" + this.f438616e + ", isLoaded=" + this.f438617f + ')';
    }
}
