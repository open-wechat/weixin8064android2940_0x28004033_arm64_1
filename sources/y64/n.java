package y64;

import fn2.m0;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f432442d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(v vVar) {
        super(0);
        this.f432442d = vVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        b74.r rVar;
        v vVar = this.f432442d;
        vVar.R();
        c cVar = vVar.f432460c;
        if (cVar != null) {
            cVar.release();
        }
        vVar.f432460c = null;
        if ((vVar.f432464g instanceof q64.b) && (rVar = vVar.f432471n) != null) {
            ((m0) rVar).x();
        }
        return oh5.f0.f319900a;
    }
}
