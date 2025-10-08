package zz1;

import com.tencent.mm.network.v0;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f448320a;

    /* renamed from: b, reason: collision with root package name */
    public final int f448321b;

    /* renamed from: c, reason: collision with root package name */
    public final String f448322c;

    /* renamed from: d, reason: collision with root package name */
    public final v0 f448323d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f448324e;

    public a(int i16, int i17, String str, v0 v0Var, byte[] bArr) {
        this.f448320a = i16;
        this.f448321b = i17;
        this.f448322c = str;
        this.f448323d = v0Var;
        this.f448324e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.fav.api.sync.FavSyncRequestWrapper.CgiResult");
        a aVar = (a) obj;
        return this.f448320a == aVar.f448320a && this.f448321b == aVar.f448321b && kotlin.jvm.internal.o.b(this.f448322c, aVar.f448322c) && kotlin.jvm.internal.o.b(this.f448323d, aVar.f448323d) && Arrays.equals(this.f448324e, aVar.f448324e);
    }

    public int hashCode() {
        int i16 = ((this.f448320a * 31) + this.f448321b) * 31;
        String str = this.f448322c;
        int iHashCode = (i16 + (str != null ? str.hashCode() : 0)) * 31;
        v0 v0Var = this.f448323d;
        return ((iHashCode + (v0Var != null ? v0Var.hashCode() : 0)) * 31) + Arrays.hashCode(this.f448324e);
    }

    public String toString() {
        return "CgiResult(errType=" + this.f448320a + ", errCode=" + this.f448321b + ", errMsg=" + this.f448322c + ", rr=" + this.f448323d + ", cookie=" + Arrays.toString(this.f448324e) + ')';
    }
}
