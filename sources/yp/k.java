package yp;

import android.graphics.drawable.Drawable;
import com.tencent.mm.emoji.view.AbsEmojiView;
import oh5.f0;

/* loaded from: classes10.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f438256d;

    /* renamed from: e */
    public final /* synthetic */ Drawable f438257e;

    /* renamed from: f */
    public final /* synthetic */ AbsEmojiView f438258f;

    /* renamed from: g */
    public final /* synthetic */ o f438259g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(boolean z16, Drawable drawable, AbsEmojiView absEmojiView, o oVar) {
        super(0);
        this.f438256d = z16;
        this.f438257e = drawable;
        this.f438258f = absEmojiView;
        this.f438259g = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        Drawable drawable;
        boolean z16 = this.f438256d;
        o oVar = this.f438259g;
        AbsEmojiView absEmojiView = this.f438258f;
        if (!z16 || (drawable = this.f438257e) == null) {
            if (absEmojiView != null) {
                absEmojiView.p();
            }
            p pVar = oVar.f438263d;
            if (pVar != null) {
                pVar.a(false);
            }
        } else {
            if (absEmojiView != null) {
                absEmojiView.setImageDrawable(drawable);
            }
            if (absEmojiView != null) {
                absEmojiView.resume();
            }
            p pVar2 = oVar.f438263d;
            if (pVar2 != null) {
                pVar2.a(true);
            }
        }
        return f0.f319900a;
    }
}
