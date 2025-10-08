package yo1;

import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a */
    public final lm0.c f438130a;

    /* renamed from: b */
    public volatile boolean f438131b;

    /* renamed from: c */
    public final /* synthetic */ j f438132c;

    public d(j jVar, lm0.c textureObj) {
        o.g(textureObj, "textureObj");
        this.f438132c = jVar;
        this.f438130a = textureObj;
        this.f438131b = true;
    }

    public final void a() {
        this.f438131b = false;
        j jVar = this.f438132c;
        jVar.f438159e.add(this.f438130a);
    }
}
