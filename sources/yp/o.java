package yp;

import ah0.v;
import android.graphics.drawable.Drawable;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.view.AbsEmojiView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* loaded from: classes10.dex */
public class o extends s {

    /* renamed from: d, reason: collision with root package name */
    public p f438263d;

    /* renamed from: e, reason: collision with root package name */
    public final long f438264e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f438265f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(EmojiInfo emojiInfo, AbsEmojiView view, p pVar) {
        super(emojiInfo, view);
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        kotlin.jvm.internal.o.g(view, "view");
        this.f438263d = pVar;
        this.f438264e = System.currentTimeMillis();
    }

    @Override // yp.s, yp.r
    public void a() {
        super.a();
        this.f438263d = null;
    }

    @Override // yp.r
    public void c(boolean z16) {
        toString();
        WeakReference weakReference = this.f438268c;
        Drawable drawableA = null;
        Objects.toString(weakReference != null ? (AbsEmojiView) weakReference.get() : null);
        if (this.f438265f) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = this.f438264e;
            if (jCurrentTimeMillis - j16 <= 10000) {
                int iD = w4.d(a3.f181960a);
                if (iD == 1) {
                    g0.INSTANCE.z(1257L, 124L);
                } else if (iD == 2) {
                    g0.INSTANCE.z(1257L, 115L);
                } else if (iD == 3) {
                    g0.INSTANCE.z(1257L, 118L);
                } else if (iD == 4) {
                    g0.INSTANCE.z(1257L, 121L);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - j16;
                int iD2 = w4.d(a3.f181960a);
                if (iD2 == 1) {
                    g0.INSTANCE.B(1257L, 125L, jCurrentTimeMillis2);
                } else if (iD2 == 2) {
                    g0.INSTANCE.B(1257L, 116L, jCurrentTimeMillis2);
                } else if (iD2 == 3) {
                    g0.INSTANCE.B(1257L, 119L, jCurrentTimeMillis2);
                } else if (iD2 == 4) {
                    g0.INSTANCE.B(1257L, 122L, jCurrentTimeMillis2);
                }
            }
        }
        WeakReference weakReference2 = this.f438268c;
        AbsEmojiView absEmojiView = weakReference2 != null ? (AbsEmojiView) weakReference2.get() : null;
        if (z16) {
            wp.a aVar = new wp.a();
            IEmojiInfo iEmojiInfo = this.f438266a;
            kotlin.jvm.internal.o.e(iEmojiInfo, "null cannot be cast to non-null type com.tencent.mm.storage.emotion.EmojiInfo");
            drawableA = aVar.a((EmojiInfo) iEmojiInfo, new l(this));
        }
        v.V(new k(z16, drawableA, absEmojiView, this));
    }

    @Override // yp.r
    public void f(boolean z16) {
        if (this.f438266a.H0()) {
            v.J(null, new m(this));
        } else {
            this.f438265f = true;
            v.V(new n(this));
        }
    }
}
