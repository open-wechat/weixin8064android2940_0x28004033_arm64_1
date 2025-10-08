package z43;

import android.graphics.Matrix;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import l43.k;
import ph5.p0;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final RecogQBarOfImageFileResultEvent f441920a;

    /* renamed from: b, reason: collision with root package name */
    public final List f441921b;

    /* renamed from: c, reason: collision with root package name */
    public final List f441922c;

    /* renamed from: d, reason: collision with root package name */
    public final List f441923d;

    /* renamed from: e, reason: collision with root package name */
    public final Matrix f441924e;

    /* renamed from: f, reason: collision with root package name */
    public k f441925f;

    public d(RecogQBarOfImageFileResultEvent rawEvent, List rawDataList, List resultDataList, List resultPointList, Matrix contentMatrix, k kVar, int i16, i iVar) {
        int i17 = i16 & 2;
        p0 p0Var = p0.f327427d;
        rawDataList = i17 != 0 ? p0Var : rawDataList;
        resultDataList = (i16 & 4) != 0 ? p0Var : resultDataList;
        resultPointList = (i16 & 8) != 0 ? p0Var : resultPointList;
        kVar = (i16 & 32) != 0 ? null : kVar;
        o.g(rawEvent, "rawEvent");
        o.g(rawDataList, "rawDataList");
        o.g(resultDataList, "resultDataList");
        o.g(resultPointList, "resultPointList");
        o.g(contentMatrix, "contentMatrix");
        this.f441920a = rawEvent;
        this.f441921b = rawDataList;
        this.f441922c = resultDataList;
        this.f441923d = resultPointList;
        this.f441924e = contentMatrix;
        this.f441925f = kVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f441920a, dVar.f441920a) && o.b(this.f441921b, dVar.f441921b) && o.b(this.f441922c, dVar.f441922c) && o.b(this.f441923d, dVar.f441923d) && o.b(this.f441924e, dVar.f441924e) && o.b(this.f441925f, dVar.f441925f);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f441920a.hashCode() * 31) + this.f441921b.hashCode()) * 31) + this.f441922c.hashCode()) * 31) + this.f441923d.hashCode()) * 31) + this.f441924e.hashCode()) * 31;
        k kVar = this.f441925f;
        return iHashCode + (kVar == null ? 0 : kVar.hashCode());
    }

    public String toString() {
        return "MediaScanResult(rawEvent=" + this.f441920a + ", rawDataList=" + this.f441921b + ", resultDataList=" + this.f441922c + ", resultPointList=" + this.f441923d + ", contentMatrix=" + this.f441924e + ", mediaInfo=" + this.f441925f + ')';
    }
}
