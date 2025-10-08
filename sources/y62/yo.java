package y62;

import kotlin.coroutines.Continuation;
import wq4.yw3;

/* loaded from: classes3.dex */
public final class yo extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f432268d;

    /* renamed from: e, reason: collision with root package name */
    public Object f432269e;

    /* renamed from: f, reason: collision with root package name */
    public Object f432270f;

    /* renamed from: g, reason: collision with root package name */
    public int f432271g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f432272h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ zo f432273i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ yw3 f432274m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo(zo zoVar, yw3 yw3Var, Continuation continuation) {
        super(2, continuation);
        this.f432273i = zoVar;
        this.f432274m = yw3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        yo yoVar = new yo(this.f432273i, this.f432274m, continuation);
        yoVar.f432272h = obj;
        return yoVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((yo) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x030e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r34) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 793
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.yo.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
