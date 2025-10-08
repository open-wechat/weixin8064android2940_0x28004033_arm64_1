package yf3;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;

/* loaded from: classes.dex */
public final class id extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f435648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ud f435649e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id(String str, ud udVar, Continuation continuation) {
        super(2, continuation);
        this.f435648d = str;
        this.f435649e = udVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new id(this.f435648d, this.f435649e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        id idVar = (id) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        idVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(this.f435648d);
        ud udVar = this.f435649e;
        if (zK0) {
            tw4.u7.h(udVar.getActivity(), udVar.getActivity().getString(R.string.f46528yf));
        } else {
            tw4.u7.m(udVar.getActivity(), udVar.getActivity().getString(R.string.f48545ho1));
        }
        return oh5.f0.f319900a;
    }
}
