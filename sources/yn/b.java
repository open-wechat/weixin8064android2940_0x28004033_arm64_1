package yn;

import android.util.SparseArray;
import java.util.Locale;

/* loaded from: classes13.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public String f437894a;

    /* renamed from: b, reason: collision with root package name */
    public int f437895b;

    /* renamed from: c, reason: collision with root package name */
    public int f437896c;

    /* renamed from: d, reason: collision with root package name */
    public int f437897d;

    /* renamed from: e, reason: collision with root package name */
    public SparseArray f437898e;

    public b(a aVar) {
    }

    public String toString() {
        return String.format(Locale.US, "pkgname: %s, minCode:%d, maxCode: %d, value: %s, chkExp: %d", this.f437894a, Integer.valueOf(this.f437895b), Integer.valueOf(this.f437896c), this.f437898e, Integer.valueOf(this.f437897d));
    }
}
