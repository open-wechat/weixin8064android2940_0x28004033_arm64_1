package zb4;

import android.content.Context;
import android.view.ViewGroup;
import kotlin.jvm.internal.o;
import ui3.z;

/* loaded from: classes13.dex */
public final class a extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final Context f443368f;

    /* renamed from: g, reason: collision with root package name */
    public int f443369g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ViewGroup parent, z status, boolean z16) {
        super(status, null);
        o.g(parent, "parent");
        o.g(status, "status");
        this.f443368f = parent.getContext();
        this.f443369g = -1;
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
    }
}
