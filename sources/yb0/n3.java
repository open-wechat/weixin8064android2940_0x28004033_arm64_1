package yb0;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.rc;

/* loaded from: classes9.dex */
public final class n3 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f433552a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f433553b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f433554c;

    /* renamed from: d, reason: collision with root package name */
    public double f433555d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f433556e;

    /* renamed from: f, reason: collision with root package name */
    public w65.d f433557f;

    /* renamed from: g, reason: collision with root package name */
    public rc f433558g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f433559h;

    public n3(Context context, Intent intent, boolean z16, double d16, boolean z17, w65.d dVar, rc rcVar, boolean z18) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        this.f433552a = context;
        this.f433553b = intent;
        this.f433554c = z16;
        this.f433555d = d16;
        this.f433556e = z17;
        this.f433557f = dVar;
        this.f433558g = rcVar;
        this.f433559h = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n3)) {
            return false;
        }
        n3 n3Var = (n3) obj;
        return kotlin.jvm.internal.o.b(this.f433552a, n3Var.f433552a) && kotlin.jvm.internal.o.b(this.f433553b, n3Var.f433553b) && this.f433554c == n3Var.f433554c && Double.compare(this.f433555d, n3Var.f433555d) == 0 && this.f433556e == n3Var.f433556e && kotlin.jvm.internal.o.b(this.f433557f, n3Var.f433557f) && kotlin.jvm.internal.o.b(this.f433558g, n3Var.f433558g) && this.f433559h == n3Var.f433559h;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f433552a.hashCode() * 31) + this.f433553b.hashCode()) * 31) + Boolean.hashCode(this.f433554c)) * 31) + Double.hashCode(this.f433555d)) * 31) + Boolean.hashCode(this.f433556e)) * 31;
        w65.d dVar = this.f433557f;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        rc rcVar = this.f433558g;
        return ((iHashCode2 + (rcVar != null ? rcVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.f433559h);
    }

    public String toString() {
        return "StartWebSearchHalfScreenParams(context=" + this.f433552a + ", intent=" + this.f433553b + ", showHeader=" + this.f433554c + ", heightRatio=" + this.f433555d + ", enableDrag=" + this.f433556e + ", drawerListener=" + this.f433557f + ", onActivityResult=" + this.f433558g + ", hideMask=" + this.f433559h + ')';
    }

    public /* synthetic */ n3(Context context, Intent intent, boolean z16, double d16, boolean z17, w65.d dVar, rc rcVar, boolean z18, int i16, kotlin.jvm.internal.i iVar) {
        this(context, intent, (i16 & 4) != 0 ? true : z16, (i16 & 8) != 0 ? 0.7d : d16, (i16 & 16) != 0 ? true : z17, (i16 & 32) != 0 ? null : dVar, (i16 & 64) != 0 ? null : rcVar, (i16 & 128) != 0 ? false : z18);
    }
}
