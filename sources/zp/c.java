package zp;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes10.dex */
public final class c extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ d f446526d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(1);
        this.f446526d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Throwable {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d dVar = this.f446526d;
        String str = dVar.f446527p;
        StringBuilder sb6 = new StringBuilder();
        IEmojiInfo iEmojiInfo = dVar.f446530f;
        sb6.append(iEmojiInfo.getMd5());
        sb6.append(" fetch ");
        sb6.append(zBooleanValue);
        m2.j(str, sb6.toString(), null);
        if (zBooleanValue) {
            aq.d dVar2 = aq.d.f8681a;
            o.e(iEmojiInfo, "null cannot be cast to non-null type com.tencent.mm.storage.emotion.EmojiInfo");
            boolean zA = dVar2.a((EmojiInfo) iEmojiInfo);
            m2.j(dVar.f446527p, iEmojiInfo.getMd5() + " verify " + zA, null);
            dVar.f(zA);
        } else {
            dVar.f(false);
        }
        return f0.f319900a;
    }
}
