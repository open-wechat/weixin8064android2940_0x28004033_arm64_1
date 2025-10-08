package yp;

import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;
import oh5.f0;

/* loaded from: classes10.dex */
public final class b extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ d f438242d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar) {
        super(2);
        this.f438242d = dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        IEmojiInfo iEmojiInfo = this.f438242d.f438266a;
        kotlin.jvm.internal.o.e(iEmojiInfo, "null cannot be cast to non-null type com.tencent.mm.storage.emotion.EmojiInfo");
        EmojiInfo emojiInfo = (EmojiInfo) iEmojiInfo;
        if (emojiInfo.field_width == 0 || emojiInfo.field_height == 0) {
            emojiInfo.field_width = iIntValue;
            emojiInfo.field_height = iIntValue2;
            ((gz.g) ((qt1.s) n0.c(qt1.s.class))).fa().m(emojiInfo);
        }
        return f0.f319900a;
    }
}
