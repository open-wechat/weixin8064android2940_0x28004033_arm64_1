package za5;

import android.graphics.Paint;
import kotlin.jvm.internal.q;

/* loaded from: classes10.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f443200d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar) {
        super(0);
        this.f443200d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f443200d.f443218b.getResources().getDisplayMetrics().density * 0.5f);
        return paint;
    }
}
