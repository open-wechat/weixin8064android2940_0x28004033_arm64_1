package yo;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f438004d;

    /* renamed from: e, reason: collision with root package name */
    public Object f438005e;

    /* renamed from: f, reason: collision with root package name */
    public int f438006f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f438007g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f438008h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f438008h = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m0 m0Var = new m0(this.f438008h, continuation);
        m0Var.f438007g = obj;
        return m0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Path cross not found for [B:23:0x0092, B:26:0x009e], limit reached: 31 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007f -> B:21:0x0086). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yo.m0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
