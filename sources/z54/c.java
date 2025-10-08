package z54;

import b64.g;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final g f442005d;

    public c(g likeInfo) {
        o.g(likeInfo, "likeInfo");
        this.f442005d = likeInfo;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 2;
    }
}
