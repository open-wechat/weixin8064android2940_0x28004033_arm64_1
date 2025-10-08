package zn0;

import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d extends g {

    /* renamed from: a, reason: collision with root package name */
    public final String f446352a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String originMediaPath) {
        super(null);
        o.g(originMediaPath, "originMediaPath");
        this.f446352a = originMediaPath;
    }

    @Override // zn0.g
    public String a() {
        return this.f446352a;
    }
}
