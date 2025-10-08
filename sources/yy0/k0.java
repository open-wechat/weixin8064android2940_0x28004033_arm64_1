package yy0;

import android.util.SparseBooleanArray;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class k0 extends xu4.a0 {

    /* renamed from: i */
    public final boolean f440429i;

    /* renamed from: j */
    public final String f440430j;

    /* renamed from: k */
    public final SparseBooleanArray f440431k = new SparseBooleanArray();

    public k0(String str, boolean z16) {
        this.f440429i = z16;
        this.f440430j = str;
    }

    public void A(int i16) {
        SparseBooleanArray sparseBooleanArray = this.f440431k;
        sparseBooleanArray.delete(i16);
        if (sparseBooleanArray.size() < 1) {
            p(null);
            l0.f440436a.remove(Integer.valueOf(this.f440430j.hashCode()));
        }
    }

    @Override // xu4.a0
    public void o() {
        boolean z16 = x8.f182599a;
        m2.e("MicroMsg.GeneralDBHelper", "forbid to use this method %s", new c4());
        if (this.f440431k.size() <= 1) {
            p(null);
        }
    }

    @Override // xu4.a0
    public void p(String str) {
        m2.e("MicroMsg.GeneralDBHelper", "forbid to use this method", null);
        if (this.f440431k.size() <= 1) {
            super.p(str);
        }
    }
}
