package yq0;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class b3 {

    /* renamed from: g, reason: collision with root package name */
    public static final b3 f438475g;

    /* renamed from: a, reason: collision with root package name */
    public final String f438476a;

    /* renamed from: b, reason: collision with root package name */
    public final String f438477b;

    /* renamed from: c, reason: collision with root package name */
    public final String f438478c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f438479d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f438480e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f438481f;

    static {
        String strJ = com.tencent.mm.sdk.platformtools.a3.j(R.string.n1f);
        kotlin.jvm.internal.o.f(strJ, "getString(...)");
        f438475g = new b3("", strJ, "", false, false, true, 24, null);
    }

    public b3(String id6, String name, String thumbnailURL, boolean z16, boolean z17, boolean z18, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 8) != 0 ? false : z16;
        z17 = (i16 & 16) != 0 ? false : z17;
        z18 = (i16 & 32) != 0 ? false : z18;
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(thumbnailURL, "thumbnailURL");
        this.f438476a = id6;
        this.f438477b = name;
        this.f438478c = thumbnailURL;
        this.f438479d = z16;
        this.f438480e = z17;
        this.f438481f = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3)) {
            return false;
        }
        b3 b3Var = (b3) obj;
        return kotlin.jvm.internal.o.b(this.f438476a, b3Var.f438476a) && kotlin.jvm.internal.o.b(this.f438477b, b3Var.f438477b) && kotlin.jvm.internal.o.b(this.f438478c, b3Var.f438478c) && this.f438479d == b3Var.f438479d && this.f438480e == b3Var.f438480e && this.f438481f == b3Var.f438481f;
    }

    public int hashCode() {
        return (((((((((this.f438476a.hashCode() * 31) + this.f438477b.hashCode()) * 31) + this.f438478c.hashCode()) * 31) + Boolean.hashCode(this.f438479d)) * 31) + Boolean.hashCode(this.f438480e)) * 31) + Boolean.hashCode(this.f438481f);
    }

    public String toString() {
        return "MakeupGroup(id=" + this.f438476a + ", name=" + this.f438477b + ", thumbnailURL=" + this.f438478c + ", isSelected=" + this.f438479d + ", isLoading=" + this.f438480e + ", isLoaded=" + this.f438481f + ')';
    }
}
