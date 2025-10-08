package z65;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f442139d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f442140e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f442139d = str;
        this.f442140e = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f442139d, this.f442140e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("isOcrResultSame >> queryText: ");
        String str = this.f442139d;
        sb6.append(str);
        m2.j("MicroMsg.ImageQueryViewModel", sb6.toString(), null);
        String str2 = this.f442140e;
        boolean z16 = true;
        if (str2.length() > 0) {
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (!z16 && wk5.n0.A(str2, str, false, 2, null)) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }
}
