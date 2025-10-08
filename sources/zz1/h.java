package zz1;

/* loaded from: classes5.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public int f448346a;

    /* renamed from: b, reason: collision with root package name */
    public String f448347b;

    /* renamed from: c, reason: collision with root package name */
    public int f448348c;

    /* renamed from: d, reason: collision with root package name */
    public int f448349d;

    public h(int i16, String xmlContent, int i17, int i18) {
        kotlin.jvm.internal.o.g(xmlContent, "xmlContent");
        this.f448346a = i16;
        this.f448347b = xmlContent;
        this.f448348c = i17;
        this.f448349d = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f448346a == hVar.f448346a && kotlin.jvm.internal.o.b(this.f448347b, hVar.f448347b) && this.f448348c == hVar.f448348c && this.f448349d == hVar.f448349d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f448346a) * 31) + this.f448347b.hashCode()) * 31) + Integer.hashCode(this.f448348c)) * 31) + Integer.hashCode(this.f448349d);
    }

    public String toString() {
        return "ErrorInfo(count=" + this.f448346a + ", xmlContent=" + this.f448347b + ", errorType=" + this.f448348c + ", errorCode=" + this.f448349d + ')';
    }
}
