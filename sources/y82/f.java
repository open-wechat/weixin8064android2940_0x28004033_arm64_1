package y82;

import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class f implements a {

    /* renamed from: d, reason: collision with root package name */
    public final a f432864d;

    public f(a aVar) {
        this.f432864d = aVar;
    }

    @Override // y82.a
    public void a(String songUniqueId, int i16) {
        o.g(songUniqueId, "songUniqueId");
        a aVar = this.f432864d;
        if (aVar != null) {
            aVar.a(songUniqueId, i16);
        }
    }

    @Override // y82.a
    public void b(String songUniqueId, int i16, int i17, float f16, int i18, float f17) {
        o.g(songUniqueId, "songUniqueId");
        a aVar = this.f432864d;
        if (aVar != null) {
            aVar.b(songUniqueId, i16, i17, f16, i18, f17);
        }
    }

    @Override // y82.a
    public void c(String songUniqueId) {
        o.g(songUniqueId, "songUniqueId");
        a aVar = this.f432864d;
        if (aVar != null) {
            aVar.c(songUniqueId);
        }
    }

    @Override // y82.a
    public void d(String songUniqueId) {
        o.g(songUniqueId, "songUniqueId");
        a aVar = this.f432864d;
        if (aVar != null) {
            aVar.d(songUniqueId);
        }
    }

    @Override // y82.a
    public void e(String songUniqueId, int i16, boolean z16, float f16) {
        o.g(songUniqueId, "songUniqueId");
        a aVar = this.f432864d;
        if (aVar != null) {
            aVar.e(songUniqueId, i16, z16, f16);
        }
    }

    @Override // y82.a
    public void f(String songUniqueId) {
        o.g(songUniqueId, "songUniqueId");
        a aVar = this.f432864d;
        if (aVar != null) {
            aVar.f(songUniqueId);
        }
    }

    @Override // y82.a
    public void g(String songUniqueId, d errorParams) {
        o.g(songUniqueId, "songUniqueId");
        o.g(errorParams, "errorParams");
        a aVar = this.f432864d;
        if (aVar != null) {
            aVar.g(songUniqueId, errorParams);
        }
    }
}
