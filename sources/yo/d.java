package yo;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f437952a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f437953b;

    public d(String header, ArrayList imageDataList) {
        kotlin.jvm.internal.o.g(header, "header");
        kotlin.jvm.internal.o.g(imageDataList, "imageDataList");
        this.f437952a = header;
        this.f437953b = imageDataList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f437952a, dVar.f437952a) && kotlin.jvm.internal.o.b(this.f437953b, dVar.f437953b);
    }

    public int hashCode() {
        return (this.f437952a.hashCode() * 31) + this.f437953b.hashCode();
    }

    public String toString() {
        return "ImageDataListItem(header=" + this.f437952a + ", imageDataList=" + this.f437953b + ')';
    }
}
