package yk5;

import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f437519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f437520e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, Runnable runnable) {
        super(1);
        this.f437519d = aVar;
        this.f437520e = runnable;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f437519d.f437511e.removeCallbacks(this.f437520e);
        return f0.f319900a;
    }
}
