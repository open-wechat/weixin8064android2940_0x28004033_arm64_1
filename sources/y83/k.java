package y83;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f432902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c93.d f432903e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f432904f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f432905g;

    public k(m mVar, c93.d dVar, Bitmap bitmap, int i16) {
        this.f432902d = mVar;
        this.f432903e = dVar;
        this.f432904f = bitmap;
        this.f432905g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f432902d;
        mVar.f432913f = false;
        x3.h(new j(this.f432903e, this.f432904f, this.f432905g, mVar));
    }
}
