package zs;

import i73.n;
import kotlin.coroutines.Continuation;
import oh5.f0;
import xn4.w;

/* loaded from: classes7.dex */
public final class e extends vh5.l implements di5.l {

    /* renamed from: d */
    public Object f447219d;

    /* renamed from: e */
    public Object f447220e;

    /* renamed from: f */
    public Object f447221f;

    /* renamed from: g */
    public Object f447222g;

    /* renamed from: h */
    public Object f447223h;

    /* renamed from: i */
    public int f447224i;

    /* renamed from: m */
    public int f447225m;

    /* renamed from: n */
    public final /* synthetic */ w f447226n;

    /* renamed from: o */
    public final /* synthetic */ l f447227o;

    /* renamed from: p */
    public final /* synthetic */ g73.f f447228p;

    /* renamed from: q */
    public final /* synthetic */ n f447229q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(w wVar, l lVar, g73.f fVar, n nVar, Continuation continuation) {
        super(1, continuation);
        this.f447226n = wVar;
        this.f447227o = lVar;
        this.f447228p = fVar;
        this.f447229q = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new e(this.f447226n, this.f447227o, this.f447228p, this.f447229q, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((e) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0161 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00cc -> B:57:0x00d3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0118 -> B:63:0x011b). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zs.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
