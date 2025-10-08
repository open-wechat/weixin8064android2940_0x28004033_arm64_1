package yq0;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class i2 {

    /* renamed from: f, reason: collision with root package name */
    public static final i2 f438532f;

    /* renamed from: a, reason: collision with root package name */
    public final String f438533a;

    /* renamed from: b, reason: collision with root package name */
    public final String f438534b;

    /* renamed from: c, reason: collision with root package name */
    public final String f438535c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f438536d;

    /* renamed from: e, reason: collision with root package name */
    public float f438537e;

    static {
        String strJ = com.tencent.mm.sdk.platformtools.a3.j(R.string.n1f);
        kotlin.jvm.internal.o.f(strJ, "getString(...)");
        f438532f = new i2("", strJ, "", false, 0.0f, 24, null);
    }

    public i2(String id6, String name, String thumbnailURL, boolean z16, float f16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 8) != 0 ? false : z16;
        f16 = (i16 & 16) != 0 ? 0.0f : f16;
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(thumbnailURL, "thumbnailURL");
        this.f438533a = id6;
        this.f438534b = name;
        this.f438535c = thumbnailURL;
        this.f438536d = z16;
        this.f438537e = f16;
    }

    public final boolean a() {
        return this == f438532f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return kotlin.jvm.internal.o.b(this.f438533a, i2Var.f438533a) && kotlin.jvm.internal.o.b(this.f438534b, i2Var.f438534b) && kotlin.jvm.internal.o.b(this.f438535c, i2Var.f438535c) && this.f438536d == i2Var.f438536d && Float.compare(this.f438537e, i2Var.f438537e) == 0;
    }

    public int hashCode() {
        return (((((((this.f438533a.hashCode() * 31) + this.f438534b.hashCode()) * 31) + this.f438535c.hashCode()) * 31) + Boolean.hashCode(this.f438536d)) * 31) + Float.hashCode(this.f438537e);
    }

    public String toString() {
        return "FilterItem(id=" + this.f438533a + ", name=" + this.f438534b + ", thumbnailURL=" + this.f438535c + ", isSelected=" + this.f438536d + ", intensity=" + this.f438537e + ')';
    }
}
