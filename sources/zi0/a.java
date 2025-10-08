package zi0;

import android.graphics.Bitmap;
import di5.l;

/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f444945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f444946e;

    public a(l lVar, Bitmap bitmap) {
        this.f444945d = lVar;
        this.f444946e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f444945d;
        if (lVar != null) {
            lVar.invoke(this.f444946e);
        }
    }
}
