package yp;

import ah0.v;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class i extends s {

    /* renamed from: d */
    public final Drawable f438254d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(EmojiInfo emojiInfo, ImageView view, Drawable drawable) {
        super(emojiInfo, view);
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        kotlin.jvm.internal.o.g(view, "view");
        this.f438254d = drawable;
    }

    @Override // yp.r
    public zp.f b() {
        up.h hVar = up.h.f374649a;
        IEmojiInfo iEmojiInfo = this.f438266a;
        kotlin.jvm.internal.o.e(iEmojiInfo, "null cannot be cast to non-null type com.tencent.mm.storage.emotion.EmojiInfo");
        return hVar.a((EmojiInfo) iEmojiInfo);
    }

    @Override // yp.r
    public void c(boolean z16) {
        WeakReference weakReference = this.f438268c;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null) {
            view.setTag(R.id.dbt, null);
        }
        vp.c cVar = vp.c.f385283a;
        IEmojiInfo iEmojiInfo = this.f438266a;
        Bitmap bitmapA = cVar.a(iEmojiInfo.getMd5());
        iEmojiInfo.getMd5();
        Objects.toString(bitmapA);
        v.V(new h(this, z16, bitmapA));
    }

    @Override // yp.r
    public void f(boolean z16) {
        ImageView imageView;
        vp.c cVar = vp.c.f385283a;
        IEmojiInfo iEmojiInfo = this.f438266a;
        Bitmap bitmapA = cVar.a(iEmojiInfo.getMd5());
        iEmojiInfo.getMd5();
        Objects.toString(bitmapA);
        if (bitmapA != null) {
            c(true);
            return;
        }
        WeakReference weakReference = this.f438268c;
        if (weakReference != null && (imageView = (ImageView) weakReference.get()) != null) {
            imageView.setImageDrawable(this.f438254d);
        }
        r.e(this, false, 1, null);
    }
}
