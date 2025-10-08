package yj2;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes14.dex */
public final class e0 {

    /* renamed from: d */
    public static final d0 f437303d = new d0(null);

    /* renamed from: e */
    public static final oh5.g f437304e = oh5.h.a(b0.f437291d);

    /* renamed from: f */
    public static final oh5.g f437305f = oh5.h.a(c0.f437293d);

    /* renamed from: a */
    public final vo.e f437306a;

    /* renamed from: b */
    public final n f437307b;

    /* renamed from: c */
    public final vo.a f437308c;

    public e0(vo.e danmakuCreator, n renderCreator, vo.a aVar) {
        kotlin.jvm.internal.o.g(danmakuCreator, "danmakuCreator");
        kotlin.jvm.internal.o.g(renderCreator, "renderCreator");
        this.f437306a = danmakuCreator;
        this.f437307b = renderCreator;
        this.f437308c = aVar;
    }

    public final int a(boolean z16, float f16) {
        int i16 = 0;
        vo.a aVar = this.f437308c;
        int i17 = (aVar != null ? aVar.f385203c : 0) != 0 ? aVar != null ? aVar.f385203c : 0 : 6500;
        if ((aVar != null ? aVar.f385204d : 0) == 0) {
            i16 = 12000;
        } else if (aVar != null) {
            i16 = aVar.f385204d;
        }
        float f17 = z16 ? i17 : i16;
        a20 a20Var = a20.f118939a;
        return (int) ((f17 * ((Number) ((o32.g) ((oh5.n) a20.f119215s6).getValue()).p()).floatValue()) / f16);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f437307b.hashCode() == e0Var.f437307b.hashCode() && this.f437306a.hashCode() == e0Var.f437306a.hashCode() && kotlin.jvm.internal.o.b(this.f437308c, e0Var.f437308c);
    }

    public int hashCode() {
        int iHashCode = ((this.f437306a.hashCode() * 31) + this.f437307b.hashCode()) * 31;
        vo.a aVar = this.f437308c;
        return iHashCode + (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "LiveDanmakuConfig(danmakuCreator=" + this.f437306a + ", renderCreator=" + this.f437307b + ", customConfig=" + this.f437308c + ')';
    }
}
