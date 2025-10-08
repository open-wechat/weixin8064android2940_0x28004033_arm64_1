package yu2;

import gl.k7;
import ht4.l0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.h0;
import xu4.a0;

/* loaded from: classes4.dex */
public final class h extends l0 implements f {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f439787f;

    /* renamed from: d, reason: collision with root package name */
    public final a0 f439788d;

    /* renamed from: e, reason: collision with root package name */
    public final su2.a f439789e;

    static {
        ArrayList arrayListD = c0.d(l0.getCreateSQLs(e.f439786p, "LocalGameReport"));
        String[] INDEX_CREATE = k7.f250571g;
        o.f(INDEX_CREATE, "INDEX_CREATE");
        h0.v(arrayListD, INDEX_CREATE);
        f439787f = (String[]) arrayListD.toArray(new String[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(a0 storage) {
        super(storage, e.f439786p, "LocalGameReport", k7.f250571g);
        o.g(storage, "storage");
        this.f439788d = storage;
        this.f439789e = new g(storage);
    }
}
