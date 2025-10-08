package zs;

import i73.r;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes7.dex */
public final class i extends vh5.l implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f447242d;

    /* renamed from: e */
    public final /* synthetic */ r f447243e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, r rVar, Continuation continuation) {
        super(1, continuation);
        this.f447242d = lVar;
        this.f447243e = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new i(this.f447242d, this.f447243e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((i) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b3  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 750
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zs.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
