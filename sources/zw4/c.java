package zw4;

import android.graphics.Canvas;
import com.tencent.mm.ui.blur.mask.AbstractBlurMaskView;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractBlurMaskView f447800d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AbstractBlurMaskView abstractBlurMaskView) {
        super(1);
        this.f447800d = abstractBlurMaskView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Canvas c16 = (Canvas) obj;
        o.g(c16, "c");
        super/*android.view.View*/.draw(c16);
        return f0.f319900a;
    }
}
