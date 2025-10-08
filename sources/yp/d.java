package yp;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.view.AbsEmojiView;
import com.tencent.mm.pluginsdk.ui.emoji.ChattingEmojiView;
import com.tencent.mm.sdk.platformtools.f4;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class d extends o {

    /* renamed from: g, reason: collision with root package name */
    public final String f438244g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f438245h;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(EmojiInfo emojiInfo, ChattingEmojiView view, String cacheKey) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(cacheKey, "cacheKey");
        mq.a delegate = view.getDelegate();
        kotlin.jvm.internal.o.e(delegate, "null cannot be cast to non-null type com.tencent.mm.emoji.loader.request.IRequest.Callback");
        super(emojiInfo, view, delegate);
        this.f438244g = cacheKey;
        this.f438245h = true;
    }

    @Override // yp.o, yp.r
    public void c(boolean z16) {
        Drawable drawableA;
        WeakReference weakReference = this.f438268c;
        Objects.toString(weakReference != null ? (AbsEmojiView) weakReference.get() : null);
        IEmojiInfo iEmojiInfo = this.f438266a;
        kotlin.jvm.internal.o.e(iEmojiInfo, "null cannot be cast to non-null type com.tencent.mm.storage.emotion.EmojiInfo");
        WeakReference weakReference2 = this.f438268c;
        AbsEmojiView absEmojiView = weakReference2 != null ? (AbsEmojiView) weakReference2.get() : null;
        if (z16) {
            wp.a aVar = new wp.a();
            kotlin.jvm.internal.o.e(iEmojiInfo, "null cannot be cast to non-null type com.tencent.mm.storage.emotion.EmojiInfo");
            drawableA = aVar.a((EmojiInfo) iEmojiInfo, new b(this));
        } else {
            drawableA = null;
        }
        if (drawableA == null && this.f438245h) {
            this.f438245h = false;
            r.e(this, false, 1, null);
            return;
        }
        final a aVar2 = new a(this, drawableA, absEmojiView, z16);
        if (kotlin.jvm.internal.o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            aVar2.invoke();
        } else {
            f4.f182064b.f182065a.d(new Runnable(aVar2) { // from class: yp.e

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f438246d;

                {
                    kotlin.jvm.internal.o.g(aVar2, "function");
                    this.f438246d = aVar2;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f438246d.invoke();
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        if (kotlin.jvm.internal.o.b(r1, r3 != null ? (com.tencent.mm.emoji.view.AbsEmojiView) r3.get() : null) != false) goto L23;
     */
    @Override // yp.o, yp.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(boolean r5) {
        /*
            r4 = this;
            com.tencent.mm.sdk.platformtools.u2 r5 = vp.b.f385282a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "get "
            r5.<init>(r0)
            java.lang.String r0 = r4.f438244g
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.String r1 = "MicroMsg.EmojiLoader.AnimateCache"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r2)
            if (r0 != 0) goto L1b
            goto L2c
        L1b:
            com.tencent.mm.sdk.platformtools.u2 r5 = vp.b.f385282a
            java.lang.Object r5 = r5.get(r0)
            java.lang.ref.WeakReference r5 = (java.lang.ref.WeakReference) r5
            if (r5 == 0) goto L2c
            java.lang.Object r5 = r5.get()
            android.graphics.drawable.Drawable r5 = (android.graphics.drawable.Drawable) r5
            goto L2d
        L2c:
            r5 = r2
        L2d:
            java.util.Objects.toString(r5)
            java.lang.ref.WeakReference r0 = r4.f438268c
            if (r0 == 0) goto L3b
            java.lang.Object r0 = r0.get()
            com.tencent.mm.emoji.view.AbsEmojiView r0 = (com.tencent.mm.emoji.view.AbsEmojiView) r0
            goto L3c
        L3b:
            r0 = r2
        L3c:
            java.util.Objects.toString(r0)
            r0 = 1
            if (r5 == 0) goto L84
            android.graphics.drawable.Drawable$Callback r1 = r5.getCallback()
            if (r1 == 0) goto L5e
            android.graphics.drawable.Drawable$Callback r1 = r5.getCallback()
            java.lang.ref.WeakReference r3 = r4.f438268c
            if (r3 == 0) goto L57
            java.lang.Object r3 = r3.get()
            com.tencent.mm.emoji.view.AbsEmojiView r3 = (com.tencent.mm.emoji.view.AbsEmojiView) r3
            goto L58
        L57:
            r3 = r2
        L58:
            boolean r1 = kotlin.jvm.internal.o.b(r1, r3)
            if (r1 == 0) goto L84
        L5e:
            java.lang.ref.WeakReference r1 = r4.f438268c
            if (r1 == 0) goto L6d
            java.lang.Object r1 = r1.get()
            com.tencent.mm.emoji.view.AbsEmojiView r1 = (com.tencent.mm.emoji.view.AbsEmojiView) r1
            if (r1 == 0) goto L6d
            r1.setImageDrawable(r5)
        L6d:
            java.lang.ref.WeakReference r5 = r4.f438268c
            if (r5 == 0) goto L7c
            java.lang.Object r5 = r5.get()
            com.tencent.mm.emoji.view.AbsEmojiView r5 = (com.tencent.mm.emoji.view.AbsEmojiView) r5
            if (r5 == 0) goto L7c
            r5.resume()
        L7c:
            yp.p r5 = r4.f438263d
            if (r5 == 0) goto L99
            r5.a(r0)
            goto L99
        L84:
            com.tencent.mm.api.IEmojiInfo r5 = r4.f438266a
            boolean r5 = r5.H0()
            if (r5 == 0) goto L95
            yp.c r5 = new yp.c
            r5.<init>(r4)
            ah0.v.J(r2, r5)
            goto L99
        L95:
            r5 = 0
            yp.r.e(r4, r5, r0, r2)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yp.d.f(boolean):void");
    }
}
