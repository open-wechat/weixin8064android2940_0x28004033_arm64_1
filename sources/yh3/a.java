package yh3;

import ei3.f;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final f f436946a;

    /* renamed from: b, reason: collision with root package name */
    public final List f436947b;

    /* renamed from: c, reason: collision with root package name */
    public final float[] f436948c;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f436949d;

    /* renamed from: e, reason: collision with root package name */
    public String f436950e;

    /* renamed from: f, reason: collision with root package name */
    public final String f436951f;

    /* renamed from: g, reason: collision with root package name */
    public final int f436952g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f436953h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f436954i;

    /* renamed from: j, reason: collision with root package name */
    public final int f436955j;

    /* renamed from: k, reason: collision with root package name */
    public final String f436956k;

    public a(f captureInfo, List editorItems, float[] drawingRect, float[] fArr, String mixVideoPath, String mixThumbPath, int i16, boolean z16, boolean z17, int i17, String blurBgPath, int i18, i iVar) {
        fArr = (i18 & 8) != 0 ? null : fArr;
        i16 = (i18 & 64) != 0 ? 1 : i16;
        z16 = (i18 & 128) != 0 ? false : z16;
        z17 = (i18 & 256) != 0 ? false : z17;
        i17 = (i18 & 512) != 0 ? 0 : i17;
        blurBgPath = (i18 & 1024) != 0 ? "" : blurBgPath;
        o.g(captureInfo, "captureInfo");
        o.g(editorItems, "editorItems");
        o.g(drawingRect, "drawingRect");
        o.g(mixVideoPath, "mixVideoPath");
        o.g(mixThumbPath, "mixThumbPath");
        o.g(blurBgPath, "blurBgPath");
        this.f436946a = captureInfo;
        this.f436947b = editorItems;
        this.f436948c = drawingRect;
        this.f436949d = fArr;
        this.f436950e = mixVideoPath;
        this.f436951f = mixThumbPath;
        this.f436952g = i16;
        this.f436953h = z16;
        this.f436954i = z17;
        this.f436955j = i17;
        this.f436956k = blurBgPath;
    }

    public final String a() {
        return this.f436956k;
    }

    public final float[] b() {
        return this.f436948c;
    }

    public final List c() {
        return this.f436947b;
    }

    public final float[] d() {
        return this.f436949d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f436946a, aVar.f436946a) && o.b(this.f436947b, aVar.f436947b) && o.b(this.f436948c, aVar.f436948c) && o.b(this.f436949d, aVar.f436949d) && o.b(this.f436950e, aVar.f436950e) && o.b(this.f436951f, aVar.f436951f) && this.f436952g == aVar.f436952g && this.f436953h == aVar.f436953h && this.f436954i == aVar.f436954i && this.f436955j == aVar.f436955j && o.b(this.f436956k, aVar.f436956k);
    }

    public int hashCode() {
        int iHashCode = ((((this.f436946a.hashCode() * 31) + this.f436947b.hashCode()) * 31) + Arrays.hashCode(this.f436948c)) * 31;
        float[] fArr = this.f436949d;
        return ((((((((((((((iHashCode + (fArr == null ? 0 : Arrays.hashCode(fArr))) * 31) + this.f436950e.hashCode()) * 31) + this.f436951f.hashCode()) * 31) + Integer.hashCode(this.f436952g)) * 31) + Boolean.hashCode(this.f436953h)) * 31) + Boolean.hashCode(this.f436954i)) * 31) + Integer.hashCode(this.f436955j)) * 31) + this.f436956k.hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("VideoMixData(captureInfo=");
        sb6.append(this.f436946a);
        sb6.append(", editorItems=");
        sb6.append(this.f436947b);
        sb6.append(", drawingRect=");
        String string = Arrays.toString(this.f436948c);
        o.f(string, "toString(...)");
        sb6.append(string);
        sb6.append(", mixVideoPath='");
        sb6.append(this.f436950e);
        sb6.append("', mixThumbPath='");
        sb6.append(this.f436951f);
        sb6.append("', retryTime=");
        sb6.append(this.f436952g);
        sb6.append(", useSoftEncode=");
        sb6.append(this.f436953h);
        sb6.append(", enableHevc=");
        sb6.append(this.f436954i);
        sb6.append(", thumbShortSide=");
        sb6.append(this.f436955j);
        sb6.append(", blurBgPath='");
        sb6.append(this.f436956k);
        sb6.append("')");
        return sb6.toString();
    }
}
