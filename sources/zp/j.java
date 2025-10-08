package zp;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.emotion.EmojiInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class j extends f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(EmojiInfo emojiInfo) {
        super(emojiInfo);
        o.g(emojiInfo, "emojiInfo");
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
        Bundle bundle = new Bundle();
        bundle.putParcelable("KEY_DATA", this.f446530f);
        bundle.setClassLoader(EmojiInfo.class.getClassLoader());
        d0.d(a3.f181961b, bundle, h.class, new i(this));
    }
}
