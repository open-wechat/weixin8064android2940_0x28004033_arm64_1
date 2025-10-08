package zd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class n6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f443964d;

    /* renamed from: e */
    public Object f443965e;

    /* renamed from: f */
    public int f443966f;

    /* renamed from: g */
    public /* synthetic */ Object f443967g;

    /* renamed from: h */
    public final /* synthetic */ o6 f443968h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(o6 o6Var, Continuation continuation) {
        super(2, continuation);
        this.f443968h = o6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n6 n6Var = new n6(this.f443968h, continuation);
        n6Var.f443967g = obj;
        return n6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x00ed -> B:84:0x00f0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x00f8 -> B:93:0x011f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x00fb -> B:91:0x00fd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x00e1 -> B:86:0x00f6). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.n6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
