package yp;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public final class j extends r {

    /* renamed from: c, reason: collision with root package name */
    public final p f438255c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(IEmojiInfo emojiInfo, p pVar) {
        super(emojiInfo);
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        this.f438255c = pVar;
    }

    @Override // yp.r
    public void c(boolean z16) {
        p pVar = this.f438255c;
        if (pVar != null) {
            pVar.a(z16);
        }
    }

    @Override // yp.r
    public void f(boolean z16) {
        if (this.f438266a.H0()) {
            c(true);
        } else {
            d(z16);
        }
    }
}
