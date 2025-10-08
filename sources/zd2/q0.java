package zd2;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final xb5.m f444005a;

    /* renamed from: b, reason: collision with root package name */
    public final int f444006b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f444007c;

    public q0(xb5.m result, int i16, Bundle bundle) {
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(bundle, "bundle");
        this.f444005a = result;
        this.f444006b = i16;
        this.f444007c = bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.f444005a == q0Var.f444005a && this.f444006b == q0Var.f444006b && kotlin.jvm.internal.o.b(this.f444007c, q0Var.f444007c);
    }

    public int hashCode() {
        return (((this.f444005a.hashCode() * 31) + Integer.hashCode(this.f444006b)) * 31) + this.f444007c.hashCode();
    }

    public String toString() {
        return "GiftConstantClickResultData(result=" + this.f444005a + ", scene=" + this.f444006b + ", bundle=" + this.f444007c + ')';
    }
}
