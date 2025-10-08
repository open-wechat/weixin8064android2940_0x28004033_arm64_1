package zj2;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class r implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f445262a;

    public r(s sVar) {
        this.f445262a = sVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ah0.v.V(new q(this.f445262a, bitmap));
        }
    }
}
