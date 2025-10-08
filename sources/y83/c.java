package y83;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f432875d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f432876e;

    public c(m mVar, Bitmap bitmap) {
        this.f432875d = mVar;
        this.f432876e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x3.h(new b(this.f432875d, this.f432876e));
    }
}
