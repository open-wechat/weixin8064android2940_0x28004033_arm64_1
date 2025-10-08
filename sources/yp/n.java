package yp;

import com.tencent.mm.emoji.view.AbsEmojiView;
import java.lang.ref.WeakReference;
import oh5.f0;

/* loaded from: classes10.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f438262d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(0);
        this.f438262d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        AbsEmojiView absEmojiView;
        o oVar = this.f438262d;
        WeakReference weakReference = oVar.f438268c;
        if (weakReference != null && (absEmojiView = (AbsEmojiView) weakReference.get()) != null) {
            absEmojiView.p();
        }
        r.e(oVar, false, 1, null);
        return f0.f319900a;
    }
}
