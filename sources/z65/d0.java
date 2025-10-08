package z65;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes3.dex */
public final class d0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f442113d;

    public d0(n0 n0Var) {
        this.f442113d = n0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Pair pair = (Pair) obj;
        m2.j("MicroMsg.ImageQueryViewModel", "applyPersonReq: " + Thread.currentThread().getName(), null);
        m2.j("MicroMsg.ImageQueryViewModel", "applyPersonReq >> cropImage size: " + ((ArrayList) pair.first).size() + "  personImage size: " + ((ArrayList) pair.second).size(), null);
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new c0(pair, this.f442113d, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }
}
