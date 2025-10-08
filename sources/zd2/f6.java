package zd2;

import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;

/* loaded from: classes.dex */
public final class f6 extends e {

    /* renamed from: f */
    public boolean f443777f;

    /* renamed from: g */
    public final LiveMutableData f443778g;

    /* renamed from: h */
    public boolean f443779h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443778g = new LiveMutableData();
    }

    public final void A3(boolean z16) {
        this.f443777f = z16;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.f443777f = false;
    }
}
