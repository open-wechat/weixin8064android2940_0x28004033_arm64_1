package zi0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.tencent.mm.sdk.platformtools.x3;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f444947d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f444948e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i16, l lVar) {
        super(1);
        this.f444947d = i16;
        this.f444948e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Canvas canvas = new Canvas(bitmap);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawColor(this.f444947d);
        }
        x3.h(new a(this.f444948e, bitmap));
        return f0.f319900a;
    }
}
