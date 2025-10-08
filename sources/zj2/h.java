package zj2;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.y60;
import d72.c0;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class h extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f445236m;

    /* renamed from: n, reason: collision with root package name */
    public c0 f445237n;

    /* renamed from: o, reason: collision with root package name */
    public View f445238o;

    /* renamed from: p, reason: collision with root package name */
    public View f445239p;

    /* renamed from: q, reason: collision with root package name */
    public AnimatorSet f445240q;

    /* renamed from: r, reason: collision with root package name */
    public final f f445241r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f445242s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f445236m = "ReplayLongPressSpeedPlugin";
        this.f445241r = new f(new WeakReference(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ViewGroup viewGroup = (ViewGroup) pluginLayout.findViewById(R.id.ipu);
        kotlin.jvm.internal.o.d(viewGroup);
        this.f445237n = new c0(viewGroup, this);
        this.f445238o = viewGroup.findViewById(R.id.kwo);
        this.f445239p = viewGroup.findViewById(R.id.kwp);
        y60 y60Var = (y60) E3(y60.class);
        if (y60Var != null) {
            y60Var.w1(this.f445241r);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        c0 c0Var = this.f445237n;
        if (c0Var != null) {
            c0Var.c(8);
        }
        this.f445238o = null;
        this.f445239p = null;
        this.f445242s = false;
    }
}
