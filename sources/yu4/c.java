package yu4;

import android.database.CursorIndexOutOfBoundsException;

/* loaded from: classes10.dex */
public class c {

    /* renamed from: a */
    public final Object[] f439803a;

    /* renamed from: b */
    public int f439804b;

    /* renamed from: c */
    public final int f439805c;

    /* renamed from: d */
    public final /* synthetic */ d f439806d;

    public c(d dVar, int i16, int i17, Object[] objArr) {
        this.f439806d = dVar;
        this.f439804b = i16;
        this.f439805c = i17;
        this.f439803a = objArr;
    }

    public c a(Object obj) {
        int i16 = this.f439804b;
        if (i16 == this.f439805c) {
            throw new CursorIndexOutOfBoundsException("No more columns left.");
        }
        this.f439804b = i16 + 1;
        this.f439803a[i16] = obj;
        return this;
    }
}
