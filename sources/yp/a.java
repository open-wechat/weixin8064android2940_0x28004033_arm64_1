package yp;

import android.graphics.drawable.Drawable;
import com.tencent.mm.emoji.view.AbsEmojiView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import java.lang.ref.WeakReference;
import oh5.f0;

/* loaded from: classes10.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d f438238d;

    /* renamed from: e */
    public final /* synthetic */ Drawable f438239e;

    /* renamed from: f */
    public final /* synthetic */ AbsEmojiView f438240f;

    /* renamed from: g */
    public final /* synthetic */ boolean f438241g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, Drawable drawable, AbsEmojiView absEmojiView, boolean z16) {
        super(0);
        this.f438238d = dVar;
        this.f438239e = drawable;
        this.f438240f = absEmojiView;
        this.f438241g = z16;
    }

    @Override // di5.a
    public Object invoke() {
        u2 u2Var = vp.b.f385282a;
        d dVar = this.f438238d;
        String str = dVar.f438244g;
        m2.j("MicroMsg.EmojiLoader.AnimateCache", "put " + str, null);
        Drawable drawable = this.f438239e;
        if (str != null) {
            u2 u2Var2 = vp.b.f385282a;
            if (drawable != null) {
                u2Var2.put(str, new WeakReference(drawable));
            } else {
                u2Var2.remove(str);
            }
        }
        AbsEmojiView absEmojiView = this.f438240f;
        if (absEmojiView != null) {
            absEmojiView.setImageDrawable(drawable);
        }
        if (absEmojiView != null) {
            absEmojiView.resume();
        }
        p pVar = dVar.f438263d;
        if (pVar != null) {
            pVar.a(this.f438241g && drawable != null);
        }
        return f0.f319900a;
    }
}
