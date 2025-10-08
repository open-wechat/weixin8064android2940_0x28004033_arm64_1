package zk2;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes3.dex */
public final class r3 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s3 f445767a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f445768b;

    public r3(s3 s3Var, View view) {
        this.f445767a = s3Var;
        this.f445768b = view;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ah0.v.V(new q3(this.f445767a, bitmap, this.f445768b));
        }
    }
}
