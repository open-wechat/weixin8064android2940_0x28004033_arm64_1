package yy0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.HashSet;

/* loaded from: classes7.dex */
public abstract class e {

    /* renamed from: a */
    public static final HashSet f440396a = new HashSet();

    /* renamed from: b */
    public static final yz0.f f440397b = new a();

    public static boolean a(yz0.f fVar) {
        long id6 = Thread.currentThread().getId();
        boolean zA = rz0.p0.a();
        if (zA) {
            x3.h(new b(id6, fVar));
            return true;
        }
        m2.e("MicroMsg.AddrBookSyncHelper", "canSync:%b, skip", Boolean.valueOf(zA));
        return false;
    }
}
