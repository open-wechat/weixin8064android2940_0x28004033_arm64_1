package yf3;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;

/* loaded from: classes.dex */
public final class yd extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f436103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f436104e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f436105f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd(di5.p pVar, String str, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f436103d = pVar;
        this.f436104e = str;
        this.f436105f = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new yd(this.f436103d, this.f436104e, this.f436105f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((yd) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f373049d;
        ResultKt.throwOnFailure(obj);
        di5.p pVar = this.f436103d;
        if (pVar == null) {
            return null;
        }
        pVar.invoke(this.f436104e, this.f436105f);
        return oh5.f0.f319900a;
    }
}
