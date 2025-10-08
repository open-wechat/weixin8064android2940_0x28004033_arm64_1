package zn2;

import com.tencent.mm.ui.widget.dialog.l3;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f446360a;

    /* renamed from: b, reason: collision with root package name */
    public final int f446361b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f446362c;

    /* renamed from: d, reason: collision with root package name */
    public final l3 f446363d;

    public a(String str, int i16, boolean z16, l3 l3Var) {
        this.f446360a = str;
        this.f446361b = i16;
        this.f446362c = z16;
        this.f446363d = l3Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f446360a, aVar.f446360a) && this.f446361b == aVar.f446361b && this.f446362c == aVar.f446362c && o.b(this.f446363d, aVar.f446363d);
    }

    public int hashCode() {
        String str = this.f446360a;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f446361b)) * 31) + Boolean.hashCode(this.f446362c)) * 31;
        l3 l3Var = this.f446363d;
        return iHashCode + (l3Var != null ? l3Var.hashCode() : 0);
    }

    public String toString() {
        return "BtnConfig(text=" + this.f446360a + ", colorStyle=" + this.f446361b + ", cancel=" + this.f446362c + ", callBack=" + this.f446363d + ')';
    }
}
