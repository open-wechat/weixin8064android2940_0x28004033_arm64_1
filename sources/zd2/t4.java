package zd2;

import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import qb2.fd;

/* loaded from: classes3.dex */
public final class t4 extends e {
    public final LiveMutableData A;

    /* renamed from: f */
    public final List f444085f;

    /* renamed from: g */
    public final List f444086g;

    /* renamed from: h */
    public final List f444087h;

    /* renamed from: i */
    public final List f444088i;

    /* renamed from: m */
    public final List f444089m;

    /* renamed from: n */
    public final List f444090n;

    /* renamed from: o */
    public final List f444091o;

    /* renamed from: p */
    public int f444092p;

    /* renamed from: q */
    public int f444093q;

    /* renamed from: r */
    public boolean f444094r;

    /* renamed from: s */
    public long f444095s;

    /* renamed from: t */
    public boolean f444096t;

    /* renamed from: u */
    public final Set f444097u;

    /* renamed from: v */
    public final Map f444098v;

    /* renamed from: w */
    public boolean f444099w;

    /* renamed from: x */
    public final List f444100x;

    /* renamed from: y */
    public final LiveMutableData f444101y;

    /* renamed from: z */
    public final kotlinx.coroutines.flow.i2 f444102z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f444085f = Collections.synchronizedList(new ArrayList());
        this.f444086g = Collections.synchronizedList(new ArrayList());
        this.f444087h = Collections.synchronizedList(new ArrayList());
        this.f444088i = Collections.synchronizedList(new ArrayList());
        this.f444089m = Collections.synchronizedList(new ArrayList());
        this.f444090n = Collections.synchronizedList(new LinkedList());
        this.f444091o = Collections.synchronizedList(new LinkedList());
        this.f444092p = -1;
        this.f444093q = -1;
        this.f444094r = true;
        this.f444097u = new LinkedHashSet();
        this.f444098v = new LinkedHashMap();
        this.f444100x = Collections.synchronizedList(new ArrayList());
        this.f444101y = new LiveMutableData();
        this.f444102z = kotlinx.coroutines.flow.h3.a(null);
        this.A = new LiveMutableData();
    }

    public final void A3(fd comment) {
        kotlin.jvm.internal.o.g(comment, "comment");
        try {
            int iIndexOf = this.f444085f.indexOf(comment);
            List list = this.f444085f;
            kotlin.jvm.internal.o.d(list);
            synchronized (list) {
                if (iIndexOf != -1) {
                    this.f444085f.remove(comment);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MMFinder.LiveMsgSlice", e16.toString(), null);
        }
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.f444085f.clear();
        this.f444086g.clear();
        this.f444088i.clear();
        this.f444090n.clear();
        this.f444089m.clear();
        this.f444097u.clear();
        ((LinkedHashMap) this.f444098v).clear();
        this.f444087h.clear();
        this.f444100x.clear();
        this.f444094r = true;
        this.f444095s = 0L;
        this.f444099w = false;
    }
}
