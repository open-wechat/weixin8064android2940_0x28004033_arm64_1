package zv2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.game.model.LocalTabCornerSetting;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import mj0.n;
import oh5.f0;

/* loaded from: classes6.dex */
public final class d extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LocalTabCornerSetting f447631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f447632e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(LocalTabCornerSetting localTabCornerSetting, ImageView imageView) {
        super(2);
        this.f447631d = localTabCornerSetting;
        this.f447632e = imageView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj2;
        o.g((n) obj, "<anonymous parameter 0>");
        m2.j("GameWebSettingActionBar", "load tabTopSetting icon finished bitmap = " + bitmap + "  url:" + this.f447631d.f131748e, null);
        if (bitmap != null) {
            this.f447632e.setImageBitmap(bitmap);
        }
        return f0.f319900a;
    }
}
