package zd2;

import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class d2 extends e {

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f443686f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        com.tencent.mm.sdk.platformtools.m2.j("LiveDoNotUseWillDeleteSlice", "clear plugin layout", null);
        this.f443686f = null;
    }
}
