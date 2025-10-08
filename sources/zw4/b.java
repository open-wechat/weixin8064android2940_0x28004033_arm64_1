package zw4;

import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.ui.blur.mask.AbstractBlurMaskView;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class b extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ AbstractBlurMaskView f447799a;

    public b(AbstractBlurMaskView abstractBlurMaskView) {
        this.f447799a = abstractBlurMaskView;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        o.g(outline, "outline");
        Drawable background = this.f447799a.getBackground();
        if (background != null) {
            background.getOutline(outline);
        }
        outline.setAlpha(1.0f);
    }
}
