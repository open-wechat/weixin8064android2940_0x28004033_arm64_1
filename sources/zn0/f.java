package zn0;

import kotlin.jvm.internal.o;
import wq4.c40;

/* loaded from: classes6.dex */
public final class f extends g {

    /* renamed from: a, reason: collision with root package name */
    public final String f446354a;

    /* renamed from: b, reason: collision with root package name */
    public final c40 f446355b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String originMediaPath, c40 compositionInfo) {
        super(null);
        o.g(originMediaPath, "originMediaPath");
        o.g(compositionInfo, "compositionInfo");
        this.f446354a = originMediaPath;
        this.f446355b = compositionInfo;
    }

    @Override // zn0.g
    public String a() {
        return this.f446354a;
    }
}
