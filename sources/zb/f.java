package zb;

import com.tencent.cso.CsoLoader;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f443245d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(long j16) {
        super(0);
        this.f443245d = j16;
    }

    @Override // di5.a
    public Object invoke() {
        CsoLoader.f27464a.setLogEngineInternal(this.f443245d);
        return f0.f319900a;
    }
}
