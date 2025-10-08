package yf3;

import java.util.List;

/* loaded from: classes7.dex */
public class w0 extends com.tencent.mm.ui.contact.n4 {

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.storage.d3 f436035m;

    /* renamed from: n, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f436036n;

    /* renamed from: o, reason: collision with root package name */
    public fs2.c f436037o;

    /* renamed from: p, reason: collision with root package name */
    public List f436038p;

    /* renamed from: q, reason: collision with root package name */
    public final es2.x f436039q;

    public w0(com.tencent.mm.ui.contact.k4 k4Var, int i16, com.tencent.mm.storage.d3 d3Var) {
        super(k4Var, false, i16);
        this.f436036n = new com.tencent.mm.sdk.platformtools.q3();
        this.f436039q = new v0(this);
        this.f436035m = d3Var;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f436038p;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        com.tencent.mm.ui.contact.item.r rVar = new com.tencent.mm.ui.contact.item.r(i16, this.f436035m);
        rVar.f(((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(((fs2.w) this.f436038p.get(i16)).f233145e, true));
        return rVar;
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void r() {
        if (this.f436037o != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(this.f436037o);
        }
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void s(String str, int[] iArr, boolean z16) {
        fs2.t tVar = new fs2.t();
        tVar.f233111c = str;
        tVar.f233122n = this.f436036n;
        tVar.f233121m = this.f436039q;
        tVar.f233112d = this.f436035m.h1();
        tVar.f233110b = 7;
        this.f436037o = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar);
    }
}
