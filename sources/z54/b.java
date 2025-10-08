package z54;

import e64.b2;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class b implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f442003d;

    /* renamed from: e, reason: collision with root package name */
    public final b2 f442004e;

    public b(String statusId, b2 likeInfo) {
        o.g(statusId, "statusId");
        o.g(likeInfo, "likeInfo");
        this.f442003d = statusId;
        this.f442004e = likeInfo;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
