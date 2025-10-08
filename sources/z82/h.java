package z82;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ l f442806d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar) {
        super(3);
        this.f442806d = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String tag = (String) obj2;
        String msg = (String) obj3;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("TMEScoreCore_" + tag + '_' + this.f442806d.hashCode(), "level: " + iIntValue + " msg:" + msg, null);
        return f0.f319900a;
    }
}
