package zd2;

import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;

/* loaded from: classes.dex */
public final class e5 extends e {

    /* renamed from: f */
    public final LiveMutableData f443750f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443750f = new LiveMutableData();
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
    }
}
