package ye2;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f435120d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(f1 f1Var) {
        super(0);
        this.f435120d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return LayoutInflater.from(this.f435120d.f435130d).inflate(R.layout.dka, (ViewGroup) null, false);
    }
}
