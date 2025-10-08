package yp;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;
import oh5.f0;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ o f438260d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar) {
        super(2);
        this.f438260d = oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        IEmojiInfo iEmojiInfo = this.f438260d.f438266a;
        kotlin.jvm.internal.o.e(iEmojiInfo, "null cannot be cast to non-null type com.tencent.mm.storage.emotion.EmojiInfo");
        EmojiInfo emojiInfo = (EmojiInfo) iEmojiInfo;
        if (emojiInfo.field_width == 0 || emojiInfo.field_height == 0) {
            emojiInfo.field_width = iIntValue;
            emojiInfo.field_height = iIntValue2;
        }
        return f0.f319900a;
    }
}
