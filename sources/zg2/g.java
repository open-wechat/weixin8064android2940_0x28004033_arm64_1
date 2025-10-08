package zg2;

import androidx.lifecycle.y;
import kotlinx.coroutines.q2;

/* loaded from: classes9.dex */
public final class g extends rp2.a {

    /* renamed from: g, reason: collision with root package name */
    public final String f444672g;

    /* renamed from: h, reason: collision with root package name */
    public final String f444673h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f444674i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(di5.a initTask, q2 q2Var, y yVar, String themeId) {
        super(initTask, q2Var, yVar);
        kotlin.jvm.internal.o.g(initTask, "initTask");
        kotlin.jvm.internal.o.g(themeId, "themeId");
        this.f444672g = themeId;
        this.f444673h = "LiveThemeStreamFutureTask";
        this.f444674i = oh5.h.a(new f(this));
    }

    @Override // iq1.l
    public jq1.d a() {
        return new e(this.f444672g, (String) ((oh5.n) this.f444674i).getValue());
    }

    @Override // iq1.l
    public Object c() {
        return (String) ((oh5.n) this.f444674i).getValue();
    }

    @Override // iq1.l
    public String f() {
        return this.f444673h;
    }
}
