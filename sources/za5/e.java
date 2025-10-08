package za5;

import java.util.List;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.q;
import va5.k;

/* loaded from: classes14.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f443211d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f443212e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f443213f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f443214g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f0 f443215h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f443216i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(List list, f0 f0Var, f0 f0Var2, f0 f0Var3, f0 f0Var4, f fVar) {
        super(0);
        this.f443211d = list;
        this.f443212e = f0Var;
        this.f443213f = f0Var2;
        this.f443214g = f0Var3;
        this.f443215h = f0Var4;
        this.f443216i = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("TileDrawHelper. drawTiles. tiles=");
        sb6.append(this.f443211d.size());
        sb6.append(", insideLoadCount=");
        sb6.append(this.f443212e.f292775d);
        sb6.append(", outsideLoadCount=");
        sb6.append(this.f443213f.f292775d);
        sb6.append(", realDrawCount=");
        sb6.append(this.f443214g.f292775d);
        sb6.append(", backgroundCount=");
        sb6.append(this.f443215h.f292775d);
        sb6.append(". '");
        k kVar = this.f443216i.f443220d.f433476c.f201629o;
        sb6.append(kVar != null ? kVar.a() : null);
        sb6.append('\'');
        return sb6.toString();
    }
}
