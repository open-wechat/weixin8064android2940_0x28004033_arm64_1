package yp;

import ah0.v;
import android.graphics.Bitmap;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class g extends r {

    /* renamed from: c */
    public final q f438250c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(EmojiInfo emojiInfo, q qVar) {
        super(emojiInfo);
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        this.f438250c = qVar;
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
        v.V(new f(z16, vp.c.f385283a.a(this.f438266a.getMd5()), this));
    }

    @Override // yp.r
    public void f(boolean z16) {
        vp.c cVar = vp.c.f385283a;
        IEmojiInfo iEmojiInfo = this.f438266a;
        Bitmap bitmapA = cVar.a(iEmojiInfo.getMd5());
        iEmojiInfo.getMd5();
        Objects.toString(bitmapA);
        if (bitmapA != null) {
            c(true);
            return;
        }
        q qVar = this.f438250c;
        if (qVar != null) {
            qVar.a(0, iEmojiInfo, null);
        }
        r.e(this, false, 1, null);
    }
}
