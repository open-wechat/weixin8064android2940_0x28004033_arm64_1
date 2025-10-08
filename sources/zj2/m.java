package zj2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import oh5.f0;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f445247d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f445248e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Bitmap bitmap, o oVar) {
        super(0);
        this.f445247d = bitmap;
        this.f445248e = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f445247d;
        boolean z16 = bitmap.getWidth() > bitmap.getHeight();
        o oVar = this.f445248e;
        oVar.R3(z16);
        ImageView imageView = oVar.f445252o;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        return f0.f319900a;
    }
}
