package zx4;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.view.View;

/* loaded from: classes13.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f448089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f448090e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f448091f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Point f448092g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bitmap f448093h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u f448094i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(z zVar, m0 m0Var, View view, Point point, Bitmap bitmap, u uVar) {
        super(0);
        this.f448089d = zVar;
        this.f448090e = m0Var;
        this.f448091f = view;
        this.f448092g = point;
        this.f448093h = bitmap;
        this.f448094i = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        tw4.f0 f0Var = (tw4.f0) this.f448091f;
        Point point = this.f448092g;
        m0 m0Var = this.f448090e;
        z zVar = this.f448089d;
        zVar.f448168d = m0Var.d(zVar, f0Var, null, point);
        zVar.f448174j = !kotlin.jvm.internal.o.b(r0, this.f448093h);
        Bitmap bitmap = zVar.f448168d;
        if (bitmap != null) {
            bitmap.isRecycled();
        }
        m0Var.c(zVar, this.f448094i);
        return oh5.f0.f319900a;
    }
}
