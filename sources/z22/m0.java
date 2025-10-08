package z22;

import android.content.Context;
import android.view.GestureDetector;

/* loaded from: classes3.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f441212d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f441213e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(Context context, n0 n0Var) {
        super(0);
        this.f441212d = context;
        this.f441213e = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new GestureDetector(this.f441212d, this.f441213e);
    }
}
