package ya3;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a */
    public long f433447a;

    /* renamed from: b */
    public long f433448b;

    /* renamed from: c */
    public String f433449c;

    /* renamed from: d */
    public GalleryItem$MediaItem f433450d;

    /* renamed from: e */
    public int f433451e;

    /* renamed from: f */
    public int f433452f;

    public a(long j16, long j17, String str, GalleryItem$MediaItem galleryItem$MediaItem, int i16, int i17, int i18, i iVar) {
        j16 = (i18 & 1) != 0 ? 0L : j16;
        j17 = (i18 & 2) != 0 ? 0L : j17;
        str = (i18 & 4) != 0 ? null : str;
        galleryItem$MediaItem = (i18 & 8) != 0 ? null : galleryItem$MediaItem;
        i16 = (i18 & 16) != 0 ? 0 : i16;
        i17 = (i18 & 32) != 0 ? 0 : i17;
        this.f433447a = j16;
        this.f433448b = j17;
        this.f433449c = str;
        this.f433450d = galleryItem$MediaItem;
        this.f433451e = i16;
        this.f433452f = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f433447a == aVar.f433447a && this.f433448b == aVar.f433448b && o.b(this.f433449c, aVar.f433449c) && o.b(this.f433450d, aVar.f433450d) && this.f433451e == aVar.f433451e && this.f433452f == aVar.f433452f;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.f433447a) * 31) + Long.hashCode(this.f433448b)) * 31;
        String str = this.f433449c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        GalleryItem$MediaItem galleryItem$MediaItem = this.f433450d;
        return ((((iHashCode2 + (galleryItem$MediaItem != null ? galleryItem$MediaItem.hashCode() : 0)) * 31) + Integer.hashCode(this.f433451e)) * 31) + Integer.hashCode(this.f433452f);
    }

    public String toString() {
        return "AlbumItem(origId=" + this.f433447a + ", modifyDate=" + this.f433448b + ", thumbPath=" + this.f433449c + ", mediaItem=" + this.f433450d + ", width=" + this.f433451e + ", height=" + this.f433452f + ')';
    }
}
