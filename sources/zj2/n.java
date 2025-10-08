package zj2;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public final class n implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f445249a;

    public n(o oVar) {
        this.f445249a = oVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ah0.v.V(new m(bitmap, this.f445249a));
        }
    }
}
