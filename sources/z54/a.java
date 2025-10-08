package z54;

import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final b64.d f442002d;

    public a(b64.d commentInfo) {
        o.g(commentInfo, "commentInfo");
        this.f442002d = commentInfo;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 4;
    }
}
