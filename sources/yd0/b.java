package yd0;

import android.graphics.Bitmap;
import di5.l;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f434829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f434830e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Object obj, h0 h0Var) {
        super(1);
        this.f434829d = obj;
        this.f434830e = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap it = (Bitmap) obj;
        o.g(it, "it");
        Object obj2 = this.f434829d;
        h0 h0Var = this.f434830e;
        synchronized (obj2) {
            h0Var.f292782d = it;
            obj2.notifyAll();
        }
        return f0.f319900a;
    }
}
