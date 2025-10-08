package zk2;

import android.content.Context;
import android.view.LayoutInflater;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f445607d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f445608e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, o0 o0Var) {
        super(0);
        this.f445607d = context;
        this.f445608e = o0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return LayoutInflater.from(this.f445607d).inflate(R.layout.a4h, this.f445608e.f445694a, false);
    }
}
