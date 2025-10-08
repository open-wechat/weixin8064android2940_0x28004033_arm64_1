package yt1;

import com.tencent.mm.magicbrush.plugin.emoji.ui.MEHolderView;
import com.tencent.mm.plugin.finder.viewmodel.component.dr;
import com.tencent.mm.plugin.finder.viewmodel.component.zq;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class e extends ek0.c {

    /* renamed from: i */
    public final fk0.e f439350i;

    public e(fk0.e emojiDelegate) {
        o.g(emojiDelegate, "emojiDelegate");
        this.f439350i = emojiDelegate;
    }

    @Override // ek0.c
    public MEHolderView H() {
        MEHolderView mEHolderView = ((dr) this.f439350i).f126145m;
        o.d(mEHolderView);
        return mEHolderView;
    }

    @Override // ek0.c
    public ek0.b I(String msgTalker, String id6, boolean z16) {
        o.g(msgTalker, "msgTalker");
        o.g(id6, "id");
        dr drVar = (dr) this.f439350i;
        drVar.getClass();
        zq zqVar = (zq) drVar.f126139d.get(id6);
        if (zqVar != null) {
            return zqVar.f128511b;
        }
        return null;
    }

    @Override // ek0.c
    public Map J(boolean z16) {
        return new HashMap();
    }

    @Override // ek0.c
    public void L(MBBuildConfig config) {
        o.g(config, "config");
        String name = zt1.a.class.getName();
        String str = z.f182616a;
        config.f139128e.add(name);
    }
}
