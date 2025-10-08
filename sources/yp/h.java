package yp;

import android.graphics.Bitmap;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import oh5.f0;

/* loaded from: classes10.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f438251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f438252e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f438253f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, boolean z16, Bitmap bitmap) {
        super(0);
        this.f438251d = iVar;
        this.f438252e = z16;
        this.f438253f = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap;
        WeakReference weakReference = this.f438251d.f438268c;
        ImageView imageView = weakReference != null ? (ImageView) weakReference.get() : null;
        if (this.f438252e && (bitmap = this.f438253f) != null && imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        return f0.f319900a;
    }
}
