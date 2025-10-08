package zo1;

import kotlin.jvm.internal.o;
import xo1.g;
import yo1.e;

/* loaded from: classes13.dex */
public final class b extends po1.a {

    /* renamed from: a, reason: collision with root package name */
    public final yo1.a f446503a;

    /* renamed from: b, reason: collision with root package name */
    public final g f446504b;

    /* renamed from: c, reason: collision with root package name */
    public final e f446505c;

    public b(yo1.a data, g renderInfo, e yuvTextureGroupWrapper) {
        o.g(data, "data");
        o.g(renderInfo, "renderInfo");
        o.g(yuvTextureGroupWrapper, "yuvTextureGroupWrapper");
        this.f446503a = data;
        this.f446504b = renderInfo;
        this.f446505c = yuvTextureGroupWrapper;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f446503a, bVar.f446503a) && o.b(this.f446504b, bVar.f446504b) && o.b(this.f446505c, bVar.f446505c);
    }

    public int hashCode() {
        return (((this.f446503a.hashCode() * 31) + this.f446504b.hashCode()) * 31) + this.f446505c.hashCode();
    }

    public String toString() {
        return "GLUploadMTRTaskInput(data=" + this.f446503a + ", renderInfo=" + this.f446504b + ", yuvTextureGroupWrapper=" + this.f446505c + ')';
    }
}
