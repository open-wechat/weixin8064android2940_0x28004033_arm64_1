package zv2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.model.LocalTabCornerSetting;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import mj0.n;
import oh5.f0;

/* loaded from: classes6.dex */
public final class c extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LocalTabCornerSetting f447628d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f447629e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f447630f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(LocalTabCornerSetting localTabCornerSetting, ImageView imageView, f fVar) {
        super(2);
        this.f447628d = localTabCornerSetting;
        this.f447629e = imageView;
        this.f447630f = fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj2;
        o.g((n) obj, "<anonymous parameter 0>");
        m2.j("GameWebSettingActionBar", "load tabTopSetting icon finished bitmap = " + bitmap + "  url:" + this.f447628d.f131748e, null);
        ImageView imageView = this.f447629e;
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
        } else {
            o.f(imageView, "$imageView");
            this.f447630f.m(imageView, R.raw.game_msg_top_tip);
        }
        return f0.f319900a;
    }
}
