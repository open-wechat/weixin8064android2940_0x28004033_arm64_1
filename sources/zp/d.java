package zp;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import kotlin.jvm.internal.o;
import xp.l;
import xp.m;

/* loaded from: classes10.dex */
public class d extends f {

    /* renamed from: p, reason: collision with root package name */
    public final String f446527p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(EmojiInfo emojiInfo) {
        super(emojiInfo);
        o.g(emojiInfo, "emojiInfo");
        this.f446527p = "MicroMsg.EmojiLoadTask";
    }

    @Override // zp.f
    public String e() {
        String md52 = this.f446530f.getMd5();
        o.f(md52, "getMd5(...)");
        return md52;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f446532h = true;
        IEmojiInfo iEmojiInfo = this.f446530f;
        if (iEmojiInfo.H0()) {
            f(true);
            return;
        }
        up.h hVar = up.h.f374649a;
        if (!up.h.f374652d) {
            o.e(iEmojiInfo, "null cannot be cast to non-null type com.tencent.mm.storage.emotion.EmojiInfo");
            EmojiInfo emojiInfo = (EmojiInfo) iEmojiInfo;
            new l(emojiInfo, new m(emojiInfo, new c(this)));
        } else {
            m2.s(this.f446527p, iEmojiInfo.getMd5() + ": mock download fail", null);
            f(false);
        }
    }
}
