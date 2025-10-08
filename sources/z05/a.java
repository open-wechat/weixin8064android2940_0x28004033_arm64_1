package z05;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f440990a;

    /* renamed from: b, reason: collision with root package name */
    public final int f440991b;

    /* renamed from: c, reason: collision with root package name */
    public final int f440992c;

    /* renamed from: d, reason: collision with root package name */
    public final int f440993d;

    /* renamed from: e, reason: collision with root package name */
    public final int f440994e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f440995f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f440996g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f440997h;

    public a(CharSequence source, int i16, int i17, int i18, int i19, boolean z16, boolean z17, boolean z18, int i26, i iVar) {
        i19 = (i26 & 16) != 0 ? 300 : i19;
        z16 = (i26 & 32) != 0 ? true : z16;
        z17 = (i26 & 64) != 0 ? false : z17;
        z18 = (i26 & 128) != 0 ? true : z18;
        o.g(source, "source");
        this.f440990a = source;
        this.f440991b = i16;
        this.f440992c = i17;
        this.f440993d = i18;
        this.f440994e = i19;
        this.f440995f = z16;
        this.f440996g = z17;
        this.f440997h = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f440990a, aVar.f440990a) && this.f440991b == aVar.f440991b && this.f440992c == aVar.f440992c && this.f440993d == aVar.f440993d && this.f440994e == aVar.f440994e && this.f440995f == aVar.f440995f && this.f440996g == aVar.f440996g && this.f440997h == aVar.f440997h;
    }

    public int hashCode() {
        return (((((((((((((this.f440990a.hashCode() * 31) + Integer.hashCode(this.f440991b)) * 31) + Integer.hashCode(this.f440992c)) * 31) + Integer.hashCode(this.f440993d)) * 31) + Integer.hashCode(this.f440994e)) * 31) + Boolean.hashCode(this.f440995f)) * 31) + Boolean.hashCode(this.f440996g)) * 31) + Boolean.hashCode(this.f440997h);
    }

    public String toString() {
        return "EmojiProcessRequest(source=" + ((Object) this.f440990a) + ", start=" + this.f440991b + ", end=" + this.f440992c + ", processEmojiType=" + this.f440993d + ", maxSysNum=" + this.f440994e + ", needGetResultSpan=" + this.f440995f + ", needClearExistEmojiSpan=" + this.f440996g + ", withSoftBank=" + this.f440997h + ')';
    }
}
