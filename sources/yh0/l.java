package yh0;

import android.graphics.Matrix;
import android.view.TextureView;

/* loaded from: classes13.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f436894d;

    public l(m mVar) {
        this.f436894d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        int i17;
        m mVar = this.f436894d;
        int i18 = mVar.f436899e;
        int i19 = mVar.f436900f;
        TextureView textureView = mVar.f436895a;
        if (textureView != null && i18 != 0 && i19 != 0 && (i16 = mVar.f436897c) != 0 && (i17 = mVar.f436898d) != 0) {
            double d16 = i19 / i18;
            int i26 = (int) (i16 * d16);
            if (i17 > i26) {
                mVar.f436901g = i16;
                mVar.f436902h = i26;
            } else {
                mVar.f436901g = (int) (i17 / d16);
                mVar.f436902h = i17;
            }
            int i27 = mVar.f436901g;
            float f16 = (i16 - i27) / 2.0f;
            float f17 = (i17 - r7) / 2.0f;
            float f18 = i27 / i16;
            float f19 = mVar.f436902h / i17;
            Matrix matrix = new Matrix();
            textureView.getTransform(matrix);
            matrix.setScale(f18, f19);
            matrix.postTranslate(f16, f17);
            textureView.setTransform(matrix);
            textureView.requestLayout();
        }
        mVar.c(mVar.f436903i);
        mVar.e(mVar.f436904j);
    }
}
