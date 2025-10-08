package yu1;

import androidx.recyclerview.widget.c0;
import java.util.List;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f439737d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f439738e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f439739f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, List list, h0 h0Var) {
        super(0);
        this.f439737d = kVar;
        this.f439738e = list;
        this.f439739f = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f439737d;
        kVar.f439742a.b(this.f439738e);
        ((c0) this.f439739f.f292782d).a(new h(kVar));
        return f0.f319900a;
    }
}
