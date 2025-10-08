package za5;

import android.graphics.Canvas;
import di5.l;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import va5.r;

/* loaded from: classes14.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f443201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f443202e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wa5.e f443203f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f443204g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Canvas f443205h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f0 f443206i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f0 f443207m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f443208n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ f0 f443209o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ f0 f443210p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(List list, List list2, wa5.e eVar, f fVar, Canvas canvas, f0 f0Var, f0 f0Var2, boolean z16, f0 f0Var3, f0 f0Var4) {
        super(1);
        this.f443201d = list;
        this.f443202e = list2;
        this.f443203f = eVar;
        this.f443204g = fVar;
        this.f443205h = canvas;
        this.f443206i = f0Var;
        this.f443207m = f0Var2;
        this.f443208n = z16;
        this.f443209o = f0Var3;
        this.f443210p = f0Var4;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        wa5.e eVar;
        f fVar;
        Canvas canvas;
        Canvas withZooming = (Canvas) obj;
        o.g(withZooming, "$this$withZooming");
        Iterator it = this.f443201d.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            eVar = this.f443203f;
            fVar = this.f443204g;
            canvas = this.f443205h;
            if (!zHasNext) {
                break;
            }
            r rVar = (r) it.next();
            if (rVar.f380729b.b(eVar) && f.a(fVar, canvas, rVar, false)) {
                this.f443206i.f292775d++;
            }
        }
        for (r rVar2 : this.f443202e) {
            if (rVar2.f380729b.b(eVar)) {
                this.f443207m.f292775d++;
                if (f.a(fVar, canvas, rVar2, this.f443208n)) {
                    this.f443209o.f292775d++;
                }
            } else {
                this.f443210p.f292775d++;
            }
        }
        return oh5.f0.f319900a;
    }
}
