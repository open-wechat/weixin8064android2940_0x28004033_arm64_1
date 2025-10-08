package yu1;

import androidx.recyclerview.widget.c0;
import java.util.List;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f439731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f439732e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f439733f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, List list, h0 h0Var) {
        super(0);
        this.f439731d = kVar;
        this.f439732e = list;
        this.f439733f = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f439731d;
        kVar.f439743b.b(this.f439732e);
        ((c0) this.f439733f.f292782d).a(new e(kVar));
        return f0.f319900a;
    }
}
