package z15;

import com.tencent.mm.storage.i8;
import l43.t;

/* loaded from: classes3.dex */
public final class g implements l43.k, l {

    /* renamed from: a */
    public final i8 f441103a;

    public g(i8 msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        this.f441103a = msgInfo;
    }

    @Override // l43.k
    public d53.c a() {
        return null;
    }

    @Override // z15.l
    public i8 c() {
        return this.f441103a;
    }

    @Override // l43.k
    public b53.i d() {
        return null;
    }

    @Override // l43.k
    public q43.f e() {
        return null;
    }

    @Override // l43.k
    public String f() {
        return "";
    }

    @Override // l43.k
    public String getId() {
        return String.valueOf(this.f441103a.getMsgId());
    }

    @Override // l43.k
    public t getType() {
        return t.f295717e;
    }
}
