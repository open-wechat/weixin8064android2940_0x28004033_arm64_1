package z15;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class i implements q43.b {

    /* renamed from: a, reason: collision with root package name */
    public final rj.j f441104a = new mn0.h(400, new h(), i.class);

    /* renamed from: b, reason: collision with root package name */
    public final rj.j f441105b = new mn0.h(10, i.class);

    @Override // q43.b
    public void a(q43.f param, Bitmap bitmap) {
        kotlin.jvm.internal.o.g(param, "param");
        if (bitmap == null) {
            return;
        }
        ((mn0.h) (param.f333067e == q43.l.f333086h ? this.f441104a : this.f441105b)).put(param.c(), bitmap);
    }

    @Override // q43.b
    public Bitmap b(q43.f param) {
        kotlin.jvm.internal.o.g(param, "param");
        return (Bitmap) ((mn0.h) (param.f333067e == q43.l.f333086h ? this.f441104a : this.f441105b)).get(param.c());
    }
}
