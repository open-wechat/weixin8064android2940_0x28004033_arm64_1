package y64;

import java.util.Map;

/* loaded from: classes14.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f432487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f432488e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f432489f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(f0 f0Var, String str, Map map) {
        super(0);
        this.f432487d = f0Var;
        this.f432488e = str;
        this.f432489f = map;
    }

    @Override // di5.a
    public Object invoke() {
        this.f432487d.f432406a.setDataSource(this.f432488e, this.f432489f);
        return oh5.f0.f319900a;
    }
}
