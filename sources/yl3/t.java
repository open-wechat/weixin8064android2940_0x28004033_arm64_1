package yl3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f437701d;

    /* renamed from: e */
    public Object f437702e;

    /* renamed from: f */
    public int f437703f;

    /* renamed from: g */
    public /* synthetic */ Object f437704g;

    /* renamed from: h */
    public final /* synthetic */ u f437705h;

    /* renamed from: i */
    public final /* synthetic */ int f437706i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f437705h = uVar;
        this.f437706i = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t tVar = new t(this.f437705h, this.f437706i, continuation);
        tVar.f437704g = obj;
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x00ee A[Catch: Exception -> 0x0109, LOOP:0: B:85:0x00e8->B:87:0x00ee, LOOP_END, TryCatch #0 {Exception -> 0x0109, blocks: (B:58:0x001a, B:84:0x00d7, B:85:0x00e8, B:87:0x00ee, B:88:0x0101, B:63:0x002b, B:70:0x0061, B:71:0x007e, B:73:0x0084, B:75:0x0098, B:76:0x009c, B:77:0x00ab, B:79:0x00b1, B:80:0x00c3, B:66:0x0036), top: B:93:0x0008 }] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yl3.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
